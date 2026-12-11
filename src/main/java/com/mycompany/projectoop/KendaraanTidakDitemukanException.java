package com.mycompany.projectoop;

/**
 * [Pertemuan 9] Custom Checked Exception saat kendaraan tidak ditemukan di Bengkel.
 */
public class KendaraanTidakDitemukanException extends Exception {
    private static final long serialVersionUID = 1L;

    public KendaraanTidakDitemukanException(String message) {
        super(message);
    }
}
