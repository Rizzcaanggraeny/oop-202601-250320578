package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /**
     * True jika {@code baru} bentrok dengan peminjaman yang sudah ada untuk ASET YANG SAMA.
     *
     * <p>Dua rentang [a, b) dan [c, d) dianggap bentrok jika a < d && c < b (tumpang tindih murni).
     * Kasus batas: selesai == mulai tidak dianggap bentrok karena satu berakhir tepat saat yang
     * lain dimulai — keduanya tidak menempati waktu yang sama secara bersamaan.
     * Lihat docs/asumsi.md A-01.
     */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman ada : daftar) {
            if (!ada.getAset().getKode().equals(baru.getAset().getKode())) {
                continue;
            }
            // tumpang tindih: mulaiA < selesaiB && mulaiB < selesaiA
            boolean tumpang = ada.getMulai().isBefore(baru.getSelesai())
                    && baru.getMulai().isBefore(ada.getSelesai());
            if (tumpang) {
                return true;
            }
        }
        return false;
    }

    /** Semua peminjaman diurutkan menaik menurut waktu mulai. */
    public List<Peminjaman> semuaUrutMulai() {
        return daftar.stream()
                .sorted(Comparator.comparing(Peminjaman::getMulai))
                .collect(Collectors.toList());
    }

    /** Peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        return daftar.stream()
                .collect(Collectors.groupingBy(p -> p.getAset().getKode()));
    }

    /** Hapus peminjaman berdasarkan id. Mengembalikan true jika ada yang terhapus. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * TODO minggu 9: periksa lalu tambahkan.
     * Bentrok: PeminjamanBentrokException. Peminjam sudah memegang {@link #kuotaLaptop()} laptop yang
     * aktif (status DISETUJUI atau DIPINJAM) dan mengajukan laptop lagi: KuotaHabisException.
     */
    public void ajukan(Peminjaman baru) {
        throw new UnsupportedOperationException("TODO minggu 9: ajukan");
    }
}
