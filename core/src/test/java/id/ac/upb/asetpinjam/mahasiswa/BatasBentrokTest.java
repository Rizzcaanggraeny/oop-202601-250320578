package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tes keputusan batas waktu bentrok (minggu 7).
 *
 * Keputusan (A-01 di docs/asumsi.md):
 * selesai == mulai TIDAK dianggap bentrok. Rentang waktu diperlakukan seperti interval setengah
 * terbuka [mulai, selesai), sehingga peminjaman 09:00-11:00 dan 11:00-13:00 bisa berdampingan
 * tanpa menempati waktu yang sama.
 */
class BatasBentrokTest {

    private JadwalPeminjaman jadwal;

    @BeforeEach
    void siapkan() {
        jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
    }

    // ── Tes 1: batas persis tidak bentrok ──

    @Test
    void selesaiSamaDenganMulaiTidakBentrok() {
        // Peminjaman pertama 09:00-11:00, yang baru 11:00-13:00 pada aset yang sama
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R-1"), 11, 13);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    @Test
    void mulaiSamaDenganSelesaiTidakBentrok() {
        // Urutan terbalik: yang baru 07:00-09:00, yang sudah ada 09:00-11:00
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R-1"), 7, 9);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    // ── Tes 2: satu menit sebelum batas → masih bentrok ──

    @Test
    void satueDetikSebelumBatasMasihBentrok() {
        // Peminjaman ada 09:00-11:00; yang baru mulai 10:59 → masih tumpang tindih
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        Peminjaman baru = new Peminjaman("2", peminjam("P2"), ruang("R-1"),
                java.time.LocalDateTime.of(2026, 3, 2, 10, 59),
                java.time.LocalDateTime.of(2026, 3, 2, 12, 0));
        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    // ── Tes 3: peminjam yang sama pun bisa bentrok ──

    @Test
    void peminjamSamaBisaBentrok() {
        var p = peminjam("P1");
        jadwal.tambah(pinjam("1", p, ruang("R-1"), 9, 12));
        Peminjaman baru = pinjam("2", p, ruang("R-1"), 11, 14);
        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    // ── Tes 4: aset berbeda tidak pernah bentrok meski persis sama waktunya ──

    @Test
    void asetBerbedaBatasSamaTidakBentrok() {
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R-2"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    // ── Tes 5: jadwal kosong selalu tidak bentrok ──

    @Test
    void jadwalKosongSelaluTidakBentrok() {
        Peminjaman baru = pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    // ── Tes 6: rentang tepat bersebelahan di kiri dan kanan tidak bentrok ──

    @Test
    void tigaRentangBersebelahanTidakSalingBentrok() {
        var p = peminjam("P1");
        jadwal.tambah(pinjam("1", p, ruang("R-1"), 8, 10));
        jadwal.tambah(pinjam("2", p, ruang("R-1"), 10, 12));
        // yang ketiga 12:00-14:00 tidak boleh bentrok dengan keduanya
        Peminjaman baru = pinjam("3", p, ruang("R-1"), 12, 14);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    // ── Tes 7: rentang yang terkandung sepenuhnya tetap bentrok ──

    @Test
    void terkandungSepenuhnyaTetapBentrok() {
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 8, 18));
        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R-1"), 10, 12);
        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    // ── Tes 8: setelah hapus, rentang yang sama tidak lagi bentrok ──

    @Test
    void setelahHapusTidakBentrokLagi() {
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        jadwal.hapus("1");
        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }
}
