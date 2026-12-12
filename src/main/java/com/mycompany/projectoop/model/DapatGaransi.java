package com.mycompany.projectoop.model;

/**
 * [Pertemuan 7: Interface]
 * [Pertemuan 15: Separation of Concerns, MVC — Lapisan Model, Dokumentasi Javadoc]
 * Kontrak layanan garansi servis yang dapat diimplementasikan oleh subclass tertentu.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public interface DapatGaransi {

    /**
     * [Pertemuan 7: Abstract Method pada Interface]
     * Menghasilkan keterangan klaim garansi servis sesuai durasi hari.
     *
     * @param hari lama garansi servis dalam satuan hari
     * @return teks keterangan garansi servis
     */
    String klaimGaransi(int hari);
}
