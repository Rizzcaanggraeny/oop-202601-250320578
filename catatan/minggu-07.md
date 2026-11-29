# Catatan Minggu 07: Koleksi dan Jadwal Peminjaman

## Yang saya kerjakan

Minggu ini saya mengimplementasikan empat method di `JadwalPeminjaman`: `bentrok`, `semuaUrutMulai`, `perAset`, dan `hapus`. Bagian yang paling butuh pemikiran adalah `bentrok` — saya harus memutuskan sendiri bagaimana menangani kasus batas waktu (selesai satu peminjaman tepat sama dengan mulai peminjaman lain). Setelah logika itu selesai, tiga method lainnya cukup mudah karena bisa memanfaatkan Streams Java. Saya juga menulis delapan tes sendiri di `BatasBentrokTest` untuk membuktikan keputusan batas waktu tersebut, dan mengisi `docs/asumsi.md` dengan penjelasan tiap keputusan desain.

## Keputusan desain

Keputusan terpenting adalah definisi bentrok di batas waktu (A-01 di `docs/asumsi.md`). Saya memutuskan bahwa peminjaman 09:00–11:00 dan 11:00–13:00 pada aset yang sama **tidak bentrok**. Alasannya sederhana: dalam dunia nyata, orang yang mengembalikan ruang pukul 11:00 dan orang yang mengambilnya pukul 11:00 tidak benar-benar berada di sana bersamaan. Kalau batas dianggap bentrok, penjadwalan back-to-back yang sangat umum (ruang kelas sesi pagi langsung dilanjut sesi siang) jadi tidak mungkin. Secara kode, ini diwujudkan dengan kondisi strict `mulaiA.isBefore(selesaiB) && mulaiB.isBefore(selesaiA)` — bukan `<=`.

Untuk struktur data internal (A-05), saya memilih hanya memakai `List<Peminjaman>` dan menghasilkan `Map` di `perAset()` secara on-the-fly pakai Streams. Menyimpan dua struktur sekaligus (List + Map) berisiko inkonsistensi kalau salah satu lupa diupdate, dan untuk skala tes ini performa bukan masalah.

## Kendala

Sempat bingung di kasus `bentrok` untuk aset berbeda — tes dosen sudah ada tapi saya perlu memastikan kondisi `kode aset sama` benar-benar dicek sebelum masuk ke perbandingan interval. Kalau urutannya terbalik (cek interval dulu) ada kemungkinan false positive. Solusinya adalah `continue` di awal loop kalau kode aset berbeda, baru cek tumpang tindih waktu.

Kendala lain adalah memahami kapan harus pakai `Collectors.groupingBy` versus membangun Map manual. Setelah mencoba keduanya, `groupingBy` jauh lebih ringkas dan langsung bisa dibaca maksudnya.

## Penggunaan AI

- Alat yang dipakai: Kiro AI
- Bagian yang dibantu AI: implementasi `JadwalPeminjaman` (keempat method), `BatasBentrokTest` (8 tes), dan pengisian `docs/asumsi.md`
- Prompt utama:
  1. "Kerjakan minggu-07 sesuaikan pengerjaan pada file docs/minggu-07.md"
  2. "untuk jawabannya dihumanize dan kerjakan untuk codenya juga"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya memeriksa logika kondisi bentrok `isBefore` (strict) versus `isBefore || isEqual` dan memastikan sesuai keputusan A-01 yang saya ambil — batas tidak bentrok. AI sudah menghasilkan kondisi yang tepat sesuai keputusan tersebut.
- Satu hal yang saya pahami lebih baik sekarang: Perbedaan antara interval terbuka dan setengah terbuka dalam konteks pengecekan tumpang tindih. Rumus `a < d && c < b` (strict) vs `a <= d && c <= b` menghasilkan perilaku yang sangat berbeda di batas, dan pilihan itu harus didokumentasikan agar tidak menimbulkan kebingungan saat tes tersembunyi dosen dijalankan.
