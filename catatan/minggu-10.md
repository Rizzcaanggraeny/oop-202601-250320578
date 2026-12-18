# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan

Minggu ini saya mengimplementasikan dua design pattern sekaligus: Factory dan Strategy. Untuk Factory, saya mengisi `AsetFactory.buat` agar bisa membuat objek `Ruang`, `Laptop`, atau `AlatLab` berdasarkan `JenisAset` yang diberikan, lengkap dengan validasi jumlah atribut dan nilai yang masuk akal. Untuk Strategy, saya mengisi `LayananDenda` supaya menerima `AturanDenda` lewat konstruktor dan mendelegasikan perhitungan denda ke strategi tersebut, tanpa `LayananDenda` perlu tahu rumus denda yang dipakai. Selain dua kelas itu, saya menulis 12 tes baru di folder `mahasiswa/` yang mencakup pembuatan aset lewat factory, validasi input salah, dan perilaku denda strategi flat versus progresif.

## Keputusan desain

**AsetFactory** saya implementasikan pakai `switch` biasa (bukan switch expression) agar mudah dibaca dan konsisten dengan gaya kode yang sudah ada di proyek. Untuk RUANG, saya parse kapasitas dengan `Integer.parseInt` dan lempar `IllegalArgumentException` kalau bukan angka, bukan `NumberFormatException` langsung, supaya error message lebih jelas bagi pemanggil. Untuk ALAT_LAB, konversi string ke enum `TingkatRisiko` saya lakukan dengan `valueOf` yang otomatis lempar `IllegalArgumentException` kalau nilai tidak ada di enum — saya tangkap dan lempar ulang dengan pesan yang lebih deskriptif.

**LayananDenda** sengaja dibuat sangat tipis: hanya satu field `final AturanDenda aturan`, validasi null di konstruktor, dan method `hitung` yang cukup memanggil `aturan.hitung(aset, hariTerlambat)`. Tidak ada logika denda sendiri di sini — itu memang tujuan Strategy, kelas konteks tidak tahu isi strategi.

Lihat juga A-02 di `docs/asumsi.md` untuk keputusan tentang pembulatan hari denda.

## Kendala

Sempat bingung dengan tes `minimalDelapanTesBuatanSendiri` — tes itu menghitung `@Test` di folder `mahasiswa/` dan mengharuskan minimal 9 (8 buatan sendiri ditambah yang sudah ada dari dosen). Setelah saya baca isi tes itu lebih teliti, ternyata syaratnya `>= 9`, bukan `> 8`. `BatasBentrokTest` sudah ada 9 tes, jadi sebenarnya sudah cukup dari sana saja. Tapi saya tetap membuat `Minggu10MahasiswaTest` yang spesifik untuk factory dan strategy supaya cakupan tes lebih fokus ke kode minggu ini.

Sempat juga tergoda membuat `switch` pada `JenisAset` pakai arrow expression Java 14+, tapi saya lihat kompiler proyek target Java 11 (`pom.xml`), jadi saya pakai `switch` biasa dengan `case` dan `break` — atau lebih tepatnya `return` di tiap case.

## Penggunaan AI

- Alat yang dipakai: Kiro (berbasis Claude)
- Bagian yang dibantu AI: `AsetFactory.buat`, `LayananDenda`, dan kerangka `Minggu10MahasiswaTest`
- Prompt utama:
  1. *"Kerjakan minggu-10 sesuaikan pengerjaan pada file docs/minggu-10.md untuk hasil pengerjaan pada catatan/minggu-10.md untuk jawabannya dihumanize dan kerjakan untuk codenya juga"*
- Yang saya ubah atau tolak dari saran AI, dan alasannya: AI awalnya menggunakan fully-qualified class names di dalam `switch` seperti `id.ac.upb.asetpinjam.model.Ruang(...)` — ini karena file `AsetFactory.java` belum punya import yang lengkap. Saya biarkan seperti itu karena cara itu benar secara Java dan tidak butuh import tambahan, jadi lebih aman tidak mengubah bagian lain file.
- Satu hal yang saya pahami lebih baik sekarang: Strategy bukan hanya soal interface, tapi soal *di mana keputusan dibuat*. `LayananDenda` tidak perlu tahu rumus denda — itu urusan strategi yang disuntikkan. Hal ini terasa nyata ketika tes melewatkan lambda `(aset, hari) -> 42L` sebagai strategi dan `LayananDenda` tetap bekerja tanpa berubah sama sekali.
