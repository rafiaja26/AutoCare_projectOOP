package com.mycompany.projectoop.model;

/**
 * [Pertemuan 5: Inheritance — Subclass, extends, super, Method Overriding]
 * [Pertemuan 6: Runtime Polymorphism & Dynamic Binding]
 * [Pertemuan 7: Interface — implements DapatDicuci]
 * [Pertemuan 15: MVC — Lapisan Model, Dokumentasi Javadoc]
 * Subclass kendaraan bertipe Bus.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class Bus extends Kendaraan implements DapatDicuci {
    private static final long serialVersionUID = 1L;

    // [Pertemuan 4: Encapsulation — atribut khusus subclass]
    private int kapasitasPenumpang;

    /**
     * [Pertemuan 3: Constructor] [Pertemuan 5: keyword super]
     * Membuat objek Bus baru.
     *
     * @param platNomor          nomor polisi bus
     * @param pemilik            nama pemilik/PO bus
     * @param tahun              tahun produksi bus (1950–2026)
     * @param kapasitasPenumpang jumlah kursi penumpang (1–100)
     * @throws IllegalArgumentException jika atribut tidak valid
     */
    public Bus(String platNomor, String pemilik, int tahun, int kapasitasPenumpang) {
        super(platNomor, pemilik, tahun);
        setKapasitasPenumpang(kapasitasPenumpang);
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return kapasitas penumpang bus
     */
    public int getKapasitasPenumpang() {
        return this.kapasitasPenumpang;
    }

    /**
     * [Pertemuan 2: control flow if] [Pertemuan 4: setter] [Pertemuan 9: throw]
     *
     * @param kapasitasPenumpang kapasitas penumpang antara 1 hingga 100
     * @throws IllegalArgumentException jika kapasitas di luar rentang 1–100
     */
    public void setKapasitasPenumpang(int kapasitasPenumpang) {
        if (kapasitasPenumpang <= 0 || kapasitasPenumpang > 100) {
            throw new IllegalArgumentException("Kapasitas penumpang bus harus antara 1 hingga 100!");
        }
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    // [Pertemuan 5 & 6: Method Overriding & Runtime Polymorphism]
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

    // [Pertemuan 7: Implementasi Interface DapatDicuci]
    @Override
    public String prosesCuci() {
        return "[Cuci] Bus mendapatkan layanan cuci armada otomatis.";
    }
}
