package com.mycompany.projectoop.model;

/**
 * [Pertemuan 5: Inheritance — Subclass, extends, super, Method Overriding]
 * [Pertemuan 6: Runtime Polymorphism & Dynamic Binding]
 * [Pertemuan 7: Interface — Multiple Implements (DapatDicuci & DapatGaransi)]
 * [Pertemuan 15: MVC — Lapisan Model, Dokumentasi Javadoc]
 * Subclass kendaraan bertipe Mobil.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class Mobil extends Kendaraan implements DapatDicuci, DapatGaransi {
    private static final long serialVersionUID = 1L;

    // [Pertemuan 4: Encapsulation — atribut khusus subclass]
    private int jumlahPintu;

    /**
     * [Pertemuan 3: Constructor] [Pertemuan 5: keyword super]
     * Membuat objek Mobil baru.
     *
     * @param platNomor   nomor polisi mobil
     * @param pemilik     nama pemilik mobil
     * @param tahun       tahun produksi mobil (1950–2026)
     * @param jumlahPintu jumlah pintu mobil (1–8)
     * @throws IllegalArgumentException jika atribut tidak valid
     */
    public Mobil(String platNomor, String pemilik, int tahun, int jumlahPintu) {
        super(platNomor, pemilik, tahun);
        setJumlahPintu(jumlahPintu);
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return jumlah pintu mobil
     */
    public int getJumlahPintu() {
        return this.jumlahPintu;
    }

    /**
     * [Pertemuan 2: control flow if, operator <= dan >]
     * [Pertemuan 4: setter] [Pertemuan 9: throw]
     *
     * @param jumlahPintu jumlah pintu antara 1 hingga 8
     * @throws IllegalArgumentException jika jumlah pintu di luar rentang 1–8
     */
    public void setJumlahPintu(int jumlahPintu) {
        if (jumlahPintu <= 0 || jumlahPintu > 8) {
            throw new IllegalArgumentException("Jumlah pintu mobil harus antara 1 hingga 8!");
        }
        this.jumlahPintu = jumlahPintu;
    }

    // [Pertemuan 5 & 6: Method Overriding & Runtime Polymorphism]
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

    // [Pertemuan 2: operator ternary] [Pertemuan 6: Runtime Polymorphism]
    @Override
    public int hitungEstimasiBiayaServis() {
        return isPrioritasExpress() ? 900_000 : 750_000;
    }

    // [Pertemuan 7: Implementasi Interface DapatDicuci]
    @Override
    public String prosesCuci() {
        return "[Cuci] Mobil mendapatkan layanan cuci salju hidrolik gratis.";
    }

    // [Pertemuan 7: Implementasi Interface DapatGaransi]
    @Override
    public String klaimGaransi(int hari) {
        return "[Garansi] Kategori Mobil mendapatkan garansi servis selama " + hari + " hari.";
    }
}
