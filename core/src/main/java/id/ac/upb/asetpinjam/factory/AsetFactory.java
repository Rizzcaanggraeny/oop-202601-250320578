package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * TODO minggu 10: buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("jenis aset tidak boleh null");
        }
        switch (jenis) {
            case RUANG: {
                if (atribut.length != 1) {
                    throw new IllegalArgumentException("RUANG membutuhkan tepat 1 atribut: kapasitas");
                }
                int kapasitas;
                try {
                    kapasitas = Integer.parseInt(atribut[0]);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("kapasitas harus berupa angka valid: " + atribut[0]);
                }
                return new id.ac.upb.asetpinjam.model.Ruang(kode, nama, kapasitas);
            }
            case LAPTOP: {
                if (atribut.length != 2) {
                    throw new IllegalArgumentException("LAPTOP membutuhkan tepat 2 atribut: spesifikasi, nomorInventaris");
                }
                return new id.ac.upb.asetpinjam.model.Laptop(kode, nama, atribut[0], atribut[1]);
            }
            case ALAT_LAB: {
                if (atribut.length != 2) {
                    throw new IllegalArgumentException("ALAT_LAB membutuhkan tepat 2 atribut: laboratorium, tingkatRisiko");
                }
                id.ac.upb.asetpinjam.model.TingkatRisiko risiko;
                try {
                    risiko = id.ac.upb.asetpinjam.model.TingkatRisiko.valueOf(atribut[1]);
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("tingkat risiko tidak valid: " + atribut[1]);
                }
                return new id.ac.upb.asetpinjam.model.AlatLab(kode, nama, atribut[0], risiko);
            }
            default:
                throw new IllegalArgumentException("jenis aset tidak dikenali: " + jenis);
        }
    }
}

