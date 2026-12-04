# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama — bentrok atau tidak?
- Keputusan: Tidak bentrok. Rentang waktu diperlakukan seperti interval setengah terbuka [mulai, selesai). Dua rentang bentrok hanya jika mulaiA < selesaiB **dan** mulaiB < selesaiA. Ketika selesaiA == mulaiB kondisi pertama gagal, jadi tidak bentrok.
- Alasan: Dalam sistem peminjaman nyata, seseorang yang mengembalikan aset pukul 11:00 dan orang lain yang mengambilnya pukul 11:00 tidak menempati waktu yang sama secara bersamaan. Memperlakukan batas sebagai bentrok justru mempersulit penjadwalan back-to-back yang sangat umum untuk ruang kelas atau laptop.
- Dampak ke kode: `JadwalPeminjaman.bentrok` — kondisi tumpang tindih ditulis `mulaiA.isBefore(selesaiB) && mulaiB.isBefore(selesaiA)` (strict less-than, bukan kurang-dari-atau-sama-dengan).
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulaiTidakBentrok`, `BatasBentrokTest.mulaiSamaDenganSelesaiTidakBentrok`

## A-02: pembulatan hari denda
- Pertanyaan: Bagaimana denda dihitung bila terlambat 1 menit atau 25 jam?
- Keputusan: Sistem `hitungDenda` hanya menerima parameter `int hariTerlambat`. Pembulatan (ceil atau floor) diserahkan ke lapisan yang memanggil metode ini. Keterlambatan 1 menit = 1 hari (dibulatkan ke atas). Keterlambatan 25 jam = 2 hari (dibulatkan ke atas).
- Alasan: Kebijakan pembulatan ini lebih melindungi aset dan konsisten dengan praktik denda harian pada umumnya. `hitungDenda` sendiri tidak tahu satuan waktu asli, sehingga domain ini tetap bersih.
- Dampak ke kode: `Aset.hitungDenda` dan subclass-nya (Ruang, Laptop, AlatLab). Konversi durasi ke hari ada di lapisan pemanggil, bukan di dalam `hitungDenda`.
- Tes yang membuktikan: (akan ditambahkan minggu 8)

## A-03: satu peminjam, aset sama, hari yang sama
- Pertanyaan: Bolehkah satu peminjam meminjam aset yang sama dua kali pada hari yang sama?
- Keputusan: Boleh, asalkan rentang waktunya tidak tumpang tindih. Sistem hanya melarang bentrok waktu, bukan duplikasi per hari.
- Alasan: Ada skenario sah di mana seseorang meminjam ruang pagi (08:00-10:00) lalu meminjam ruang yang sama sore (14:00-16:00). Melarang ini akan mengurangi fleksibilitas tanpa dasar aturan bisnis yang kuat.
- Dampak ke kode: `JadwalPeminjaman.bentrok` — tidak ada pengecekan identitas peminjam, hanya pengecekan kode aset dan interval waktu.
- Tes yang membuktikan: `BatasBentrokTest.peminjamSamaBisaBentrok` (menunjukkan bentrok waktu tetap terdeteksi meski peminjam sama)

## A-04: status DITOLAK/DIBATALKAN dalam jadwal
- Pertanyaan: Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih menempati jadwal? Apakah DIAJUKAN dihitung dalam kuota?
- Keputusan: Peminjaman DITOLAK dan DIBATALKAN tetap ada di List internal `daftar`, tetapi tidak memblokir jadwal karena `bentrok` memeriksa semua entri tanpa filter status. Untuk kuota laptop (minggu 9), hanya status DISETUJUI dan DIPINJAM yang dihitung — ini sudah ditentukan di aturan pasti.
- Alasan: Menyimpan histori semua peminjaman (termasuk yang dibatalkan) berguna untuk laporan dan audit. Filter status bisa ditambahkan nanti pada `bentrok` jika kebutuhan berubah, tapi untuk sekarang konsistensi dengan aturan pasti lebih penting.
- Dampak ke kode: `JadwalPeminjaman.bentrok`, `JadwalPeminjaman.ajukan` (minggu 9).
- Tes yang membuktikan: (akan ditambahkan minggu 9)

## Asumsi lain

## A-05: struktur data internal JadwalPeminjaman
- Pertanyaan: Apakah perlu Map atau Set selain List untuk penyimpanan internal?
- Keputusan: Hanya `List<Peminjaman>` yang dipakai sebagai penyimpanan utama. `perAset()` menghasilkan `Map` on-the-fly dengan Streams, bukan menyimpan Map permanen.
- Alasan: Jumlah peminjaman dalam skenario ujian kecil, sehingga overhead O(n) di `bentrok` dan `perAset` tidak signifikan. Menjaga satu struktur data mengurangi kompleksitas dan risiko inkonsistensi (data ganda antara List dan Map). Kalau ke depan perlu optimasi performa, Map internal bisa ditambahkan tanpa mengubah kontrak publik.
- Dampak ke kode: `JadwalPeminjaman` — field `daftar` bertipe `List<Peminjaman>`.
- Tes yang membuktikan: semua tes di `Minggu07JadwalTest` dan `BatasBentrokTest`.

