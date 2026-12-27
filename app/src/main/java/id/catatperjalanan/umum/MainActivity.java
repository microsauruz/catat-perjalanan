package id.catatperjalanan.umum;

import android.Manifest;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.util.AtomicFile;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/** Menampilkan assets/index.html dan menyediakan penyimpanan file untuknya. */
public class MainActivity extends Activity {
    private static final int REQ_EXPORT = 1;
    private static final int REQ_IMPORT = 2;
    private static final int REQ_FOTO = 3;
    private static final int REQ_KAMERA = 4;
    private static final int MAX_IMPORT = 20 * 1024 * 1024;

    private WebView web;
    private WebView cetak; // disimpan supaya tidak hilang sebelum dialog cetak selesai
    private File dataFile;
    private volatile String pendingText;
    private PermissionRequest mintaKamera; // menunggu jawaban izin kamera dari pengguna
    private ValueCallback<Uri[]> pilihFoto; // menunggu foto dari galeri

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        dataFile = new File(getFilesDir(), "perjalanan.json");
        web = new WebView(this);
        web.setBackgroundColor(getColor(R.color.latar));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false); // supaya gambar kamera langsung jalan
        web.setWebChromeClient(new Kamera());
        web.addJavascriptInterface(new Bridge(), "Android");
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        // Halaman menutup lembar edit atau detail dulu; kalau tidak ada, aplikasi keluar.
        web.evaluateJavascript("window.handleBack ? handleBack() : false", handled -> {
            if (!"true".equals(handled)) finish();
        });
    }

    @Override
    protected void onActivityResult(int req, int result, Intent data) {
        super.onActivityResult(req, result, data);
        if (req == REQ_FOTO) {
            if (pilihFoto != null) pilihFoto.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result, data));
            pilihFoto = null;
            return;
        }
        if (req == REQ_IMPORT) {
            if (result == RESULT_OK && data != null && data.getData() != null) sendImport(data.getData());
            return;
        }
        if (req != REQ_EXPORT) return;
        String text = pendingText;
        pendingText = null;
        if (result != RESULT_OK || data == null || data.getData() == null) return;
        Uri uri = data.getData();
        boolean ok = false;
        if (text != null) {
            try (OutputStream out = getContentResolver().openOutputStream(uri, "wt")) {
                if (out != null) {
                    out.write(text.getBytes(StandardCharsets.UTF_8));
                    ok = true;
                }
            } catch (IOException | SecurityException e) {
                ok = false;
            }
        }
        web.evaluateJavascript("exportDone(" + ok + ")", null);
    }

    @Override
    public void onRequestPermissionsResult(int req, String[] izin, int[] hasil) {
        super.onRequestPermissionsResult(req, izin, hasil);
        if (req != REQ_KAMERA || mintaKamera == null) return;
        jawabKamera(hasil.length > 0 && hasil[0] == PackageManager.PERMISSION_GRANTED);
    }

    private void jawabKamera(boolean boleh) {
        PermissionRequest minta = mintaKamera;
        mintaKamera = null;
        if (boleh) minta.grant(new String[]{PermissionRequest.RESOURCE_VIDEO_CAPTURE});
        else minta.deny();
    }

    /** Memberi halaman akses kamera dan pilihan foto, untuk membaca odometer dan meteran listrik. */
    private class Kamera extends WebChromeClient {
        @Override
        public void onPermissionRequest(PermissionRequest minta) {
            if (!Arrays.asList(minta.getResources()).contains(PermissionRequest.RESOURCE_VIDEO_CAPTURE)) {
                minta.deny();
                return;
            }
            if (mintaKamera != null) jawabKamera(false);
            mintaKamera = minta;
            if (checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) jawabKamera(true);
            else requestPermissions(new String[]{Manifest.permission.CAMERA}, REQ_KAMERA);
        }

        @Override
        public void onPermissionRequestCanceled(PermissionRequest minta) {
            if (minta == mintaKamera) mintaKamera = null;
        }

        @Override
        public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> hasil, FileChooserParams param) {
            if (pilihFoto != null) pilihFoto.onReceiveValue(null);
            pilihFoto = hasil;
            Intent i = new Intent(Intent.ACTION_GET_CONTENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            i.setType("image/*");
            try {
                startActivityForResult(i, REQ_FOTO);
            } catch (ActivityNotFoundException e) {
                pilihFoto = null;
                return false;
            }
            return true;
        }
    }

    private void kabarShare(boolean ok, String pesan) {
        web.evaluateJavascript("shareDone(" + ok + "," + JSONObject.quote(pesan == null ? "" : pesan) + ")", null);
    }

    private void sendImport(Uri uri) {
        String text = null;
        try (InputStream in = getContentResolver().openInputStream(uri)) {
            if (in != null) {
                ByteArrayOutputStream buf = new ByteArrayOutputStream();
                byte[] part = new byte[8192];
                int n;
                while ((n = in.read(part)) > 0 && buf.size() <= MAX_IMPORT) buf.write(part, 0, n);
                if (buf.size() <= MAX_IMPORT) text = new String(buf.toByteArray(), StandardCharsets.UTF_8);
            }
        } catch (IOException | SecurityException e) {
            text = null;
        }
        web.evaluateJavascript("importDone(" + (text == null ? "null" : JSONObject.quote(text)) + ")", null);
    }

    /** Membuka dialog cetak Android. Dari sana laporan bisa disimpan sebagai PDF atau dicetak. */
    private void cetakHtml(String nama, String html) {
        WebView w = new WebView(this);
        w.getSettings().setJavaScriptEnabled(true); // laporan membagi halamannya sendiri
        w.getSettings().setTextZoom(100); // ukuran huruf HP tidak ikut ke kertas
        w.layout(0, 0, 1240, 1754);
        w.setWebViewClient(new WebViewClient() {
            private boolean sudah;

            @Override
            public void onPageFinished(WebView view, String url) {
                if (sudah || isFinishing()) return;
                sudah = true;
                try {
                    PrintManager pm = (PrintManager) getSystemService(PRINT_SERVICE);
                    pm.print(nama, view.createPrintDocumentAdapter(nama), new PrintAttributes.Builder()
                            .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
                            .setResolution(new PrintAttributes.Resolution("pdf", "pdf", 600, 600))
                            .setMinMargins(PrintAttributes.Margins.NO_MARGINS)
                            .build());
                } catch (RuntimeException e) {
                    web.evaluateJavascript("toast('PDF tidak bisa dibuat di HP ini.')", null);
                }
            }
        });
        cetak = w;
        w.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
    }

    private class Bridge {
        /** Kapan APK ini dibuat, dalam milidetik sejak 1970. */
        @JavascriptInterface
        public String waktuBuild() {
            return String.valueOf(BuildConfig.WAKTU_BUILD);
        }

        @JavascriptInterface
        public void print(String name, String html) {
            runOnUiThread(() -> cetakHtml(name, html));
        }

        /** Membuka link meeting di aplikasi lain (browser, Zoom, dan sebagainya). Hanya http/https. */
        @JavascriptInterface
        public void openLink(String url) {
            Uri uri = Uri.parse(url);
            String scheme = uri.getScheme();
            if (!"https".equalsIgnoreCase(scheme) && !"http".equalsIgnoreCase(scheme)) return;
            runOnUiThread(() -> {
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, uri));
                } catch (ActivityNotFoundException | SecurityException e) {
                    web.evaluateJavascript("toast('Link tidak bisa dibuka di HP ini.')", null);
                }
            });
        }

        @JavascriptInterface
        public void importFile() {
            runOnUiThread(() -> {
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                // Semua jenis: pengirim file (WhatsApp, Drive) sering mengubah tipe .txt.
                i.setType("*/*");
                try {
                    startActivityForResult(i, REQ_IMPORT);
                } catch (ActivityNotFoundException e) {
                    web.evaluateJavascript("importDone(null)", null);
                }
            });
        }

        @JavascriptInterface
        public String load() {
            // Belum pernah menyimpan = kosong; gagal membaca = "!" agar data lama tidak tertimpa.
            AtomicFile file = new AtomicFile(dataFile);
            try {
                return new String(file.readFully(), StandardCharsets.UTF_8);
            } catch (java.io.FileNotFoundException e) {
                return "";
            } catch (IOException e) {
                return "!";
            }
        }

        @JavascriptInterface
        public synchronized boolean save(String json) {
            AtomicFile file = new AtomicFile(dataFile);
            FileOutputStream out = null;
            try {
                out = file.startWrite();
                out.write(json.getBytes(StandardCharsets.UTF_8));
                file.finishWrite(out);
                return true;
            } catch (IOException e) {
                if (out != null) file.failWrite(out);
                return false;
            }
        }

        /** Menulis cadangan ke cache, lalu membuka WhatsApp untuk mengirim file yang sama. */
        @JavascriptInterface
        public void shareWhatsApp(String name, String text) {
            runOnUiThread(() -> {
                try {
                    String aman = name == null ? "" : name.replaceAll("[^A-Za-z0-9._-]", "_");
                    if (aman.isEmpty() || text == null) {
                        kabarShare(false, "WhatsApp tidak bisa dibuka. File cadangan tidak bisa disiapkan.");
                        return;
                    }
                    File dir = new File(getCacheDir(), "cadangan");
                    if (!dir.exists() && !dir.mkdirs()) {
                        kabarShare(false, "WhatsApp tidak bisa dibuka. File cadangan tidak bisa disiapkan.");
                        return;
                    }
                    File file = new File(dir, aman);
                    try (FileOutputStream out = new FileOutputStream(file)) {
                        out.write(text.getBytes(StandardCharsets.UTF_8));
                    }
                    Uri uri = new Uri.Builder().scheme("content").authority("id.catatperjalanan.umum.cadangan").appendPath(aman).build();
                    String[] paket = {"com.whatsapp", "com.whatsapp.w4b"};
                    for (String p : paket) {
                        Intent i = new Intent(Intent.ACTION_SEND);
                        i.setType("text/plain");
                        i.putExtra(Intent.EXTRA_STREAM, uri);
                        i.putExtra(Intent.EXTRA_SUBJECT, aman);
                        i.setPackage(p);
                        i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        i.setClipData(ClipData.newRawUri(aman, uri));
                        if (i.resolveActivity(getPackageManager()) == null) continue;
                        try {
                            startActivity(i);
                            kabarShare(true, "");
                            return;
                        } catch (ActivityNotFoundException | SecurityException e) {
                            // Coba paket WhatsApp berikutnya.
                        }
                    }
                    kabarShare(false, "WhatsApp tidak bisa dibuka. Pastikan WhatsApp terpasang, atau pakai Export to File.");
                } catch (IOException | RuntimeException e) {
                    kabarShare(false, "WhatsApp tidak bisa dibuka. Pakai Export to File.");
                }
            });
        }

        @JavascriptInterface
        public void exportFile(String name, String text) {
            pendingText = text;
            runOnUiThread(() -> {
                Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("text/plain");
                i.putExtra(Intent.EXTRA_TITLE, name);
                try {
                    startActivityForResult(i, REQ_EXPORT);
                } catch (ActivityNotFoundException e) {
                    pendingText = null;
                    web.evaluateJavascript("exportDone(false)", null);
                }
            });
        }
    }
}
