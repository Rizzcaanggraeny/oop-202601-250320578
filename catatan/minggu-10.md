# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan

Pada minggu ke-10, saya mengerjakan dua design pattern, yaitu Factory dan Strategy. Pada bagian Factory, saya mengimplementasikan `AsetFactory.buat` untuk membuat objek Ruang, Laptop, dan AlatLab sesuai jenis aset yang dipilih. Saya juga menambahkan validasi jumlah atribut dan nilai input agar tidak terjadi kesalahan saat pembuatan objek.

Pada bagian Strategy, saya mengimplementasikan `LayananDenda` agar dapat menerima aturan denda melalui konstruktor. Perhitungan denda kemudian diserahkan kepada strategi yang digunakan. Selain itu, saya membuat 12 unit test untuk menguji pembuatan aset, validasi input, dan perhitungan denda menggunakan strategi flat maupun progresif.

## Keputusan desain

Pada `AsetFactory`, saya menggunakan `switch` biasa karena lebih mudah dipahami dan sesuai dengan target Java 11 yang digunakan proyek. Saya juga menambahkan validasi untuk kapasitas dan tingkat risiko agar input yang tidak sesuai dapat ditolak dengan pesan kesalahan.

Untuk `LayananDenda`, saya menggunakan atribut `final` bertipe `AturanDenda` yang diberikan melalui konstruktor. Dengan begitu, aturan perhitungan denda dapat diganti tanpa perlu mengubah isi kelas `LayananDenda`.

Saya juga memperhatikan keputusan A-02 pada `docs/asumsi.md` yang berkaitan dengan pembulatan hari denda.

## Kendala

Saya sempat bingung dengan pengujian `minimalDelapanTesBuatanSendiri` karena mengira harus membuat lebih dari delapan tes. Setelah membaca kembali pengujiannya, ternyata syaratnya minimal 9 anotasi `@Test`, termasuk tes yang sudah tersedia.

Saya juga sempat ingin menggunakan switch expression, tetapi karena proyek menggunakan Java 11, saya memilih switch biasa agar sesuai dengan konfigurasi proyek.

## Penggunaan AI

- **Alat yang digunakan:** Kiro
- **Bagian yang dibantu AI:** Implementasi langkah pengerjaan minggu-10
- **Prompt utama:** Bagaimana langkah mengerjakan minggu-10
**Bagian yang saya pertahankan atau ubah dari saran AI:**

Saya mempertahankan penggunaan nama kelas lengkap seperti `id.ac.upb.asetpinjam.model.Ruang` karena penulisan tersebut tetap benar dalam Java dan tidak memerlukan import tambahan.

**Hal yang saya pahami:**
Dari praktikum ini, saya mulai memahami bahwa Factory mempermudah pembuatan objek berdasarkan jenisnya, sedangkan Strategy memungkinkan penggunaan aturan perhitungan yang berbeda tanpa harus mengubah kelas utama. Saya juga memahami bahwa unit test membantu memeriksa apakah program berjalan sesuai harapan, termasuk ketika menerima input yang salah.