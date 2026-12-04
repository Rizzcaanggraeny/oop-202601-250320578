# Catatan Minggu 07: Koleksi dan Jadwal Peminjaman

## Yang saya kerjakan

Pada minggu 7 ini, saya mengerjakan empat method pada class `JadwalPeminjaman`, yaitu `bentrok`, `semuaUrutMulai`, `perAset`, dan `hapus`. Bagian yang cukup sulit bagi saya adalah menentukan kondisi bentrok pada jadwal peminjaman, terutama jika waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya. Saya juga membuat delapan pengujian pada `BatasBentrokTest` untuk memastikan method yang dibuat berjalan sesuai aturan.

## Keputusan desain

Saya memutuskan bahwa dua peminjaman yang waktunya berurutan tidak dianggap bentrok. Misalnya, peminjaman pukul 09.00–11.00 dan 11.00–13.00 pada aset yang sama tetap diperbolehkan. Untuk penyimpanan data, saya menggunakan `List<Peminjaman>` dan memanfaatkan Streams Java untuk mengelompokkan data berdasarkan aset melalui `Collectors.groupingBy`.

## Kendala

Kendala yang saya alami adalah memahami cara menentukan jadwal yang benar-benar bentrok dan membedakan peminjaman pada aset yang berbeda. Saya mengatasinya dengan memeriksa kode aset terlebih dahulu sebelum membandingkan waktunya.

## Penggunaan AI

- **Alat yang dipakai:** Kiro AI.
- **Bagian yang dibantu AI:** Pengerjaan empat method pada `JadwalPeminjaman`, pembuatan tes `BatasBentrokTest`, dan pengisian.
- **Prompt utama:**
  1. "Bagaimana cara menentukan dua jadwal peminjaman saling bentrok atau tidak berdasarkan waktu mulai dan waktu selesai?"
  2. "Bantu saya memahami penggunaan Streams Java untuk mengurutkan dan mengelompokkan data peminjaman."
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya memeriksa kembali logika pengecekan bentrok dan memastikan bahwa jadwal yang waktunya berurutan tidak dianggap bentrok sesuai keputusan yang saya buat.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya lebih memahami cara membandingkan waktu peminjaman dan menggunakan Streams Java untuk mengelompokkan data.