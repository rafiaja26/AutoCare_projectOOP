package com.mycompany.projectoop.model;

/**
 * [Pertemuan 5: Inheritance — Subclass, extends, super, Method Overriding]
 * [Pertemuan 6: Runtime Polymorphism & Dynamic Binding]
 * [Pertemuan 7: Interface — implements DapatGaransi]
 * [Pertemuan 15: MVC — Lapisan Model, Dokumentasi Javadoc]
 * Subclass kendaraan bertipe Motor.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class Motor extends Kendaraan implements DapatGaransi {
    private static final long serialVersionUID = 1L;

    // [Pertemuan 4: Encapsulation — atribut khusus subclass]
    private String tipeTransmisi;

    /**
     * [Pertemuan 3: Constructor] [Pertemuan 5: keyword super]
     * Membuat objek Motor baru.
     *
     * @param platNomor     nomor polisi motor
     * @param pemilik       nama pemilik motor
     * @param tahun         tahun produksi motor (1950–2026)
     * @param tipeTransmisi jenis transmisi motor (misal: Automatic CVT / Manual)
     * @throws IllegalArgumentException jika atribut tidak valid
     */
    public Motor(String platNomor, String pemilik, int tahun, String tipeTransmisi) {
        super(platNomor, pemilik, tahun);
        setTipeTransmisi(tipeTransmisi);
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return tipe transmisi motor
     */
    public String getTipeTransmisi() {
        return this.tipeTransmisi;
    }

    /**
     * [Pertemuan 4: setter] [Pertemuan 9: throw]
     *
     * @param tipeTransmisi tipe transmisi motor yang tidak boleh kosong
     * @throws IllegalArgumentException jika {@code tipeTransmisi} null atau kosong
     */
    public void setTipeTransmisi(String tipeTransmisi) {
        if (tipeTransmisi == null || tipeTransmisi.trim().isEmpty()) {
            throw new IllegalArgumentException("Tipe transmisi motor tidak boleh kosong!");
        }
        this.tipeTransmisi = tipeTransmisi.trim();
    }

    // [Pertemuan 5 & 6: Method Overriding & Runtime Polymorphism]
    @Override
    public String getJenisKendaraan() {
        return "MOTOR";
    }

    @Override
    public String getDetailKhusus() {
        return "Transmisi: " + this.tipeTransmisi;
    }

    @Override
    public String getDeskripsiLayanan() {
        return "Servis CVT/Rantai, ganti oli mesin, dan pembersihan injeksi.";
    }

    @Override
    public int hitungEstimasiBiayaServis() {
        return isPrioritasExpress() ? 325_000 : 250_000;
    }

    // [Pertemuan 7: Implementasi Interface DapatGaransi]
    @Override
    public String klaimGaransi(int hari) {
        return "[Garansi] Kategori Motor mendapatkan garansi servis selama " + hari + " hari.";
    }
}
