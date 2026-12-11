package com.mycompany.projectoop;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * [Pertemuan 4, 5, 7, 11, 14] Abstract Superclass untuk seluruh jenis kendaraan di AutoCare.
 * Menerapkan Encapsulation (private + getter/setter tervalidasi), static counter,
 * abstract method, serta Serializable untuk penyimpanan objek ke file biner.
 */
public abstract class Kendaraan implements Serializable {
    private static final long serialVersionUID = 1L;

    // [Pertemuan 4] Atribut private (Encapsulation)
    private String platNomor;
    private String pemilik;
    private int tahun;

    // [Pertemuan 14] Metadata tambahan untuk Form Input FXML (ComboBox, DatePicker, TextArea, CheckBox)
    private String kategoriServis;
    private LocalDate tanggalMasuk;
    private String catatanKeluhan;
    private boolean prioritasExpress;
    private String statusServis;

    // [Pertemuan 4] Static counter (private + getter/setter) untuk menghitung total objek kendaraan
    private static int totalKendaraanDibuat = 0;

    public Kendaraan(String platNomor, String pemilik, int tahun) {
        setPlatNomor(platNomor);
        setPemilik(pemilik);
        setTahun(tahun);
        this.kategoriServis = "Servis Berkala";
        this.tanggalMasuk = LocalDate.now();
        this.catatanKeluhan = "-";
        this.prioritasExpress = false;
        this.statusServis = "Menunggu";
        totalKendaraanDibuat++;
    }

    public static int getTotalKendaraanDibuat() {
        return totalKendaraanDibuat;
    }

    public static void setTotalKendaraanDibuat(int total) {
        if (total >= 0) {
            totalKendaraanDibuat = total;
        }
    }

    public String getPlatNomor() {
        return this.platNomor;
    }

    public void setPlatNomor(String platNomor) {
        if (platNomor == null || platNomor.trim().isEmpty()) {
            throw new IllegalArgumentException("Plat nomor tidak boleh kosong!");
        }
        this.platNomor = platNomor.trim().toUpperCase();
    }

    public String getPemilik() {
        return this.pemilik;
    }

    public void setPemilik(String pemilik) {
        if (pemilik == null || pemilik.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pemilik tidak boleh kosong!");
        }
        this.pemilik = pemilik.trim();
    }

    public int getTahun() {
        return this.tahun;
    }

    public void setTahun(int tahun) {
        if (tahun < 1950 || tahun > 2026) {
            throw new IllegalArgumentException("Tahun produksi harus antara 1950 hingga 2026!");
        }
        this.tahun = tahun;
    }

    public String getKategoriServis() {
        return this.kategoriServis;
    }

    public void setKategoriServis(String kategoriServis) {
        if (kategoriServis != null && !kategoriServis.trim().isEmpty()) {
            this.kategoriServis = kategoriServis.trim();
        }
    }

    public LocalDate getTanggalMasuk() {
        return this.tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = (tanggalMasuk != null) ? tanggalMasuk : LocalDate.now();
    }

    public String getCatatanKeluhan() {
        return this.catatanKeluhan;
    }

    public void setCatatanKeluhan(String catatanKeluhan) {
        this.catatanKeluhan = (catatanKeluhan == null || catatanKeluhan.trim().isEmpty())
                ? "-"
                : catatanKeluhan.trim();
    }

    public boolean isPrioritasExpress() {
        return this.prioritasExpress;
    }

    public void setPrioritasExpress(boolean prioritasExpress) {
        this.prioritasExpress = prioritasExpress;
    }

    public String getStatusServis() {
        return this.statusServis;
    }

    public void setStatusServis(String statusServis) {
        if (statusServis != null && !statusServis.trim().isEmpty()) {
            this.statusServis = statusServis.trim();
        }
    }

    // [Pertemuan 13] Method pengembali String agar data mudah ditampilkan pada komponen GUI (ListView/TextArea)
    public String getInfoTeks() {
        String tagExpress = this.prioritasExpress ? " [EXPRESS]" : "";
        return String.format("[%s] Plat: %s | Pemilik: %s | Tahun: %d | %s | Status: %s%s",
                getJenisKendaraan(), this.platNomor, this.pemilik, this.tahun,
                getDetailKhusus(), this.statusServis, tagExpress);
    }

    public String getDetailLengkap() {
        return "Jenis Kendaraan : " + getJenisKendaraan() + "\n"
                + "Plat Nomor      : " + this.platNomor + "\n"
                + "Nama Pemilik    : " + this.pemilik + "\n"
                + "Tahun Produksi  : " + this.tahun + "\n"
                + "Spesifikasi     : " + getDetailKhusus() + "\n"
                + "Kategori Servis : " + this.kategoriServis + "\n"
                + "Tanggal Masuk   : " + this.tanggalMasuk + "\n"
                + "Prioritas       : " + (this.prioritasExpress ? "Express" : "Reguler") + "\n"
                + "Status Servis   : " + this.statusServis + "\n"
                + "Catatan Keluhan : " + this.catatanKeluhan + "\n"
                + "Layanan         : " + getDeskripsiLayanan() + "\n"
                + "Estimasi Biaya  : Rp " + String.format("%,d", hitungEstimasiBiayaServis());
    }

    // [Pertemuan 5 & 6] Method untuk output CLI yang memanfaatkan polimorfisme
    public void tampilkanInfo() {
        System.out.println(getInfoTeks());
    }

    // [Pertemuan 7] Abstract method yang wajib di-override oleh setiap subclass
    public abstract String getJenisKendaraan();

    public abstract String getDetailKhusus();

    public abstract String getDeskripsiLayanan();

    public abstract int hitungEstimasiBiayaServis();
}
