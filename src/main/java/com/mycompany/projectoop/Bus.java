package com.mycompany.projectoop;

/**
 * [Pertemuan 5, 6, 7] Subclass Bus yang mewarisi Kendaraan
 * dan mengimplementasikan interface DapatDicuci.
 */
public class Bus extends Kendaraan implements DapatDicuci {
    private static final long serialVersionUID = 1L;
    private int kapasitasPenumpang;

    public Bus(String platNomor, String pemilik, int tahun, int kapasitasPenumpang) {
        super(platNomor, pemilik, tahun);
        setKapasitasPenumpang(kapasitasPenumpang);
    }

    public int getKapasitasPenumpang() {
        return this.kapasitasPenumpang;
    }

    public void setKapasitasPenumpang(int kapasitasPenumpang) {
        if (kapasitasPenumpang <= 0 || kapasitasPenumpang > 100) {
            throw new IllegalArgumentException("Kapasitas penumpang bus harus antara 1 hingga 100!");
        }
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    @Override
    public String getJenisKendaraan() {
        return "BUS";
    }

    @Override
    public String getDetailKhusus() {
        return "Kapasitas: " + this.kapasitasPenumpang + " Penumpang";
    }

    @Override
    public String getDeskripsiLayanan() {
        return "Cek rem angin, kuras oli mesin diesel, dan inspeksi kelayakan jalan.";
    }

    @Override
    public int hitungEstimasiBiayaServis() {
        return isPrioritasExpress() ? 2_100_000 : 1_800_000;
    }

    @Override
    public String prosesCuci() {
        return "[Cuci] Bus mendapatkan layanan cuci armada otomatis.";
    }
}
