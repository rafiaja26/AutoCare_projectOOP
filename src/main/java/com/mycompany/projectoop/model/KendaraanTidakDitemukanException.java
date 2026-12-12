package com.mycompany.projectoop.model;

/**
 * [Pertemuan 9: Exception handling — Custom Checked Exception]
 * [Pertemuan 15: Separation of Concerns, MVC — Lapisan Model, Dokumentasi Javadoc]
 * Exception yang dilempar ketika pencarian kendaraan berdasarkan plat nomor tidak ditemukan.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class KendaraanTidakDitemukanException extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * [Pertemuan 3: Constructor]
     * [Pertemuan 5: Inheritance — keyword super]
     * Membuat instance exception dengan pesan kesalahan spesifik.
     *
     * @param message pesan penjelasan mengapa kendaraan tidak ditemukan
     */
    public KendaraanTidakDitemukanException(String message) {
        super(message);
    }
}
