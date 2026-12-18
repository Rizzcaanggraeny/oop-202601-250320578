package id.ac.upb.asetpinjam.exception;

/** Jadwal peminjaman bentrok dengan peminjaman lain pada aset yang sama. */
public class PeminjamanBentrokException extends AsetPinjamException {

    public PeminjamanBentrokException(String kodeAset) {
        super("Peminjaman bertabrakan dengan jadwal yang sudah ada untuk aset: " + kodeAset);
    }
}

