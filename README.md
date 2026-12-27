<p align="center">
  <img src="docs/screenshots/banner.png" alt="Catet Aja!: tiga layar aplikasi, yaitu Riwayat, Catat, dan Dashboard">
</p>

<h1 align="center">Catet Aja!</h1>

<p align="center">
  Aplikasi Android untuk mencatat perjalanan rumah ke kantor sampai pulang lagi,<br>
  lengkap dengan jam kerja, logbook, bensin, catatan rumah, dan laporan PDF.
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

Catet Aja! menjawabnya dengan satu tombol besar yang ditekan di setiap titik perjalanan. Jamnya terisi sendiri, dan sisanya dihitung otomatis. Saat aplikasi dibuka, layar pembuka menampilkan tagline “Catet Aja! dulu, Biar tidak terlewat.”, lalu tertutup sendiri setelah 3 detik atau setelah diketuk. Gradasi merah putih tetap. Semua data tersimpan di HP, tanpa server, tanpa iklan, dan tanpa izin internet.

```mermaid
flowchart LR
  A([Rumah]) -->|kendaraan sendiri atau ojek| B([Tempat singgah])
  B -->|motor| C([Parkiran])
  C -->|bus, kereta, atau MRT/LRT| D([Halte kantor])
  D --> E([Check in])
  E -->|kerja| F([Check out])
  F -->|bus, kereta, atau MRT/LRT| G([Halte asal])
  G -->|kendaraan sendiri atau ojek| H([Rumah])
```

## Fitur

| | Yang bisa dilakukan |
|---|---|
| **Perjalanan** | Mencatat 11 titik dari berangkat sampai pulang. Dari rumah dan dari parkiran bisa kendaraan sendiri (dengan odometer) atau ojek. Naik kendaraan bisa bus, kereta, atau MRT/LRT |
| **Kamera odometer** | Membaca angka odometer digital dari kamera, tanpa internet |
| **Kamera meteran listrik** | Membaca angka meteran listrik dari kamera. Prabayar mengutamakan layar digital, pascabayar mengutamakan meteran analog |
| **Jam kerja** | Menghitung telat, lama kerja, dan over. Menandai libur, cuti, WFH, dan dinas |
| **Logbook** | Mencatat pekerjaan harian dengan jam, detail, link meeting, dan status |
| **Bensin** | Menghitung km per liter dan memperkirakan kapan harus isi lagi, untuk tiga kendaraan. Harga Pertalite dan Pertamax bisa diatur di Setting |
| **Listrik** | Satu meter prabayar atau pascabayar. Prabayar mencatat sisa kWh dan isi token. Pascabayar mencatat angka meter yang naik. Pemakaian per catatan, per hari, dan rata-rata harian per bulan |
| **PAM** | Mencatat angka meter air, lalu menghitung pemakaian dalam liter per catatan, per hari, dan per bulan |
| **Rambut** | Mencatat potong rambut: kapan, di mana, siapa, dan biayanya. Jam boleh dikosongkan |
| **Pijet** | Mencatat pijet: kapan, siapa, di mana atau oleh siapa, biaya, dan keterangan. Jam boleh dikosongkan |
| **Servis** | Mencatat servis kendaraan: odometer, jenis servis, bengkel, dan biayanya. Jam boleh dikosongkan |
| **Ramadhan** | Satu halaman per hari untuk puasa, tarawih, tilawah dengan progres khatam, serta sahur dan berbuka |
| **Sakit** | Riwayat sakit keluarga: mulai, penanganan, biaya, dan lama sakit sampai sembuh |
| **Pulsa & Internet** | Mencatat isi pulsa, paket data, dan tagihan internet rumah, dengan harga per GB dan statistik tahunan |
| **Galon & Gas** | Mencatat beli dan pasang galon atau gas, termasuk jarak hari antar pasang barang yang sama |
| **Tinggi & Berat Badan** | Mencatat ukur berat dan tinggi, lalu membandingkan dengan ukur sebelumnya untuk orang yang sama |
| **Keuangan** | Mencatat pengeluaran harian, melihat riwayat per bulan atau semua hari, dashboard bulanan netto dan bruto, pengecualian, ekspor PDF atau TXT, dan impor catatan dari perangkat lain |
| **Dashboard** | Membandingkan waktu untuk kantor dan keluarga |
| **Laporan PDF** | Membuat laporan A4 untuk logbook, perjalanan, bensin, dan keuangan |
| **Data** | Cadangan lewat file atau WhatsApp, import dari Excel lewat JSON, data demo, dan hapus semua data |

<details>
<summary><b>Daftar fitur lengkap</b></summary>

**Perjalanan**
- Setiap titik bisa diganti nama dan ikonnya, atau disembunyikan.
- Peta kecil di header menunjukkan titik yang sudah dilewati hari itu.
- Berangkat dari rumah dan dari parkiran: **Kendaraan sendiri** mencatat odometer. **Ojek** mencatat pilihannya (Gojek, Grab, Maxim, Opang, atau Lainnya) dan biaya rupiah. Pilihan itu tampil di alur catat, riwayat, dan ringkasan hari atau bulan.
- Kalau berangkat pagi pakai ojek, sampai di parkiran cukup catat jam. Jam boleh diubah, termasuk dimundurkan. Kalau kendaraan sendiri, odometer tetap diisi.
- Kalau pulang dari parkiran pakai ojek, sampai rumah cukup catat jam. Jam boleh diubah. Kalau kendaraan sendiri, odometer tetap diisi.
- Saat naik kendaraan, pilih bus, kereta, atau MRT/LRT. Label kodenya **Kode**. Nomor kendaraan boleh dikosongkan, dan tracker tidak menampilkan peringatan kalau nomor belum diisi.
- Daftar rute dan kode diisi sendiri di Setting.
- Bisa mengisi tanggal lampau, melewati langkah, mengubah isi, dan mengurungkan.
- Odometer memakai format Indonesia, misalnya `12.345,6`.
- Cadangan lama tetap bisa diimpor. Catatan tanpa mode ojek dibaca sebagai kendaraan sendiri. Catatan tanpa jenis kendaraan dibaca sebagai bus. Nomor yang kosong tidak menggagalkan impor.

**Kamera odometer**
- Tekan ikon kamera di samping kolom odometer, paskan layarnya ke kotak, lalu cocokkan angkanya sebelum menekan **Pakai**.
- Angka dibandingkan dengan odometer terakhir. Kalau kurang jelas atau selisihnya terlalu jauh, aplikasi memberi peringatan.
- Bisa juga memilih foto dari galeri, atau tetap mengetik sendiri.
- Hanya untuk odometer digital 6 digit dengan satu angka di belakang koma. Odometer putar dan model layar lain belum didukung.

**Kamera meteran listrik**
- Di input listrik, tekan ikon kamera di samping kolom meteran, paskan angkanya ke kotak, lalu cocokkan sebelum menekan **Pakai**.
- Hasil bacaan masuk ke kolom dan tetap bisa dikoreksi manual.
- **Prabayar** mengutamakan layar digital. **Pascabayar** mengutamakan meteran analog. Kalau cara utama kurang jelas, cara yang lain dicoba.
- Kalau bacaan gagal, tekan **Ketik saja** dan isi angkanya sendiri.
- Bisa juga memilih foto dari galeri. Foto dibaca di HP, lalu dibuang. Tidak disimpan dan tidak dikirim.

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
- Saat menambah isi bensin, harga per liter terisi dari Setting sesuai jenis BBM: Pertalite Rp 10.000 dan Pertamax Rp 15.950, kecuali sudah diubah. Harga di form masih bisa diganti untuk catatan itu. Mengubah jenis BBM di form baru mengganti harga jika harga masih sama dengan harga Setting jenis sebelumnya. Catatan lama tetap memakai harga yang tersimpan.

**Listrik**
- Satu aplikasi untuk satu meter. Saat pertama membuka halaman Listrik, pilih **Prabayar** atau **Pascabayar**. Pilihan ini ada di halaman Listrik, bukan di Setting, dan bisa diubah kemudian dari halaman yang sama.
- **Prabayar**: angka meter (sisa kWh) turun saat dipakai dan naik saat isi token. Bagian **Catat**: hari dan tanggal, jam, dan sisa kWh. **Isi token** mencatat sisa sebelum isi, kWh token, dan sisa setelah isi. Kolom sisa meter bisa diisi dari foto.
- **Pascabayar**: angka meter naik terus. Pemakaian = selisih bacaan. Isi token disembunyikan, dan logika token prabayar tidak dipakai. Kolom angka meter bisa diisi dari foto.
- Kalau jenis meter diganti di tengah jalan, itu dianggap ganti meter. Hitungan sesi baru tidak disambungkan ke sesi lama. Riwayat lama tetap tampil, dengan penanda jenis meter dan nomor sesi.
- Catatan listrik lama tanpa jenis meter dibaca sebagai prabayar. Impor cadangan lama tetap jalan.
- Bagian **Statistik**: pemakaian sejak catatan sebelumnya di sesi yang sama, total per hari, dan riwayat harian per bulan.
- Setiap bulan di riwayat menampilkan jumlah hari yang punya catatan dan **Rata-rata harian**. Token, sisa yang naik tanpa token, dan angka pascabayar yang turun tidak ikut dijumlahkan.
- Semua angka dihitung ulang dari urutan tanggal dan jam, jadi tetap benar setelah catatan diubah, dihapus, atau diisi tidak urut.

**PAM**
- Untuk meter air yang angkanya hanya naik. Bagian **Catat**: hari dan tanggal, jam (terisi jam sekarang, bisa diubah), dan angka meter dalam m³ dengan 2 desimal, misalnya `44,10`. Boleh berkali-kali sehari.
- Pemakaian = angka sekarang dikurangi angka sebelumnya, ditampilkan dalam liter. Contoh: `44,10` lalu `44,17` = 70 liter.
- Angka yang lebih kecil dari catatan sebelumnya diberi tanda dan tidak ikut dijumlahkan.
- Bagian **Statistik**: pemakaian per catatan dan per hari, lalu riwayat per bulan. Setiap bulan menampilkan jumlah hari yang punya catatan, liter dari catatan pertama sampai terakhir di bulan itu, dan **Rata-rata harian** (liter itu dibagi jumlah hari di antara kedua tanggalnya; "–" kalau semua catatan bulan itu di satu tanggal).

**Rambut**
- Dibuka langsung di daftar, terbaru di atas, dengan tombol **+ Catat potong rambut**.
- Isi tanggal, jam (boleh kosong; tekan **+ Tambah jam** untuk mengisinya dengan jam sekarang, **Hapus jam** untuk mengosongkannya lagi), lokasi, siapa yang potong rambut, dan biaya dalam rupiah bulat. Isi 0 kalau gratis.
- Nama dan lokasi yang pernah dipakai muncul sebagai saran. Memilih nama mengisi lokasi dan biaya terakhirnya.
- Daftar dikelompokkan per bulan dengan jumlah dan total biaya, dan menunjukkan berapa hari sejak potong sebelumnya untuk orang yang sama.
- Ketuk catatan untuk mengubah atau menghapusnya. Hapus bisa diurungkan.

**Pijet**
- Dibuka langsung di daftar, terbaru di atas, dengan tombol **+ Catat pijet**.
- Isi tanggal, jam (boleh kosong; **+ Tambah jam** dan **Hapus jam** seperti Rambut), siapa yang dipijet, lokasi atau tukang pijet (satu kolom), biaya dalam rupiah bulat (isi 0 kalau gratis), dan keterangan (boleh kosong).
- Nama dan lokasi yang pernah dipakai muncul sebagai saran. Memilih nama mengisi lokasi terakhirnya, dan memilih lokasi mengisi biaya terakhir di sana.
- Daftar dikelompokkan per bulan dengan jumlah dan total biaya, dan menunjukkan berapa hari sejak pijet sebelumnya untuk orang yang sama.
- Ketuk catatan untuk mengubah atau menghapusnya. Hapus bisa diurungkan.

**Servis**
- Dibuka langsung di daftar, terbaru di atas, dengan tombol **+ Catat servis**. Bisa disaring per kendaraan.
- Isi kendaraan (dipilih dari kendaraan di Setting), tanggal, jam (boleh kosong, sama seperti Rambut), odometer, catatan servis, lokasi (boleh kosong), dan biaya dalam rupiah bulat.
- Odometer memakai format yang sama dengan Bensin, lengkap dengan tombol koma dan kamera odometer. Odometer yang lebih kecil dari catatan bensin atau servis sebelumnya diperingatkan dulu.
- Catatan servis (misalnya Ganti Oli) dan lokasi yang pernah dipakai muncul sebagai saran.
- Daftar dikelompokkan per bulan dengan jumlah dan total biaya, dan menunjukkan jarak km sejak servis sebelumnya untuk kendaraan yang sama.
- Ketuk catatan untuk mengubah atau menghapusnya. Hapus bisa diurungkan.

**Ramadhan**
- Bagian **Catat** berisi satu halaman untuk satu tanggal (bawaannya hari ini, bisa diganti lewat kalender). Setiap tanggal hanya punya satu catatan; membuka tanggal yang sudah tercatat menampilkan isinya untuk diubah.
- **Puasa**: puasa penuh, batal, atau tidak puasa (uzur), dengan alasan singkat yang boleh kosong.
- **Tarawih / shalat malam**: hadir atau tidak. Kalau hadir, pilih di rumah atau masjid (nama masjid dengan saran dari catatan sebelumnya) dan jumlah rakaat (boleh kosong, ada pilihan cepat 8, 11, 20, 23).
- **Tilawah**: satu hari boleh berisi beberapa bacaan, masing-masing per juz, per rentang halaman, atau per surah, ditambah catatan bebas.
- **Sahur dan berbuka**: lokasi Di rumah (bawaan), Kantor, Jalan, atau Bukber. Jam tersembunyi sampai **+ Tambah jam** ditekan, seperti Rambut.
- Bagian **Riwayat**: daftar hari terbaru di atas, setiap baris merangkum keempat bagian. Ketuk baris untuk membuka tanggal itu.
- **Progres khatam** dihitung dalam halaman mushaf standar Madinah (604 halaman):
  - Rentang halaman dihitung apa adanya.
  - Juz 1 = halaman 1–21, juz 2 sampai 29 masing-masing 20 halaman (juz 2 = 22–41, juz 29 = 562–581), juz 30 = halaman 582–604.
  - Surah dihitung dari halaman awalnya sampai satu halaman sebelum surah berikutnya dimulai, paling sedikit halaman awalnya sendiri. Halaman yang dipakai bersama dua surah masuk ke surah yang dimulai di halaman itu.
  - Halaman yang dibaca ulang dalam satu khatam hanya dihitung sekali. Persen = halaman berbeda yang sudah dibaca ÷ 604 × 100, dibulatkan ke bawah. Juz yang semua halamannya sudah terbaca ditampilkan terpisah sebagai **Juz lengkap**.
  - Nyalakan **Mulai khatam baru di tanggal ini** untuk memulai hitungan dari nol mulai tanggal itu. Khatam sebelumnya tetap tercantum di Riwayat.

**Sakit**
- Dibuka langsung di daftar dengan tombol **+ Catat sakit**. Yang masih sakit ada paling atas di bagian **Masih sakit**, dengan tombol **Sudah sembuh hari ini**. Riwayat yang sudah sembuh ada di bawahnya, terbaru di atas, dikelompokkan per bulan. Kalau ada lebih dari satu orang, daftar bisa disaring per orang.
- Isi tanggal mulai sakit, siapa yang sakit, sakit apa (keduanya dengan saran dari catatan sebelumnya), dan catatan (boleh kosong).
- **Penanganan**: Tidak berobat, Beli obat saja, atau Berobat ke dokter. **Minum obat** (Ya/Tidak) otomatis Ya saat memilih Beli obat saja, dan tetap bisa diubah. Kalau berobat, isi apotek, klinik, atau dokter (boleh kosong, dengan saran) dan total biaya berobat dalam rupiah bulat (boleh kosong).
- **Status**: Masih sakit atau Sudah sembuh. Kalau sembuh, isi tanggal sembuh, yang harus sama atau sesudah tanggal mulai. Lama sakit dihitung termasuk hari pertama dan hari sembuh, jadi mulai dan sembuh di hari yang sama = 1 hari. Yang masih sakit menampilkan hari ke berapa.
- Ketuk catatan untuk mengubah atau menghapusnya. Hapus bisa diurungkan.

**Pulsa & Internet**
- Bagian **Catat** berisi daftar isi pulsa dan tagihan, terbaru di atas, dikelompokkan per bulan dengan jumlah dan total bayar, serta tombol **+ Catat pulsa atau tagihan**.
- Di form, pilih jenis dulu: **Pulsa**, **Paket data**, atau **Tagihan internet**. Di bawahnya ada tanggal dan jam (boleh kosong; **+ Tambah jam** dan **Hapus jam** seperti Rambut). Chip provider mengikuti jenis yang dipilih.
- Untuk Pulsa dan Paket data, isi provider (Telkomsel, XL, Indosat, atau Lainnya dengan nama bebas), pemilik kartu (dengan saran), dan jumlah bayar dalam rupiah bulat.
- Untuk Pulsa, jawab **Pulsa ini dijadikan paket data?**. Kalau ya, isi kuota dalam GB (boleh desimal, misalnya 1,5) dan harga paket. Untuk Paket data, isi kuota; harganya diambil dari jumlah bayar.
- Harga per GB = harga paket (atau jumlah bayar untuk paket langsung) ÷ GB, dibulatkan ke rupiah terdekat. Angkanya tampil langsung di form dan di daftar.
- Untuk **Tagihan internet**, pilih provider IconNet, Balifiber, IndiHome, atau Lainnya dengan nama bebas, lalu isi jumlah bayar. Tidak ada pemilik kartu dan tidak ada GB, karena satu rumah cukup satu internet. Di daftar, barisnya tampil berbeda, misalnya **Tagihan internet · IndiHome**. Catatan lama yang providernya PLN tetap tampil apa adanya.
- Bagian **Statistik** untuk satu tahun (bisa diganti dengan tombol ‹ ›): total bayar pulsa dan paket, jumlah isi, total GB, rata-rata per GB, serta tabel per provider dan per pemilik kartu. Tulisan tahun berada di tengah vertikal di antara tombol geser kiri dan kanan. Tagihan internet tampil sebagai baris **Internet rumah** tersendiri dan tidak ikut hitungan GB, per GB, maupun tabel.
- Di HP, total Rupiah pada statistik itu ditampilkan lebih kecil supaya muat satu baris. Angka dan cara hitungnya tidak berubah.
- Rata-rata per GB = total harga paket data ÷ total GB. Pulsa yang tidak dijadikan paket tidak ikut dihitung.
- Ketuk catatan untuk mengubah atau menghapusnya. Hapus bisa diurungkan.

**Galon & Gas**
- Satu menu untuk galon dan gas. Dibuka langsung di daftar, terbaru di atas, dengan tombol **+ Catat galon atau gas**.
- Setiap catatan wajib memilih **Galon** atau **Gas**, lalu penanda **Beli**, **Pasang**, atau keduanya. Minimal salah satu.
- Kalau beli: tanggal beli wajib. Harga dalam rupiah bulat dan lokasi beli (misalnya nama warung) boleh kosong.
- Kalau pasang: tanggal pasang wajib.
- Jam boleh kosong; **+ Tambah jam** dan **Hapus jam** seperti Rambut.
- Di daftar: label Galon atau Gas, label Beli dan/atau Pasang. Untuk catatan pasang, tampil berapa hari dari pasang sebelumnya barang yang sama. Pasang pertama menulis **Belum ada pembanding**.
- Urutan memakai tanggal pasang kalau ada, selain itu tanggal beli.
- Ketuk catatan untuk mengubah atau menghapusnya. Hapus bisa diurungkan.

**Tinggi & Berat Badan**
- Dibuka langsung di daftar, terbaru di atas, dengan tombol **+ Catat ukur badan**.
- Siapa yang diukur wajib. Tanggal ukur wajib. Jam boleh kosong seperti Rambut.
- Berat dalam kg, boleh 2 angka di belakang koma, tidak wajib. Tinggi dalam cm, bilangan bulat tanpa desimal, tidak wajib. Minimal salah satu harus diisi.
- Di daftar: siapa, apa yang diukur (BB, TB, atau BB & TB), nilai yang diisi, dan dibanding ukur terakhir orang yang sama: naik, turun, atau tetap untuk tiap ukuran yang ada di kedua catatan, plus jarak harinya. Ukur pertama orang itu menulis **Belum ada pembanding**.
- Aplikasi tidak menghitung IMT dan tidak memberi saran medis.
- Ketuk catatan untuk mengubah atau menghapusnya. Hapus bisa diurungkan.

**Keuangan**
- Mencatat hari ini sudah keluar uang untuk apa. Isiannya tanggal, pengeluaran tentang apa, dan jumlah rupiah.
- Nama orang yang mengeluarkan uang diatur hanya di Setting, paling banyak 2 orang. Contohnya Ayah dan Bunda, dan namanya bisa diubah.
- Tombol orang muncul hanya jika sudah diatur lebih dari 1 orang. Kalau belum diatur, atau hanya 1 orang, tombol itu tidak muncul.
- Bagian **Catat** untuk input harian. Bagian **Riwayat** bisa ditampilkan **Per bulan** atau **Semua**. Per bulan menampilkan satu bulan, terbaru di atas, dan bisa diganti dengan tombol ‹ › atau digeser ke kiri atau kanan. Semua menampilkan seluruh catatan per hari, terbaru di atas. Di Riwayat, tombol **Ekspor** dan **Import** sama seperti di Dashboard.
- Kalau Setting berisi 2 nama, daftar di Catat dan Riwayat dikelompokkan menjadi subkotak per nama, misalnya Ayah dan Bunda. Di bawah ringkasan hari, misalnya `3 catatan · Rp 75.000`, ada baris total per orang: `Ayah : Rp 35.000` dan `Bunda : Rp 40.000`. Nama mengikuti Setting. Header di dalam kotak hanya `Ayah :` dan `Bunda :`, tanpa angka di sisi kanan. Ikon pengecualian tetap ada di catatan yang ditandai.
- Kalau Setting tidak berisi 2 nama, tidak ada subkotak nama dan tidak ada baris total per orang. Daftar tetap satu kotak seperti pemakaian satu orang.
- Saat Simpan, jika sudah ada catatan dengan tanggal sama, keterangan sama, dan rupiah sama, catatan tidak langsung disimpan. Aplikasi menampilkan peringatan bahwa catatan itu sama. Jika masih yakin, tekan Simpan sekali lagi. Perubahan tanggal, keterangan, rupiah, atau nama sebelum simpan kedua membatalkan konfirmasi. Nama orang tidak termasuk syarat dobel.
- Bagian **Dashboard** untuk bulan yang dipilih. Bulan berjalan dihitung dari tanggal 1 sampai hari ini. Bulan lain dihitung sebulan penuh. Bagian atas menampilkan dua informasi: total pengeluaran netto dan konsumsi harian netto setelah dikurangi pengecualian, lalu total pengeluaran bruto dan konsumsi harian bruto. Konsumsi harian adalah total itu dibagi jumlah harinya. Di HP, angka Rupiah ditampilkan lebih kecil supaya muat satu baris.
- Kalau Setting tidak berisi 2 nama, dashboard tetap menampilkan **Pengeluaran Bruto**, **Pengecualian**, dan **Pengeluaran Netto**, tanpa nama orang.
- Kalau 2 orang diatur, dashboard menampilkan per orang: pengeluaran bruto, pengecualian orang itu sendiri, dan pengeluaran netto setelah dikurangi pengecualiannya. Pengecualian Bunda memakai catatan Bunda, bukan catatan Ayah.
- Bagian **Pengecualian** terpisah dari input awal. Pilih bulan, gulir daftar, centang beberapa catatan, lalu simpan. Catatan yang ditandai hanya mendapat ikon kecil di daftar, tanpa teks keterangan.
- Di Dashboard dan Riwayat, tombol **Ekspor** dan **Import** punya jarak dari kotak di bawahnya. **Ekspor** membuka pilihan **Ekspor PDF** atau **Ekspor TXT**.
- **Ekspor PDF** membuat laporan keuangan per bulan.
- **Ekspor TXT** dipakai untuk memindahkan catatan keuangan ke perangkat lain. Contohnya Bunda mengisi di perangkatnya, lalu file itu diimpor ke perangkat Ayah. Catatan Ayah juga bisa diimpor ke Bunda. Saat ekspor TXT, pilih **Simpan ke perangkat** atau **Kirim ke WhatsApp**. Kirim ke WhatsApp memakai pola yang sama dengan cadangan data. Kirim WhatsApp belum diuji di HP sungguhan.
- **Import** di Dashboard dan Riwayat hanya untuk file TXT keuangan. Nama orang di file harus juga ada di Setting perangkat tujuan. Kalau ada nama yang tidak dikenal, impor ditolak dan dijelaskan bahwa profil nama harus sama, misalnya kedua perangkat punya Ayah dan Bunda. Kalau cocok, hanya catatan yang belum ada yang ditambahkan, termasuk yang tanggalnya mundur. Catatan yang sudah ada tidak digandakan. Pengecualian ikut terbawa.
- Cadangan JSON ikut menyimpan catatan keuangan dan nama orang. File cadangan lama tanpa bagian itu tetap bisa diimpor. Impor cadangan JSON tetap mengganti semua data, terpisah dari Import keuangan.

**Lainnya**
- Tab kelima berisi kotak fitur tambahan, dari yang sering dipakai. Urutannya kiri ke kanan lalu baris berikutnya: Listrik, PAM, Bensin, Tinggi & Berat Badan, Pulsa & Internet, Galon & Gas, Rambut, Servis, Sakit, Pijet, Ramadhan, Keuangan. Keuangan sudah bisa dibuka, tidak lagi Coming soon.

**Laporan PDF**
- Logbook per bulan: jam kerja, over, dan kegiatan setiap hari.
- Perjalanan per bulan: versi ringkas satu halaman, atau versi harian dengan semua titik.
- Bensin per tahun: grafik biaya per bulan, biaya per km, dan rincian per kendaraan.
- Keuangan per bulan: total, konsumsi harian, rincian per orang jika 2 nama diatur, dan daftar pengeluaran. Catatan pengecualian ditandai di daftar laporan.

**Data**
- Export dan import semua data dalam satu file JSON (`.txt`), termasuk catatan keuangan dan nama orang di menu Keuangan. Cadangan lama tanpa bagian Keuangan tetap bisa diimpor.
- Pindah catatan keuangan antar perangkat memakai **Ekspor TXT** dan **Import** di Dashboard atau Riwayat Keuangan, bukan cadangan JSON. Nama di Setting kedua perangkat harus sama.
- Import bensin, logbook, listrik, PAM, rambut, pijet, servis, Ramadhan, sakit, Pulsa & Internet, Galon & Gas, dan Tinggi & Berat Badan menambah data, tidak menghapus yang sudah ada. Tombol pulsa di Setting tetap bertuliskan **Import pulsa**. Tombol badan bertuliskan **Import tinggi & berat**.
- Data demo untuk mencoba semua tab dan laporan. Logbook tetap dari 1 Januari sampai hari ini. Perjalanan, bensin, listrik, PAM, rambut, servis, sakit, pijet, pulsa, galon, gas, tinggi dan berat, serta keuangan mulai awal bulan tiga bulan lalu sampai kemarin. Hari ini dikosongkan supaya bisa dicoba. Beberapa hari perjalanan memakai ojek pagi, ojek pulang, kereta, atau MRT/LRT, dengan pola jam yang sama. Nama di data demo adalah Aku, Istri, Anak 1, dan Anak 2. Nama keuangan di data demo adalah Ayah dan Bunda.
- Hapus data per menu di Setting: perjalanan, logbook, bensin, listrik, PAM, rambut, servis, Ramadhan, pijet, sakit, pulsa dan internet, galon dan gas, tinggi dan berat, serta keuangan. Bagian ini disembunyikan secara bawaan. Tekan **Tampilkan hapus data per menu** untuk membuka tombolnya, lalu **Sembunyikan hapus data per menu** untuk menutupnya lagi. Setiap hapus minta ketik HAPUS, dan menu lain tidak ikut terhapus.
- Hapus semua data, dengan konfirmasi dan tombol Urungkan.

**Setting**
- **Export data** menawarkan dua pilihan: **Export to File** menyimpan file cadangan seperti sebelumnya, dan **Kirim ke WhatsApp** membagikan file cadangan yang sama. Kirim ke WhatsApp memakai aplikasi WhatsApp yang terpasang di HP. Kalau WhatsApp tidak bisa dibuka, aplikasi menampilkan pesan dan tidak gagal diam-diam.
- **Tambah dari file** disembunyikan secara bawaan. Tekan **Tampilkan tambah dari file** untuk membuka tombol import dan contoh file, lalu **Sembunyikan tambah dari file** untuk menutupnya lagi.
- **Hapus data per menu** disembunyikan secara bawaan, sama seperti Tambah dari file. Tekan **Tampilkan hapus data per menu** untuk membuka tombolnya, lalu **Sembunyikan hapus data per menu** untuk menutupnya lagi. **Hapus semua data** tetap terlihat.
- **Siapa yang mengeluarkan uang** mengatur paling banyak 2 nama untuk menu Keuangan. Tombol orang di input Keuangan muncul hanya jika kedua nama diisi.
- **Harga BBM** mengatur harga per liter Pertalite dan Pertamax. Bawaannya Rp 10.000 dan Rp 15.950. Angka itu dipakai sebagai isian awal di input Bensin.
- Kartu lain di Setting tetap ada: Import data, data demo, jam kerja, titik, bis, kendaraan, nama lengkap, akun, hapus semua data, tentang aplikasi, dan keluar.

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

### Pembuka dan Lainnya

<table>
  <tr>
    <td align="center" width="33%"><img src="docs/screenshots/splash.png" alt="Layar pembuka dengan tagline Catet Aja! dulu, Biar tidak terlewat."><br><b>Pembuka</b><br>Tertutup sendiri setelah 3 detik atau setelah diketuk</td>
    <td align="center" width="33%"><img src="docs/screenshots/listrik.png" alt="Catatan listrik meter prabayar"><br><b>Listrik</b><br>Sisa kWh dan isi token</td>
    <td align="center" width="33%"><img src="docs/screenshots/listrik-statistik.png" alt="Statistik listrik dengan rata-rata harian"><br><b>Statistik listrik</b><br>Hari tercatat dan rata-rata harian</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/pam.png" alt="Statistik pemakaian air PAM"><br><b>PAM</b><br>Pemakaian air dalam liter</td>
    <td align="center"><img src="docs/screenshots/rambut.png" alt="Daftar potong rambut"><br><b>Rambut</b><br>Siapa, di mana, dan biayanya</td>
    <td align="center"><img src="docs/screenshots/servis.png" alt="Daftar servis kendaraan"><br><b>Servis</b><br>Odometer, bengkel, dan biaya</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/ramadhan.png" alt="Riwayat Ramadhan dengan progres khatam"><br><b>Ramadhan</b><br>Puasa, tarawih, tilawah, dan khatam</td>
    <td align="center"><img src="docs/screenshots/pijet.png" alt="Daftar pijet"><br><b>Pijet</b><br>Siapa, tempat, dan biaya</td>
    <td align="center"><img src="docs/screenshots/sakit.png" alt="Riwayat sakit keluarga"><br><b>Sakit</b><br>Yang masih sakit dan yang sudah sembuh</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/pulsa.png" alt="Daftar pulsa, paket data, dan tagihan internet"><br><b>Pulsa &amp; Internet</b><br>Pulsa, paket data, dan tagihan internet</td>
    <td align="center"><img src="docs/screenshots/pulsa-statistik.png" alt="Statistik tahunan pulsa dan internet rumah"><br><b>Statistik pulsa</b><br>Harga per GB dan internet rumah</td>
    <td align="center"><img src="docs/screenshots/galon.png" alt="Daftar beli dan pasang galon atau gas"><br><b>Galon &amp; Gas</b><br>Beli, pasang, dan jarak antar pasang</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/badan.png" alt="Daftar ukur tinggi dan berat badan"><br><b>Tinggi &amp; Berat Badan</b><br>Siapa, nilai, dan selisih ukur sebelumnya</td>
    <td></td>
    <td></td>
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
    <td align="center"><img src="docs/screenshots/lainnya.png" alt="Tab Lainnya dengan kotak Listrik, PAM, Bensin, Tinggi &amp; Berat Badan, Pulsa &amp; Internet, Galon &amp; Gas, Rambut, Servis, Sakit, Pijet, Ramadhan, dan Keuangan"><br><b>Lainnya</b><br>Fitur tambahan, termasuk Keuangan</td>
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
  <tr>
    <td align="center"><img src="docs/screenshots/setting-tertutup.png" alt="Setting dengan Tambah dari file tersembunyi"><br><b>Setting</b><br>Tambah dari file tersembunyi</td>
    <td align="center"><img src="docs/screenshots/setting-terbuka.png" alt="Setting setelah Tambah dari file ditampilkan"><br><b>Tambah dari file</b><br>Bisa ditampilkan dan disembunyikan lagi</td>
    <td align="center"><img src="docs/screenshots/setting-export.png" alt="Pilihan Export to File dan Kirim ke WhatsApp"><br><b>Export data</b><br>File atau aplikasi WhatsApp di HP</td>
  </tr>
</table>

</details>

<sub>Semua nama dan data di gambar adalah karangan.</sub>

## Memasang di HP

Perlu Android 8.0 atau lebih baru.

1. Buka [Releases](https://github.com/microsauruz/catat-perjalanan/releases/latest) di browser HP.
2. Unduh file `CatetAja-<versi>.apk` di bagian **Assets**.
3. Buka file itu, lalu izinkan pemasangan dari sumber ini.
4. Buat akun, lalu coba **Setting > Muat data demo** untuk melihat isinya.

Kalau sudah selesai mencoba, tekan **Setting > Hapus semua data** dan mulai mencatat.

> [!TIP]
> Untuk memperbarui, pasang APK baru di atas yang lama. **Jangan uninstall**, karena data ikut terhapus.

## Data dan privasi

- Semua catatan disimpan di penyimpanan privat aplikasi di HP. Tidak ada server.
- Satu-satunya izin yang diminta adalah kamera, dan hanya saat tombol kamera odometer atau meteran listrik ditekan. Kalau ditolak, angkanya tetap bisa diketik.
- Foto odometer dan meteran listrik dibaca di HP, lalu dibuang. Tidak disimpan dan tidak dikirim. Aplikasi tidak punya izin internet.
- Login hanya pengaman ringan: password disimpan tanpa enkripsi, dan tidak ikut di file cadangan.
- File cadangan dan laporan perjalanan memuat rutinitasmu. Pikirkan dulu sebelum membagikannya.
- **Setting > Import data** mengganti semua data di HP, jadi lakukan **Export data** dulu. **Export data** bisa disimpan sebagai file atau dikirim lewat aplikasi WhatsApp di HP.

Buat cadangan secara berkala. Kalau HP hilang atau aplikasinya di-uninstall, file cadangan adalah cara pasti untuk memulihkan catatan.

<details>
<summary><b>Memindahkan catatan dari Excel</b></summary>

Ubah catatanmu menjadi file JSON (`.txt` atau `.json`), lalu buka **Setting**, tekan **Tampilkan tambah dari file**, lalu **Import bensin**, **Import logbook**, **Import listrik**, **Import PAM**, **Import rambut**, **Import pijet**, **Import servis**, **Import Ramadhan**, **Import sakit**, **Import pulsa**, **Import galon & gas**, atau **Import tinggi & berat**. Tombol pulsa untuk Pulsa & Internet. Aplikasi menampilkan ringkasan dulu, melewati catatan yang sudah ada, dan menyebutkan baris yang salah.

Contoh lengkap: [bensin](contoh/contoh-import-bensin.txt), [logbook](contoh/contoh-import-logbook.txt), [listrik](contoh/contoh-import-listrik.txt), [PAM](contoh/contoh-import-pam.txt), [rambut](contoh/contoh-import-rambut.txt), [pijet](contoh/contoh-import-pijet.txt), [servis](contoh/contoh-import-servis.txt), [Ramadhan](contoh/contoh-import-ramadhan.txt), [sakit](contoh/contoh-import-sakit.txt), [Pulsa & Internet](contoh/contoh-import-pulsa.txt), [Galon & Gas](contoh/contoh-import-galon.txt), dan [Tinggi & Berat Badan](contoh/contoh-import-badan.txt).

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

| Listrik | Isi |
|---|---|
| `tanggal`, `jam` | Wajib. Jam ditulis 24 jam, misalnya `06:10` |
| `sisa` | Angka meter dalam kWh, misalnya `42.35` atau `"42,35"`. Prabayar: sisa kWh. Pascabayar: angka meter yang naik. Untuk isi token: sisa setelah isi |
| `token` | Hanya untuk meter prabayar: kWh yang diisi |
| `sebelum` | Boleh kosong: sisa sebelum isi token. Kalau kosong, dihitung dari `sisa` dikurangi `token` |

| PAM | Isi |
|---|---|
| `tanggal`, `jam` | Wajib. Jam ditulis 24 jam, misalnya `06:00` |
| `meter` | Angka meter dalam m³, misalnya `44.10` atau `"44,10"`. Dibulatkan ke 2 desimal |

| Rambut | Isi |
|---|---|
| `tanggal` | Wajib |
| `jam` | Boleh kosong. Jam ditulis 24 jam, misalnya `15:30` |
| `nama`, `lokasi` | Wajib: siapa yang potong rambut dan di mana |
| `biaya` | Rupiah bulat, misalnya `35000` atau `"Rp 35.000"`. Isi `0` kalau gratis |

| Pijet | Isi |
|---|---|
| `tanggal` | Wajib |
| `jam` | Boleh kosong. Jam ditulis 24 jam, misalnya `19:30` |
| `nama` | Siapa yang dipijet |
| `lokasi` | Tempat atau nama tukang pijet |
| `biaya` | Rupiah bulat, misalnya `100000` atau `"Rp 100.000"`. Isi `0` kalau gratis |
| `keterangan` | Boleh kosong |

| Servis | Isi |
|---|---|
| `tanggal` | Wajib |
| `jam` | Boleh kosong. Jam ditulis 24 jam, misalnya `13:30` |
| `kendaraan` | Harus sama dengan kendaraan di Setting |
| `odometer` | `9050.4` atau `"9.050,4"` |
| `catatan` | Wajib, misalnya `Ganti Oli` atau `Service Rutin` |
| `lokasi` | Boleh kosong, misalnya nama bengkel |
| `biaya` | Rupiah bulat, misalnya `55000` atau `"Rp 55.000"`. Isi `0` kalau gratis |

| Ramadhan | Isi |
|---|---|
| `tanggal` | Wajib. Satu catatan per tanggal; tanggal yang sudah ada dilewati |
| `puasa` | Wajib: `penuh`, `batal`, atau `uzur` (atau `Puasa penuh`, `Tidak puasa (uzur)`) |
| `alasan` | Boleh kosong, hanya untuk batal atau uzur |
| `tarawih`, `tempat`, `masjid`, `rakaat` | Boleh kosong. `tarawih` = `hadir` atau `tidak`, `tempat` = `rumah` atau `masjid`, `rakaat` 1 sampai 40 |
| `tilawah` | Daftar bacaan, boleh kosong: `{"juz": 1}`, `{"juz": "2-3"}`, `{"halaman": "22-35"}`, `{"surah": "Al-Mulk"}`, `{"surah": "Al-Kahf - Maryam"}` (rentang surah dipisah ` - ` berspasi) |
| `catatan_tilawah`, `khatam_baru` | Boleh kosong. `khatam_baru: true` memulai khatam baru di tanggal itu |
| `sahur`, `berbuka` | `{"jam": "04:05", "lokasi": "Di rumah"}`. Jam boleh kosong, lokasi `Di rumah` (bawaan), `Kantor`, `Jalan`, atau `Bukber` |

| Sakit | Isi |
|---|---|
| `tanggal` | Wajib. Tanggal mulai sakit |
| `nama`, `penyakit` | Wajib |
| `penanganan` | Boleh kosong (bawaan `Tidak berobat`): `Tidak berobat`, `Beli obat saja`, atau `Berobat ke dokter` |
| `minum_obat` | Boleh kosong: `ya` atau `tidak`. Bawaannya ya untuk Beli obat saja, tidak untuk yang lain |
| `lokasi`, `biaya` | Boleh kosong, hanya untuk yang berobat. Biaya rupiah bulat, misalnya `35000` atau `"Rp 35.000"` |
| `status`, `tanggal_sembuh` | `Masih sakit` atau `Sudah sembuh`. Tanpa status: sembuh kalau ada `tanggal_sembuh`. Sudah sembuh wajib punya `tanggal_sembuh` yang sama atau sesudah tanggal mulai |
| `catatan` | Boleh kosong |

| Pulsa & Internet | Isi |
|---|---|
| `tanggal` | Wajib |
| `jam` | Boleh kosong. Jam ditulis 24 jam, misalnya `08:15` |
| `provider` | Wajib. Telkomsel, XL, Indosat, atau nama lain. Untuk Tagihan internet: IconNet, Balifiber, IndiHome, atau nama lain |
| `pemilik` | Wajib untuk Pulsa dan Paket data. Untuk Tagihan internet, kosongkan |
| `jumlah` | Wajib. Rupiah bulat, misalnya `100000` atau `"Rp 100.000"` |
| `jenis` | `Pulsa` (bawaan), `Paket data`, atau `Tagihan internet` |
| `jadi_paket` | Untuk Pulsa: `ya` kalau dijadikan paket data |
| `gb` | Wajib untuk Paket data dan Pulsa yang dijadikan paket, misalnya `10` atau `"1,5"` |
| `harga_paket` | Wajib untuk Pulsa yang dijadikan paket |

| Galon & Gas | Isi |
|---|---|
| `barang` | Wajib: `Galon` atau `Gas` |
| `beli`, `pasang` | `ya` atau `tidak`. Minimal salah satu `ya` |
| `tanggal_beli` | Wajib kalau beli |
| `harga` | Boleh kosong. Rupiah bulat, misalnya `22000` atau `"Rp 22.000"` |
| `lokasi` | Boleh kosong, misalnya nama warung |
| `tanggal_pasang` | Wajib kalau pasang |
| `jam` | Boleh kosong. Jam ditulis 24 jam, misalnya `09:15` |

| Tinggi & Berat Badan | Isi |
|---|---|
| `tanggal` | Wajib. Tanggal ukur |
| `jam` | Boleh kosong. Jam ditulis 24 jam, misalnya `06:30` |
| `nama` | Wajib: siapa yang diukur |
| `berat` | Boleh kosong. Kg, paling banyak 2 desimal, misalnya `62.5` atau `"62,5"` |
| `tinggi` | Boleh kosong. Cm bilangan bulat, misalnya `170`. Minimal salah satu dari berat atau tinggi harus diisi |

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
    },
    "2026-12-15": {
      "rumah": { "t": "06:18", "naik": "ojek", "ojek": "Gojek", "rp": 22000 },
      "bisPagi": { "t": "06:55", "kendaraan": "kereta", "route": "1A", "seat": 1 }
    }
  },
  "fuel": [
    { "id": 1, "d": "2026-12-09", "v": "Motor A", "odo": 10374.7, "bbm": "Pertalite",
      "harga": 10000, "rp": 39500, "liter": 3.95, "full": true }
  ],
  "listrik": [
    { "id": 1, "d": "2026-12-14", "t": "06:10", "kwh": 42.35 },
    { "id": 2, "d": "2026-12-14", "t": "19:05", "kwh": 104.3, "awal": 37.6, "tambah": 66.7 }
  ],
  "pam": [
    { "id": 1, "d": "2026-12-14", "t": "06:00", "m3": 44.1 },
    { "id": 2, "d": "2026-12-14", "t": "07:30", "m3": 44.17 }
  ],
  "rambut": [
    { "id": 1, "d": "2026-12-12", "t": "15:30", "nama": "Saya", "lokasi": "Barbershop Mantap", "rp": 35000 },
    { "id": 2, "d": "2026-12-13", "t": "", "nama": "Adik", "lokasi": "Pangkas Rambut Pak Udin", "rp": 20000 }
  ],
  "pijet": [
    { "id": 1, "d": "2026-12-12", "t": "", "nama": "Saya", "lokasi": "Pak Darto (panggil ke rumah)", "rp": 100000, "ket": "Pegal punggung" }
  ],
  "sakit": [
    { "id": 1, "d": "2026-10-05", "nama": "Saya", "penyakit": "Demam", "tangan": "obat", "minum": true, "lokasi": "Apotek K-24", "rp": 35000,
      "status": "sembuh", "sembuh": "2026-10-07", "ctt": "Suhu 38,5" }
  ],
  "pulsa": [
    { "id": 1, "d": "2026-11-02", "t": "08:15", "provider": "Telkomsel", "nama": "Saya", "rp": 100000,
      "jenis": "pulsa", "jadi": true, "gb": 1.5, "harga": 25000 },
    { "id": 2, "d": "2026-11-08", "t": "", "provider": "IndiHome", "nama": "", "rp": 385000,
      "jenis": "internet", "jadi": false, "gb": null, "harga": null }
  ],
  "galon": [
    { "id": 1, "barang": "galon", "beli": true, "pasang": true, "dBeli": "2026-12-01", "dPasang": "2026-12-01",
      "t": "09:15", "rp": 22000, "lokasi": "Warung Bu Siti" },
    { "id": 2, "barang": "gas", "beli": false, "pasang": true, "dBeli": "", "dPasang": "2026-12-10",
      "t": "", "rp": null, "lokasi": "" }
  ],
  "badan": [
    { "id": 1, "d": "2026-12-01", "t": "", "nama": "Saya", "bb": 62.5, "tb": 170 }
  ],
  "uang": [
    { "id": 1, "d": "2026-12-20", "apa": "Belanja dapur", "rp": 85000, "orang": "Bunda" }
  ],
  "orangUang": ["Ayah", "Bunda"],
  "hargaBbm": { "Pertalite": 10000, "Pertamax": 15950 },
  "servis": [
    { "id": 1, "d": "2026-12-06", "t": "13:30", "v": "Motor A", "odo": 10380.4, "rp": 55000, "ket": "Ganti Oli", "lokasi": "Bengkel Jaya Motor" },
    { "id": 2, "d": "2026-12-07", "t": "", "v": "Motor A", "odo": 10410.2, "rp": 0, "ket": "Cek rem", "lokasi": "" }
  ],
  "ramadhan": [
    { "id": 1, "d": "2026-02-19", "puasa": "penuh", "alasan": "", "tarawih": "hadir", "tempat": "masjid", "masjid": "Masjid Al-Ikhlas", "rakaat": 11,
      "tilawah": [{ "j": "juz", "a": 1, "b": 1 }, { "j": "surah", "a": 67, "b": 67 }], "ctt": "", "baru": false,
      "sahur": { "t": "04:05", "lok": "rumah" }, "buka": { "t": "", "lok": "bukber" } }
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

File TXT Keuangan memakai `"aplikasi":"catat-aja-keuangan"`, daftar `orangUang`, dan daftar `uang`. File itu hanya menambah catatan keuangan yang belum ada. Cadangan JSON lengkap tetap memakai `"aplikasi":"catat-perjalanan-umum"`.

`t` = jam, `odo` = odometer, `naik` = `ojek` kalau berangkat dari rumah atau dari parkiran naik ojek (kosong atau `motor` berarti kendaraan sendiri), `ojek` = `Gojek`, `Grab`, `Maxim`, `Opang`, atau `Lainnya`, `kendaraan` = `kereta` atau `mrt` saat naik kendaraan (kosong berarti bus; `mrt` tampil sebagai MRT/LRT), `bus` = kode dan nomor kendaraan, boleh kosong, `route` = rute, `kwh` = angka meter listrik dalam kWh (sisa prabayar, atau bacaan pascabayar; setelah isi token untuk prabayar), `meter` = `prabayar` atau `pascabayar` (kosong berarti prabayar), `sesi` = nomor sesi hitungan listrik, `awal` = sisa sebelum isi token, `tambah` = kWh token, `m3` = angka meter air (m³), `nama` = siapa yang potong rambut, dipijet, sakit, atau diukur, `barang` = `galon` atau `gas`, `beli` dan `pasang` = penanda galon atau gas, `dBeli` = tanggal beli, `dPasang` = tanggal pasang, `bb` = berat kg, `tb` = tinggi cm, `penyakit` = sakit apa, `tangan` = penanganan sakit (`tidak`, `obat`, `dokter`), `minum` = minum obat, `status` = `sakit` atau `sembuh`, `sembuh` = tanggal sembuh, `provider` = provider pulsa atau internet, `jenis` = `pulsa`, `paket`, atau `internet` (tagihan internet rumah, `nama` kosong), `jadi` = menghasilkan kuota data, `gb` = kuota dalam GB, `harga` = harga paket kalau pulsa dijadikan paket, `rp` = biaya ojek, potong rambut, pijet, servis, berobat, harga beli galon/gas, atau jumlah pengeluaran, `apa` = pengeluaran tentang apa, `orang` = siapa yang mengeluarkan uang, `kecuali` = `true` kalau pengeluaran itu pengecualian, `orangUang` = paling banyak 2 nama untuk tombol orang di Keuangan, `hargaBbm` = harga per liter Pertalite dan Pertamax dari Setting, `ket` = catatan servis atau keterangan pijet, `v` = kendaraan, `tilawah` = bacaan Ramadhan (`j` = `juz`, `hal`, atau `surah`, dari `a` sampai `b`), `baru` = khatam baru dimulai di tanggal itu, `lok` = lokasi sahur atau berbuka (`rumah`, `kantor`, `jalan`, `bukber`), `seat` = 1 duduk atau 0 berdiri, `skip` = langkah dilewati, `istirahat` = menit, `bagian` = `pagi`, `kerja`, atau `malam`. Field lama tidak diganti nama. Cadangan lama tanpa `hargaBbm` memakai harga bawaan.

</details>

## Pengembangan

Tampilan dan logikanya ada di satu file HTML tanpa library. Kode Java hanya menampilkan halaman itu, menyimpan file, dan menangani export, kirim file ke WhatsApp, import, serta cetak PDF.

Nama tampilan aplikasi **Catet Aja!**. File APK bernama `CatetAja-<versi>.apk`. `applicationId` tetap `id.catatperjalanan.umum`, jadi pembaruan dipasang di atas aplikasi yang sudah ada.

```
app/src/main/
├── assets/index.html              tampilan dan logika aplikasi
├── java/.../MainActivity.java     WebView, penyimpanan, export, kirim WhatsApp, import, cetak, kamera odometer dan meteran listrik
├── java/.../CadanganProvider.java file cadangan sementara untuk WhatsApp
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

**Catet Aja! tidak boleh dipakai untuk keperluan komersial.** Lisensinya [PolyForm Noncommercial 1.0.0](LICENSE), hak cipta © 2026 microsauruz.

| ✅ Boleh | ❌ Tidak boleh |
|---|---|
| Dipakai sendiri untuk keperluan pribadi | Menjual aplikasi atau kodenya |
| Dioprek untuk belajar atau hobi | Memasang iklan, langganan, atau pembelian di dalamnya |
| Dibagikan gratis, termasuk versi yang sudah diubah | Memasukkannya ke produk atau jasa berbayar |
| Dipakai sekolah, lembaga amal, atau instansi pemerintah | Dipakai perusahaan untuk kegiatan usahanya |

Kalau membagikannya, sertakan file `LICENSE` beserta baris hak cipta di dalamnya. Aplikasi ini diberikan apa adanya, tanpa jaminan.

Kodenya terbuka untuk dilihat, tapi karena ada larangan komersial, ini bukan lisensi *open source* menurut definisi OSI. Tabel di atas hanya ringkasan. Yang berlaku adalah isi `LICENSE`.

Ingin memakainya untuk keperluan komersial? Minta izin tertulis dulu lewat [Issues](https://github.com/microsauruz/catat-perjalanan/issues).
