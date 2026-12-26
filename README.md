<p align="center">
  <img src="docs/screenshots/banner.png" alt="Jejak Langkah: tiga layar aplikasi, yaitu Riwayat, Catat, dan Dashboard">
</p>

<h1 align="center">Jejak Langkah</h1>

<p align="center">
  Aplikasi Android untuk mencatat perjalanan rumah ke kantor sampai pulang lagi,<br>
  lengkap dengan jam kerja, logbook, bensin, dan laporan PDF.
</p>

<p align="center">
  <a href="https://github.com/microsauruz/catat-perjalanan/actions/workflows/build-apk.yml"><img src="https://github.com/microsauruz/catat-perjalanan/actions/workflows/build-apk.yml/badge.svg" alt="Status build APK"></a>
  <img src="https://img.shields.io/badge/Android-8.0%2B-3ddc84" alt="Android 8.0 ke atas">
  <img src="https://img.shields.io/badge/data-offline-1b55a5" alt="Data offline">
  <a href="#lisensi"><img src="https://img.shields.io/badge/lisensi-nonkomersial-a02c3e" alt="Lisensi nonkomersial"></a>
</p>

<p align="center">
  <a href="https://github.com/microsauruz/catat-perjalanan/releases/latest"><b>Unduh APK terbaru</b></a> ·
  <a href="#fitur">Fitur</a> ·
  <a href="#tampilan">Tampilan</a> ·
  <a href="#memasang-di-hp">Memasang</a> ·
  <a href="#pengembangan">Pengembangan</a> ·
  <a href="#lisensi">Lisensi</a>
</p>

> [!IMPORTANT]
> Gratis untuk dipakai dan dioprek secara pribadi. **Dilarang untuk keperluan komersial.** Lihat [Lisensi](#lisensi).

## Tentang

Berangkat jam berapa? Telat berapa menit? Bulan ini lembur berapa jam? Motor harus isi bensin kapan?

Jejak Langkah menjawabnya dengan satu tombol besar yang ditekan di setiap titik perjalanan. Jamnya terisi sendiri, dan sisanya dihitung otomatis. Semua data tersimpan di HP, tanpa server, tanpa iklan, dan tanpa izin internet.

```mermaid
flowchart LR
  A([Rumah]) -->|motor| B([Tempat singgah])
  B -->|motor| C([Parkiran])
  C -->|bis| D([Halte kantor])
  D --> E([Check in])
  E -->|kerja| F([Check out])
  F -->|bis| G([Halte asal])
  G -->|motor| H([Rumah])
```

## Fitur

| | Yang bisa dilakukan |
|---|---|
| **Perjalanan** | Mencatat 11 titik dari berangkat sampai pulang, dengan jam, odometer, rute, nomor bis, dan dapat duduk atau tidak |
| **Kamera odometer** | Membaca angka odometer digital dari kamera, tanpa internet |
| **Jam kerja** | Menghitung telat, lama kerja, dan over. Menandai libur, cuti, WFH, dan dinas |
| **Logbook** | Mencatat pekerjaan harian dengan jam, detail, link meeting, dan status |
| **Bensin** | Menghitung km per liter dan memperkirakan kapan harus isi lagi, untuk tiga kendaraan |
| **Dashboard** | Membandingkan waktu untuk kantor dan keluarga |
| **Laporan PDF** | Membuat laporan A4 untuk logbook, perjalanan, dan bensin |
| **Data** | Cadangan, import dari Excel lewat JSON, data demo, dan hapus semua data |

<details>
<summary><b>Daftar fitur lengkap</b></summary>

**Perjalanan**
- Setiap titik bisa diganti nama dan ikonnya, atau disembunyikan.
- Peta kecil di header menunjukkan titik yang sudah dilewati hari itu.
- Daftar rute dan kode bis diisi sendiri di Setting.
- Bisa mengisi tanggal lampau, melewati langkah, mengubah isi, dan mengurungkan.
- Odometer memakai format Indonesia, misalnya `12.345,6`.

**Kamera odometer**
- Tekan ikon kamera di samping kolom odometer, paskan layarnya ke kotak, lalu cocokkan angkanya sebelum menekan **Pakai**.
- Angka dibandingkan dengan odometer terakhir. Kalau kurang jelas atau selisihnya terlalu jauh, aplikasi memberi peringatan.
- Bisa juga memilih foto dari galeri, atau tetap mengetik sendiri.
- Hanya untuk odometer digital 6 digit dengan satu angka di belakang koma. Odometer putar dan model layar lain belum didukung.

**Jam kerja**
- Jam masuk, jam kerja per hari, dan lama istirahat bisa diatur di Setting. Bawaannya masuk 08:30, kerja 8 jam, istirahat 1 jam.
- Istirahat dipotong dari lama kerja. Masuk 08:30 dan pulang 17:30 berarti kerja 8 jam, tanpa **Over**.
- Tanda Libur Nasional, Cuti Bersama, Cuti Tahunan, WFH, dan Dinas, lengkap dengan catatan.
- Label **Libur (Lembur)** kalau tetap masuk di hari libur.
- Dashboard dihitung tiga cara: hari kerja saja, sebulan penuh, dan setahun.
- Sabtu, Minggu, dan hari libur langsung tampil sebagai libur di Catat dan Logbook. Tetap bisa diisi kalau masuk kerja.

**Logbook**
- Kalimat singkat, ditambah detail kalau perlu. Jam mulai dan selesai boleh dikosongkan.
- Link meeting bisa dibuka langsung dari daftar.
- Status Done, On Progress, Rescheduled, atau Bring to Tomorrow. Yang terakhir ditawarkan lagi di hari berikutnya.
- Check in dan check out muncul otomatis. Lembur pagi dan lembur malam dicatat terpisah.

**Bensin**
- Nama, ikon, km per liter, dan kapasitas tangki setiap kendaraan bisa diubah.
- Km per liter dihitung dari Full Tank ke Full Tank. Isi Partial di antaranya ikut dijumlahkan.
- Jumlah liter dihitung otomatis dari harga dan bayar.

**Lainnya**
- Tab kelima berisi kotak fitur tambahan. Saat ini yang bisa dipakai adalah Bensin.
- Menyusul: Listrik, PAM, Keuangan, Rambut, Servis, dan Ramadhan.

**Laporan PDF**
- Logbook per bulan: jam kerja, over, dan kegiatan setiap hari.
- Perjalanan per bulan: versi ringkas satu halaman, atau versi harian dengan semua titik.
- Bensin per tahun: grafik biaya per bulan, biaya per km, dan rincian per kendaraan.

**Data**
- Export dan import semua data dalam satu file JSON (`.txt`).
- Import bensin dan logbook menambah data, tidak menghapus yang sudah ada.
- Data demo dari 1 Januari sampai hari ini, untuk mencoba semua tab dan laporan.
- Hapus semua data, dengan konfirmasi dan tombol Urungkan.

</details>

## Tampilan

### Perjalanan dan jam kerja

<table>
  <tr>
    <td align="center" width="33%"><img src="docs/screenshots/catat.png" alt="Halaman Catat dengan tombol Catat dan pilihan bis"><br><b>Catat</b><br>Satu tombol untuk langkah berikutnya</td>
    <td align="center" width="33%"><img src="docs/screenshots/sehari.png" alt="Ringkasan satu hari dan batang pembagian 24 jam"><br><b>Ringkasan sehari</b><br>Pembagian 24 jam untuk rumah dan kantor</td>
    <td align="center" width="33%"><img src="docs/screenshots/timeline.png" alt="Urutan titik perjalanan dengan jam, odometer, dan bis"><br><b>Titik perjalanan</b><br>Jam, odometer, jarak, dan nomor bis</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/riwayat.png" alt="Riwayat bulanan dengan total over"><br><b>Riwayat</b><br>Rekap per bulan dan total over</td>
    <td align="center"><img src="docs/screenshots/libur.png" alt="Riwayat dengan tanda libur dan WFH"><br><b>Libur dan WFH</b><br>Setiap jenis punya warna sendiri</td>
    <td align="center"><img src="docs/screenshots/dashboard.png" alt="Dashboard persentase waktu kantor dan keluarga"><br><b>Dashboard</b><br>Waktu untuk kantor dan keluarga</td>
  </tr>
</table>

### Logbook dan bensin

<table>
  <tr>
    <td align="center" width="33%"><img src="docs/screenshots/logbook.png" alt="Logbook kerja dengan check in, daftar pekerjaan, dan status"><br><b>Logbook</b><br>Rencana dan catatan kerja per hari</td>
    <td align="center" width="33%"><img src="docs/screenshots/tambah-logbook.png" alt="Form catatan kerja dengan jam, link meeting, dan status"><br><b>Catatan kerja</b><br>Jam, link meeting, dan status</td>
    <td align="center" width="33%"><img src="docs/screenshots/bensin.png" alt="Riwayat bensin dengan km per liter dan prediksi"><br><b>Bensin</b><br>Km per liter dan prediksi isi berikutnya</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/lainnya.png" alt="Tab Lainnya dengan kotak Bensin dan enam fitur yang akan datang"><br><b>Lainnya</b><br>Bensin, dan fitur yang menyusul</td>
    <td></td>
    <td></td>
  </tr>
</table>

### Laporan PDF

<table>
  <tr>
    <td align="center" width="33%"><img src="docs/screenshots/laporan-logbook.png" alt="Halaman pertama laporan logbook bulanan"><br><b>Logbook</b><br>Per bulan, semua kegiatan</td>
    <td align="center" width="33%"><img src="docs/screenshots/laporan-perjalanan.png" alt="Halaman pertama laporan perjalanan harian"><br><b>Perjalanan harian</b><br>Per bulan, semua titik</td>
    <td align="center" width="33%"><img src="docs/screenshots/laporan-bensin.png" alt="Halaman pertama laporan bensin tahunan dengan grafik biaya"><br><b>Bensin</b><br>Per tahun, dengan grafik biaya</td>
  </tr>
</table>

<details>
<summary><b>Gambar lainnya</b>: ekspor, pengaturan, dan data demo</summary>
<br>

<table>
  <tr>
    <td align="center" width="33%"><img src="docs/screenshots/ekspor-pdf.png" alt="Pilihan bulan, tampilan, dan nama saat ekspor PDF"><br><b>Ekspor PDF</b><br>Pilih bulan dan tampilan</td>
    <td align="center" width="33%"><img src="docs/screenshots/laporan-ringkas.png" alt="Laporan perjalanan ringkas satu halaman"><br><b>Perjalanan ringkas</b><br>Sebulan dalam satu halaman</td>
    <td align="center" width="33%"><img src="docs/screenshots/tambah-bensin.png" alt="Form isi bensin"><br><b>Isi bensin</b><br>Jumlah liter dihitung otomatis</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/titik.png" alt="Pengaturan nama, ikon, dan tampilan titik perjalanan"><br><b>Atur titik</b><br>Ganti nama dan ikon, atau sembunyikan</td>
    <td align="center"><img src="docs/screenshots/atur-bis.png" alt="Pengaturan daftar rute dan kode bis"><br><b>Rute dan kode bis</b><br>Isi sesuai bis yang kamu naiki</td>
    <td align="center"><img src="docs/screenshots/data-demo.png" alt="Layar setelah data demo dimuat"><br><b>Data demo</b><br>Langsung lihat contoh laporannya</td>
  </tr>
</table>

</details>

<sub>Semua nama dan data di gambar adalah karangan.</sub>

## Memasang di HP

Perlu Android 8.0 atau lebih baru.

1. Buka [Releases](https://github.com/microsauruz/catat-perjalanan/releases/latest) di browser HP.
2. Unduh file `.apk` di bagian **Assets**.
3. Buka file itu, lalu izinkan pemasangan dari sumber ini.
4. Buat akun, lalu coba **Setting > Muat data demo** untuk melihat isinya.

Kalau sudah selesai mencoba, tekan **Setting > Hapus semua data** dan mulai mencatat.

> [!TIP]
> Untuk memperbarui, pasang APK baru di atas yang lama. **Jangan uninstall**, karena data ikut terhapus.

## Data dan privasi

- Semua catatan disimpan di penyimpanan privat aplikasi di HP. Tidak ada server.
- Satu-satunya izin yang diminta adalah kamera, dan hanya saat tombol kamera odometer ditekan. Kalau ditolak, odometer tetap bisa diketik.
- Foto odometer dibaca di HP, lalu dibuang. Tidak disimpan dan tidak dikirim. Aplikasi tidak punya izin internet.
- Login hanya pengaman ringan: password disimpan tanpa enkripsi, dan tidak ikut di file cadangan.
- File cadangan dan laporan perjalanan memuat rutinitasmu. Pikirkan dulu sebelum membagikannya.
- **Setting > Import data** mengganti semua data di HP, jadi lakukan **Export data** dulu.

Buat cadangan secara berkala. Kalau HP hilang atau aplikasinya di-uninstall, file cadangan adalah cara pasti untuk memulihkan catatan.

<details>
<summary><b>Memindahkan catatan dari Excel</b></summary>

Ubah catatanmu menjadi file JSON (`.txt` atau `.json`), lalu buka **Setting > Import bensin** atau **Import logbook**. Aplikasi menampilkan ringkasan dulu, melewati catatan yang sudah ada, dan menyebutkan baris yang salah.

Contoh lengkap: [bensin](contoh/contoh-import-bensin.txt) dan [logbook](contoh/contoh-import-logbook.txt).

| Bensin | Isi |
|---|---|
| `tanggal` | `2026-12-09`, `09-12-2026`, atau `09/12/2026` |
| `kendaraan`, `bbm` | Harus sama dengan pilihan di aplikasi. Nama kendaraan bisa diganti di Setting |
| `odometer` | `10374.7` atau `"10.374,7"` |
| `harga`, `bayar`, `liter` | Isi `liter`, atau `harga` dan `bayar`. Sisanya dihitung |
| `status` | `Full Tank` atau `Partial Tank` |

| Logbook | Isi |
|---|---|
| `tanggal`, `judul` | Wajib |
| `detail`, `mulai`, `selesai`, `link` | Boleh kosong. Jam ditulis 24 jam, misalnya `21:30` |
| `status` | Boleh kosong, atau `Done`, `On Progress`, `Rescheduled`, `Bring to Tomorrow` |
| `bagian` | Boleh kosong, atau `Lembur pagi`, `Jam kerja`, `Lembur malam` |

</details>

<details>
<summary><b>Format file cadangan</b></summary>

```json
{
  "aplikasi": "catat-perjalanan-umum",
  "versi": 1,
  "days": {
    "2026-12-14": {
      "rumah": { "t": "06:12", "odo": 10445.7 },
      "singgah": { "skip": true },
      "bisPagi": { "t": "06:50", "bus": "AAA.4821", "route": "1A", "seat": 1 },
      "masuk": { "t": "08:21" }
    }
  },
  "fuel": [
    { "id": 1, "d": "2026-12-09", "v": "Motor A", "odo": 10374.7, "bbm": "Pertalite",
      "harga": 10000, "rp": 39500, "liter": 3.95, "full": true }
  ],
  "libur": { "2026-12-25": { "jenis": "Libur Nasional", "ket": "Natal" } },
  "luar": { "2026-12-02": { "jenis": "Dinas", "ket": "Pelatihan di Bandung" } },
  "log": [
    { "id": 1, "d": "2026-12-14", "bagian": "kerja", "judul": "Rapat harian tim", "detail": "",
      "mulai": "09:15", "selesai": "09:30", "link": "https://meet.google.com/abc-defg-hij", "status": "Done" }
  ],
  "titik": { "singgah": { "nama": "Mampir ngopi", "ikon": "kopi" }, "halteAsal": { "sembunyi": true } },
  "bis": { "rute": ["1A", "1B", "2"], "kode": ["AAA", "BBB"], "awal": "1A" },
  "jam": { "masuk": "08:30", "normal": 8, "istirahat": 60 },
  "lengkap": "Nama untuk laporan"
}
```

`t` = jam, `odo` = odometer, `seat` = 1 duduk atau 0 berdiri, `skip` = langkah dilewati, `istirahat` = menit, `bagian` = `pagi`, `kerja`, atau `malam`.

</details>

## Pengembangan

Tampilan dan logikanya ada di satu file HTML tanpa library. Kode Java hanya menampilkan halaman itu, menyimpan file, dan menangani export, import, serta cetak PDF.

```
app/src/main/
├── assets/index.html              tampilan dan logika aplikasi
├── java/.../MainActivity.java     WebView, penyimpanan, export, import, cetak, kamera
└── res/                           ikon, warna, dan tema
.github/workflows/build-apk.yml    build dan rilis otomatis
contoh/                            data karangan dan contoh file import
scripts/buat-kunci.sh              membuat kunci tanda tangan APK
```

**Mencoba di laptop.** Buka `app/src/main/assets/index.html` di Chrome, lalu tekan F12 dan Ctrl+Shift+M untuk tampilan HP. Datanya tersimpan di browser itu, terpisah dari HP.

**Mengubah pengaturan.** Semuanya ada di awal skrip `index.html`:

| Konstanta | Isi |
|---|---|
| `JAM` | Jam masuk, jam kerja per hari, dan istirahat bawaan. Bisa diubah di Setting |
| `STEPS` | Daftar titik perjalanan bawaan. `id` yang sudah dipakai jangan diubah |
| `STATUS_LOG` | Pilihan status di Logbook |
| `BIS` | Pilihan rute dan kode bis bawaan. Bisa diubah di Setting |
| `SPEK` | Kendaraan, km per liter, dan isi tangki |

**Membuat APK sendiri.** Tidak perlu Android Studio.

1. Fork repo ini, lalu aktifkan Actions di tab **Actions**.
2. Di laptop, jalankan `bash scripts/buat-kunci.sh` lewat Git Bash. Kunci dibuat di luar folder repo.
3. Di **Settings > Secrets and variables > Actions**, isi `KEYSTORE_BASE64` dan `KEYSTORE_PASSWORD` sesuai petunjuk skrip.
4. Push ke `main`. APK terbit di Releases.

Tanpa kedua secret itu, Actions hanya mengecek apakah kodenya bisa di-build.

> [!WARNING]
> Jangan pernah memasukkan kunci APK ke repo. Simpan salinannya di tempat aman, karena tanpa kunci yang sama aplikasi yang sudah terpasang tidak bisa diperbarui.

## Lisensi

**Jejak Langkah tidak boleh dipakai untuk keperluan komersial.** Lisensinya [PolyForm Noncommercial 1.0.0](LICENSE), hak cipta © 2026 microsauruz.

| ✅ Boleh | ❌ Tidak boleh |
|---|---|
| Dipakai sendiri untuk keperluan pribadi | Menjual aplikasi atau kodenya |
| Dioprek untuk belajar atau hobi | Memasang iklan, langganan, atau pembelian di dalamnya |
| Dibagikan gratis, termasuk versi yang sudah diubah | Memasukkannya ke produk atau jasa berbayar |
| Dipakai sekolah, lembaga amal, atau instansi pemerintah | Dipakai perusahaan untuk kegiatan usahanya |

Kalau membagikannya, sertakan file `LICENSE` beserta baris hak cipta di dalamnya. Aplikasi ini diberikan apa adanya, tanpa jaminan.

Kodenya terbuka untuk dilihat, tapi karena ada larangan komersial, ini bukan lisensi *open source* menurut definisi OSI. Tabel di atas hanya ringkasan. Yang berlaku adalah isi `LICENSE`.

Ingin memakainya untuk keperluan komersial? Minta izin tertulis dulu lewat [Issues](https://github.com/microsauruz/catat-perjalanan/issues).
