# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan

Pada minggu 6, saya membuat class diagram dan sequence diagram dari program Aset-Pinjam yang sudah dikerjakan sebelumnya. Class diagram saya gunakan untuk melihat hubungan antar kelas, sedangkan sequence diagram untuk menggambarkan alur peminjaman, baik yang berhasil maupun yang mengalami bentrok. Saya juga membuat `solid.md` untuk menjelaskan prinsip SRP, OCP, dan DIP berdasarkan kode program. Diagram tersebut saya buat menggunakan PlantUML.

## Keputusan desain

Saya memilih SRP, OCP, dan DIP karena penerapannya dapat dilihat pada kode program. Contoh SRP saya lihat pada class `Peminjaman` yang menyimpan data transaksi dan `JadwalPeminjaman` yang mengatur peminjaman serta validasinya. Untuk OCP dan DIP, saya menggunakan bagian denda karena `LayananDenda` menggunakan interface `AturanDenda`, sehingga tidak bergantung langsung pada jenis aturan denda tertentu.

Pada class diagram, saya juga menggambarkan hubungan inheritance, dependency, composition, dan aggregation sesuai dengan hubungan antar kelas yang ada pada kode.

## Kendala

Saya sempat kesulitan saat membuat sequence diagram untuk alur peminjaman yang mengalami bentrok karena terdapat dua exception, yaitu `PeminjamanBentrokException` dan `KuotaHabisException`. Agar lebih mudah dipahami, saya memisahkan diagram alur berhasil dan alur bentrok.

## Penggunaan AI

- **Alat yang dipakai:** Kiro AI.
- **Bagian yang dibantu AI:** Membantu membuat diagram UML dengan PlantUML dan menjelaskan prinsip SOLID.
- **Prompt utama:**
  1. Apa yang dimaksud dengan prinsip solid, UML dan penggunaanya 
  2. Bagaimana cara membuat diagram PlantUML 
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya mengecek kembali hubungan antar kelas, multiplicity, dan atribut pada diagram agar sesuai dengan kode program. Hubungan yang belum diterapkan pada kode tidak saya masukkan ke diagram.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya mulai memahami perbedaan composition dan aggregation, serta bagaimana diagram UML membantu saya melihat hubungan antar kelas dan alur program.