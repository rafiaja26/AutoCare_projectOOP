package com.mycompany.projectoop;

/**
 * [Pertemuan 5, 6, 7] Subclass Mobil yang mewarisi Kendaraan
 * dan menerapkan Multiple Implements (DapatDicuci & DapatGaransi).
 */
public class Mobil extends Kendaraan implements DapatDicuci, DapatGaransi {
    private static final long serialVersionUID = 1L;
    private int jumlahPintu;

    public Mobil(String platNomor, String pemilik, int tahun, int jumlahPintu) {
        super(platNomor, pemilik, tahun);
        setJumlahPintu(jumlahPintu);
    }

    public int getJumlahPintu() {
        return this.jumlahPintu;
    }

    public void setJumlahPintu(int jumlahPintu) {
        if (jumlahPintu <= 0 || jumlahPintu > 8) {
            throw new IllegalArgumentException("Jumlah pintu mobil harus antara 1 hingga 8!");
        }
        this.jumlahPintu = jumlahPintu;
    }

    @Override
    public String getJenisKendaraan() {
        return "MOBIL";
    }

    @Override
    public String getDetailKhusus() {
        return "Pintu: " + this.jumlahPintu;
    }

    @Override
    public String getDeskripsiLayanan() {
        return "Ganti oli mesin, tune-up 4 roda, dan pengecekan sistem AC.";
    }

    @Override
    public int hitungEstimasiBiayaServis() {
        return isPrioritasExpress() ? 900_000 : 750_000;
    }

    @Override
    public String prosesCuci() {
        return "[Cuci] Mobil mendapatkan layanan cuci salju hidrolik gratis.";
    }

    @Override
    public String klaimGaransi(int hari) {
        return "[Garansi] Kategori Mobil mendapatkan garansi servis selama " + hari + " hari.";
    }
}
