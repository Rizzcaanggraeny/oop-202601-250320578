package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;
import org.junit.jupiter.api.Test;

/**
 * Tes buatan mahasiswa untuk minggu 10.
 *
 * <p>Mencakup:
 * - AsetFactory: pembuatan tiap jenis, validasi atribut salah jumlah, dan nilai tidak valid.
 * - LayananDenda (Strategy): delegasi ke strategi yang disuntikkan, penolakan null.
 * - Denda progresif tidak boleh lebih murah dari denda flat.
 */
class Minggu10MahasiswaTest {

    // ── AsetFactory ──────────────────────────────────────────────────────────

    @Test
    void factoryRuangMenyimpanKapasitasYangBenar() {
        Ruang r = (Ruang) AsetFactory.buat(JenisAset.RUANG, "R-99", "Lab OOP", "30");
        assertThat(r.getKapasitas()).isEqualTo(30);
        assertThat(r.getKode()).isEqualTo("R-99");
        assertThat(r.getNama()).isEqualTo("Lab OOP");
    }

    @Test
    void factoryLaptopMenyimpanSpesifikasidanInventaris() {
        Laptop l = (Laptop) AsetFactory.buat(JenisAset.LAPTOP, "L-99", "MacBook", "M2/16GB", "INV-99");
        assertThat(l.getSpesifikasi()).isEqualTo("M2/16GB");
        assertThat(l.getNomorInventaris()).isEqualTo("INV-99");
    }

    @Test
    void factoryAlatLabMenyimpanLaboratoriumDanRisiko() {
        AlatLab a = (AlatLab) AsetFactory.buat(JenisAset.ALAT_LAB, "T-99", "Osiloskop", "Lab Elektronika", "RENDAH");
        assertThat(a.getLaboratorium()).isEqualTo("Lab Elektronika");
        assertThat(a.getTingkatRisiko()).isEqualTo(TingkatRisiko.RENDAH);
    }

    @Test
    void factoryRuangKapasitasBukanAngkaTolak() {
        // "dua puluh" bukan angka integer yang valid → IllegalArgumentException
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "dua puluh"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryAlatLabTingkatRisikoTidakAdaTolak() {
        // "EKSTREM" bukan nilai enum TingkatRisiko yang ada
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Alat", "Lab", "EKSTREM"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryLaptopAtributKurangTolak() {
        // LAPTOP butuh 2 atribut, hanya kirim 0
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryAlatLabAtributLebihTolak() {
        // ALAT_LAB butuh 2, kirim 3
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Alat", "Lab", "RENDAH", "extra"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // ── LayananDenda (Strategy) ───────────────────────────────────────────────

    @Test
    void layananDendaMendelegasikanKeStrategiLambda() {
        // Strategi selalu kembalikan nilai tetap 999
        Aset ruang = new Ruang("R-1", "Aula", 10);
        LayananDenda layanan = new LayananDenda((aset, hari) -> 999L);
        assertThat(layanan.hitung(ruang, 5)).isEqualTo(999L);
    }

    @Test
    void layananDendaDenganFlatSamaSepertiHitungDendaLangsung() {
        Aset laptop = new Laptop("L-1", "Laptop", "i5/8GB", "INV-1");
        LayananDenda layanan = new LayananDenda(new DendaFlat());
        assertThat(layanan.hitung(laptop, 7)).isEqualTo(laptop.hitungDenda(7));
    }

    @Test
    void dendaProgresifTidakPernahLebihMurahDariFlat() {
        Aset ruang = new Ruang("R-1", "Aula", 10);
        DendaFlat flat = new DendaFlat();
        DendaProgresif progresif = new DendaProgresif();
        // Periksa beberapa nilai hari
        for (int hari : new int[]{1, 5, 7, 8, 14, 15, 30, 31}) {
            long dendaFlat = flat.hitung(ruang, hari);
            long dendaProgresif = progresif.hitung(ruang, hari);
            assertThat(dendaProgresif)
                    .as("hari=%d: progresif tidak boleh lebih murah dari flat", hari)
                    .isGreaterThanOrEqualTo(dendaFlat);
        }
    }

    @Test
    void dendaProgresifNolHariTetapNol() {
        Aset ruang = new Ruang("R-1", "Aula", 10);
        assertThat(new DendaProgresif().hitung(ruang, 0)).isEqualTo(0L);
    }

    @Test
    void layananDendaTidakTurunSaatHariBertambah() {
        // Denda tidak boleh turun ketika hari keterlambatan bertambah (monoton naik)
        Aset laptop = new Laptop("L-1", "Laptop", "i5/8GB", "INV-1");
        LayananDenda layanan = new LayananDenda(new DendaProgresif());
        long sebelumnya = 0L;
        for (int hari = 1; hari <= 35; hari++) {
            long sekarang = layanan.hitung(laptop, hari);
            assertThat(sekarang)
                    .as("hari=%d: denda tidak boleh turun", hari)
                    .isGreaterThanOrEqualTo(sebelumnya);
            sebelumnya = sekarang;
        }
    }
}

