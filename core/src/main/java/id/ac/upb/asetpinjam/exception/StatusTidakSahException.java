package id.ac.upb.asetpinjam.exception;

import id.ac.upb.asetpinjam.model.StatusPeminjaman;

/** Perpindahan status peminjaman tidak sah menurut aturan bisnis. */
public class StatusTidakSahException extends AsetPinjamException {

    public StatusTidakSahException(StatusPeminjaman asal, StatusPeminjaman tujuan) {
        super("Perpindahan status dari " + asal + " ke " + tujuan + " tidak diizinkan.");
    }
}

