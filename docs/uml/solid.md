# Prinsip SOLID di Kode Aset-Pinjam

## S — Single Responsibility Principle (SRP)

**Kelas:** `Peminjaman`, `JadwalPeminjaman`

`Peminjaman` hanya menyimpan satu data transaksi (siapa meminjam apa, kapan, dan statusnya). Kelas ini tidak tahu cara memeriksa bentrok atau menghitung denda — itu bukan tanggung jawabnya.

`JadwalPeminjaman` bertanggung jawab **hanya** untuk mengelola kumpulan peminjaman: menambah, menghapus, mendeteksi bentrok, dan mengelompokkan. Kalau aturan bisnis validasi berubah, perubahan terjadi di sini saja tanpa menyentuh model `Peminjaman` atau kelas lain.

Tanpa SRP, satu kelas bisa mengurus data, validasi, dan perhitungan sekaligus — sehingga setiap perubahan kecil berisiko merusak hal lain.

---

## O — Open/Closed Principle (OCP)

**Kelas:** `AturanDenda` (interface), `DendaFlat`, `DendaProgresif`, `LayananDenda`

`LayananDenda` menerima `AturanDenda` lewat konstruktor dan tidak pernah tahu implementasi spesifiknya. Ketika perlu menambah cara hitung baru (misalnya denda hari libur berganda), cukup buat kelas baru yang mengimplementasikan `AturanDenda` — kelas `LayananDenda` tidak perlu disentuh sama sekali.

Ini persis pola Strategy: sistem **terbuka untuk ekstensi** (tambah implementasi baru) tetapi **tertutup untuk modifikasi** (kode lama tidak perlu diubah).

Tanpa OCP, setiap aturan denda baru memaksa kita mengubah `LayananDenda` dengan tambahan `if-else`, yang rawan bug dan sulit diuji.

---

## D — Dependency Inversion Principle (DIP)

**Kelas:** `LayananDenda` bergantung pada `AturanDenda` (abstraksi), bukan pada `DendaFlat` atau `DendaProgresif` (konkret)

`LayananDenda` di konstruktornya menerima tipe `AturanDenda` — sebuah interface — bukan langsung `new DendaFlat()`. Ini membalik arah ketergantungan: modul level tinggi (`LayananDenda`) tidak bergantung pada modul level rendah (`DendaFlat`), keduanya bergantung pada abstraksi (`AturanDenda`).

Dampak nyata: saat menulis unit test, kita bisa menyuntikkan implementasi palsu (mock) `AturanDenda` tanpa perlu logika nyata, sehingga test lebih terisolasi dan cepat.

---

## Prinsip mana yang paling terlihat di kode ini?

OCP dan DIP saling menguatkan di paket `denda`. Keduanya memungkinkan sistem denda diperluas tanpa mengubah kelas yang sudah ada, dan memudahkan pengujian lewat injeksi dependensi.
