package id.ac.upb.asetpinjam.exception;

/** Peminjam sudah mencapai batas kuota laptop yang boleh dipinjam bersamaan. */
public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Peminjam " + idPeminjam + " sudah mencapai kuota maksimum " + kuota + " laptop aktif.");
    }
}

