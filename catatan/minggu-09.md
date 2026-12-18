# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan

Minggu ini saya mengerjakan bagian exception handling untuk sistem peminjaman aset. Ada tiga kelas exception yang perlu diperbaiki konstruktornya supaya pesannya jelas — sebelumnya masih berisi "TODO". Setelah itu saya mengimplementasikan `ubahStatus` di kelas `Peminjaman` yang memvalidasi perpindahan status berdasarkan aturan bisnis, dan terakhir mengimplementasikan metode `ajukan` di `JadwalPeminjaman` yang memeriksa dua kondisi: apakah ada jadwal yang bentrok, dan apakah peminjam sudah mencapai batas kuota laptop.

## Keputusan desain

Untuk validasi transisi status di `Peminjaman`, saya memakai `Map<StatusPeminjaman, Set<StatusPeminjaman>>` yang mendefinisikan semua perpindahan yang diizinkan. Pendekatan ini lebih rapi daripada `switch` atau `if-else` berlapis karena aturannya terlihat langsung dari satu tempat. Kalau aturan bisnis berubah nanti, cukup edit map-nya saja.

Untuk kuota laptop di `ajukan`, saya memutuskan bahwa yang dihitung adalah peminjaman berstatus **DISETUJUI** atau **DIPINJAM** saja — sesuai aturan pasti di `docs/aturan-bisnis.md`. Peminjaman berstatus DIAJUKAN tidak dihitung dalam kuota karena belum tentu disetujui. Peminjaman berstatus DITOLAK atau DIBATALKAN juga tidak menempati slot kuota karena sudah tidak aktif.

Untuk pemeriksaan bentrok di `ajukan`, saya langsung memanfaatkan metode `bentrok()` yang sudah ada dari minggu 7 — tidak perlu menulis ulang logika tumpang tindih waktu.

## Kendala

Sempat bingung apakah `bentrok()` perlu dimodifikasi supaya mengabaikan peminjaman yang sudah DITOLAK atau DIBATALKAN. Setelah saya lihat kembali, ternyata `JadwalPeminjaman` yang dipakai tes hanya menyimpan peminjaman yang sudah disetujui/dipinjam lewat `tambah()`, jadi dalam konteks tes bentrok bukan masalah. Ke depannya ini perlu dicatat sebagai asumsi.

## Penggunaan AI

- Alat yang dipakai: Kiro
- Bagian yang dibantu AI: implementasi `ubahStatus` (struktur `Map` transisi), `ajukan` (urutan pengecekan bentrok lalu kuota), dan ketiga konstruktor exception
- Prompt utama:
  1. "Kerjakan minggu-09 sesuaikan pengerjaan pada file docs/minggu-09.md"
- Yang saya ubah dari saran AI: nama variabel disesuaikan dengan gaya kode yang sudah ada di proyek (Indonesia), tidak memakai nama seperti `allowedTransitions` tapi tetap `TRANSISI_SAH`
- Satu hal yang saya pahami lebih baik sekarang: cara mendesain exception domain yang bersih — daripada melempar `RuntimeException` biasa, membuat hierarki exception sendiri (`AsetPinjamException` sebagai induk) membuat penanganan error di lapisan atas lebih terkontrol dan kode lebih mudah dibaca

