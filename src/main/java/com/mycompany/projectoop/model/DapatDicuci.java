package com.mycompany.projectoop.model;

/**
 * [Pertemuan 7: Interface]
 * [Pertemuan 15: Separation of Concerns, MVC — Lapisan Model, Dokumentasi Javadoc]
 * Kontrak layanan cuci kendaraan yang dapat diimplementasikan oleh subclass tertentu.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public interface DapatDicuci {

    /**
     * [Pertemuan 7: Abstract Method pada Interface]
     * Menghasilkan keterangan layanan cuci untuk kendaraan terkait.
     *
     * @return teks deskripsi layanan cuci kendaraan
     */
    String prosesCuci();
}
