<p align="center">
  <img src="docs/screenshots/banner.png" alt="Catat Perjalanan: tiga layar aplikasi, yaitu Riwayat, Catat, dan Dashboard">
</p>

<h1 align="center">Catat Perjalanan</h1>

<p align="center">
  Aplikasi Android untuk mencatat perjalanan rumah ke kantor sampai pulang lagi,<br>
  lengkap dengan jam kerja dan bensin. Offline, tanpa iklan, tanpa izin internet.
</p>

<p align="center">
  <a href="https://github.com/microsauruz/catat-perjalanan/actions/workflows/build-apk.yml"><img src="https://github.com/microsauruz/catat-perjalanan/actions/workflows/build-apk.yml/badge.svg" alt="Status build APK"></a>
</p>

<p align="center">
  <a href="https://github.com/microsauruz/catat-perjalanan/releases/latest"><b>Unduh APK terbaru</b></a> ·
  <a href="#tampilan">Tampilan</a> ·
  <a href="#fitur">Fitur</a> ·
  <a href="#memasang-di-hp">Memasang</a> ·
  <a href="#pengembangan">Pengembangan</a>
</p>

## Kenapa ada aplikasi ini

Berangkat jam berapa? Telat berapa menit? Bulan ini lembur berapa jam? Motor harus isi bensin kapan?

Mencatatnya di Excel itu merepotkan. Aplikasi ini cukup satu tombol besar yang ditekan di setiap titik perjalanan. Jamnya terisi sendiri, dan sisanya dihitung otomatis.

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

## Tampilan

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
  <tr>
    <td align="center"><img src="docs/screenshots/bensin.png" alt="Riwayat bensin dengan km per liter dan prediksi"><br><b>Bensin</b><br>Km per liter dan prediksi isi berikutnya</td>
    <td align="center"><img src="docs/screenshots/tambah-bensin.png" alt="Form isi bensin"><br><b>Isi bensin</b><br>Jumlah liter dihitung otomatis</td>
    <td align="center"><img src="docs/screenshots/setting.png" alt="Halaman Setting untuk cadangan data dan kendaraan"><br><b>Setting</b><br>Cadangan data, kendaraan, dan akun</td>
  </tr>
</table>

<sub>Semua data di gambar adalah data karangan.</sub>

## Fitur

**Perjalanan**
- 11 titik dari berangkat sampai pulang, masing-masing dengan jam. Odometer dan bis diisi di titik yang memerlukannya.
- Bisa mengisi tanggal lampau, melewati langkah, mengubah isi, dan mengurungkan.
- Odometer format Indonesia, misalnya `12.345,6`.

**Jam kerja**
- Terlambat dihitung dari jam masuk 09:00.
- Label **Over** untuk kerja lebih dari 8 jam, dengan total per bulan.
- Tanda Libur Nasional, Cuti Bersama, Cuti Tahunan, WFH, dan Dinas, lengkap dengan catatan.
- Label **Libur (Lembur)** kalau tetap masuk di hari libur.

**Bensin**
- Untuk beberapa kendaraan, dengan riwayat dan total per bulan.
- Km per liter dihitung dari Full Tank ke Full Tank. Isi Partial di antaranya ikut dijumlahkan.
- Prediksi odometer saat tangki habis.

**Data**
- Export dan import semua data dalam satu file JSON (`.txt`).
- Ekspor CSV untuk Excel.

## Memasang di HP

Perlu Android 8.0 atau lebih baru.

1. Buka [Releases](https://github.com/microsauruz/catat-perjalanan/releases/latest) di browser HP.
2. Unduh file `CatatPerjalanan-1.0.x.apk` di bagian **Assets**.
3. Buka file itu, lalu izinkan pemasangan dari sumber ini.

Untuk memperbarui, pasang APK baru di atas yang lama. **Jangan uninstall**, karena data ikut terhapus.

## Data dan privasi

- Semua catatan disimpan di HP, di penyimpanan privat aplikasi. Tidak ada server.
- Aplikasi tidak meminta izin apa pun, termasuk internet.
- Akun dibuat saat pertama membuka aplikasi. Login ini hanya pengaman ringan: password disimpan tanpa enkripsi dan tidak ikut di file cadangan.
- Import mengganti semua data di HP. Lakukan **Setting > Export data** dulu.

> [!IMPORTANT]
> Buat cadangan secara berkala. Kalau HP hilang atau aplikasinya di-uninstall, file cadangan adalah cara pasti untuk memulihkan catatan.

<details>
<summary>Format file cadangan</summary>

```json
{
  "aplikasi": "catat-perjalanan-umum",
  "versi": 1,
  "days": {
    "2026-12-14": {
      "rumah": { "t": "06:42", "odo": 10445.7 },
      "singgah": { "skip": true },
      "bisPagi": { "t": "07:20", "bus": "AAA.4821", "route": "1A", "seat": 1 },
      "masuk": { "t": "08:51" }
    }
  },
  "fuel": [
    { "id": 1, "d": "2026-12-09", "v": "Motor A", "odo": 10374.7, "bbm": "Pertalite",
      "harga": 10000, "rp": 39500, "liter": 3.95, "full": true }
  ],
  "libur": { "2026-12-25": { "jenis": "Libur Nasional", "ket": "Natal" } },
  "luar": { "2026-12-02": { "jenis": "Dinas", "ket": "Pelatihan di Bandung" } }
}
```

`t` = jam, `odo` = odometer, `seat` = 1 duduk atau 0 berdiri, `skip` = langkah dilewati.

</details>

## Pengembangan

Tampilan dan logikanya ada di satu file HTML tanpa library. Kode Java hanya menampilkan halaman itu, menyimpan file, dan menangani export serta import.

```
app/src/main/
├── assets/index.html      tampilan dan logika aplikasi
├── java/.../MainActivity.java   WebView, penyimpanan, export dan import
└── res/                   ikon, warna, dan tema
.github/workflows/build-apk.yml   build dan rilis otomatis
contoh/data-contoh.txt            data karangan untuk uji coba
scripts/buat-kunci.sh             membuat kunci tanda tangan APK
```

**Mencoba di laptop.** Buka `app/src/main/assets/index.html` di Chrome, lalu tekan F12 dan Ctrl+Shift+M untuk tampilan HP. Datanya tersimpan di browser itu dan terpisah dari HP. Untuk mengisinya, buka **Setting > Import data** dan pilih `contoh/data-contoh.txt`.

**Membuat APK sendiri.** Tidak perlu Android Studio.

1. Fork repo ini, lalu aktifkan Actions di tab **Actions**.
2. Di laptop, jalankan `bash scripts/buat-kunci.sh` lewat Git Bash. Kunci dibuat di luar folder repo.
3. Di **Settings > Secrets and variables > Actions**, isi `KEYSTORE_BASE64` dan `KEYSTORE_PASSWORD` sesuai petunjuk skrip.
4. Push ke `main`. APK terbit di Releases.

Tanpa kedua secret itu, Actions hanya mengecek apakah kodenya bisa di-build.

**Mengubah pengaturan.** Semuanya ada di awal skrip `index.html`:

| Konstanta | Isi |
|---|---|
| `JAM_MASUK` | Batas jam masuk |
| `JAM_KERJA_NORMAL` | Jam kerja sebelum dihitung over |
| `STEPS` | Daftar titik perjalanan. `id` yang sudah dipakai jangan diubah |
| `RUTE_BIS`, `KODE_BIS` | Pilihan rute dan kode bis |
| `SPEK` | Kendaraan, km per liter, dan isi tangki |

> [!WARNING]
> Jangan pernah memasukkan kunci APK ke repo. Simpan salinannya di tempat aman, karena tanpa kunci yang sama aplikasi yang sudah terpasang tidak bisa diperbarui.

## Lisensi

[MIT](LICENSE). Bebas dipakai, diubah, dan dibagikan, asalkan pemberitahuan hak cipta dan lisensinya tetap disertakan.
