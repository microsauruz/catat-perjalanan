package id.catatperjalanan.umum;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.AtomicFile;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/** Menampilkan assets/index.html dan menyediakan penyimpanan file untuknya. */
public class MainActivity extends Activity {
    private static final int REQ_EXPORT = 1;
    private static final int REQ_IMPORT = 2;
    private static final int MAX_IMPORT = 20 * 1024 * 1024;

    private WebView web;
    private File dataFile;
    private volatile String pendingCsv;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        dataFile = new File(getFilesDir(), "perjalanan.json");
        web = new WebView(this);
        web.setBackgroundColor(getColor(R.color.latar));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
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
        if (req == REQ_IMPORT) {
            if (result == RESULT_OK && data != null && data.getData() != null) sendImport(data.getData());
            return;
        }
        if (req != REQ_EXPORT) return;
        String csv = pendingCsv;
        pendingCsv = null;
        if (result != RESULT_OK || data == null || data.getData() == null) return;
        Uri uri = data.getData();
        boolean ok = false;
        if (csv != null) {
            try (OutputStream out = getContentResolver().openOutputStream(uri, "wt")) {
                if (out != null) {
                    out.write(csv.getBytes(StandardCharsets.UTF_8));
                    ok = true;
                }
            } catch (IOException | SecurityException e) {
                ok = false;
            }
        }
        web.evaluateJavascript("exportDone(" + ok + ")", null);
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

    private class Bridge {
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

        @JavascriptInterface
        public void exportCsv(String name, String csv) {
            pendingCsv = csv;
            runOnUiThread(() -> {
                Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType(name.endsWith(".csv") ? "text/csv" : "text/plain");
                i.putExtra(Intent.EXTRA_TITLE, name);
                try {
                    startActivityForResult(i, REQ_EXPORT);
                } catch (ActivityNotFoundException e) {
                    pendingCsv = null;
                    web.evaluateJavascript("exportDone(false)", null);
                }
            });
        }
    }
}
