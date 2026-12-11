package com.mycompany.projectoop;

/**
 * [Pertemuan 5, 6, 7] Subclass Motor yang mewarisi Kendaraan
 * dan mengimplementasikan interface DapatGaransi.
 */
public class Motor extends Kendaraan implements DapatGaransi {
    private static final long serialVersionUID = 1L;
    private String tipeTransmisi;

    public Motor(String platNomor, String pemilik, int tahun, String tipeTransmisi) {
        super(platNomor, pemilik, tahun);
        setTipeTransmisi(tipeTransmisi);
    }

    public String getTipeTransmisi() {
        return this.tipeTransmisi;
    }

    public void setTipeTransmisi(String tipeTransmisi) {
        if (tipeTransmisi == null || tipeTransmisi.trim().isEmpty()) {
            throw new IllegalArgumentException("Tipe transmisi motor tidak boleh kosong!");
        }
        this.tipeTransmisi = tipeTransmisi.trim();
    }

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

    @Override
    public String klaimGaransi(int hari) {
        return "[Garansi] Kategori Motor mendapatkan garansi servis selama " + hari + " hari.";
    }
}
