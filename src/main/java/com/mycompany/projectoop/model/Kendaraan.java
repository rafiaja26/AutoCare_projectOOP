package com.mycompany.projectoop.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * [Pertemuan 4: Encapsulation, access modifier, getter/setter, static, this]
 * [Pertemuan 5: Inheritance — Superclass]
 * [Pertemuan 7: Abstract Class & Abstract Method]
 * [Pertemuan 11: Object Serialization — implements Serializable]
 * [Pertemuan 15: Separation of Concerns, MVC — Lapisan Model, Dokumentasi Javadoc]
 * Kelas induk abstrak untuk seluruh entitas kendaraan pada sistem AutoCare.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public abstract class Kendaraan implements Serializable {
    private static final long serialVersionUID = 1L;

    // [Pertemuan 15: Refactoring — Introduce Constant untuk menghindari Magic Numbers]
    public static final int TAHUN_MINIMAL = 1950;
    public static final int TAHUN_MAKSIMAL = 2026;

    // [Pertemuan 2: tipe data & variabel] [Pertemuan 4: Encapsulation — access modifier private]
    private String platNomor;
    private String pemilik;
    private int tahun;

    // [Pertemuan 14: Data untuk Form Input FXML — ComboBox, DatePicker, TextArea, CheckBox]
    private String kategoriServis;
    private LocalDate tanggalMasuk;
    private String catatanKeluhan;
    private boolean prioritasExpress;
    private String statusServis;

    // [Pertemuan 4: static — penghitung total objek kendaraan yang pernah dibuat]
    private static int totalKendaraanDibuat = 0;

    /**
     * [Pertemuan 3: Constructor]
     * Menginisialisasi atribut dasar kendaraan dengan validasi melalui setter.
     *
     * @param platNomor nomor polisi kendaraan
     * @param pemilik   nama pemilik kendaraan
     * @param tahun     tahun produksi kendaraan (1950–2026)
     * @throws IllegalArgumentException jika plat/pemilik kosong atau tahun di luar rentang
     */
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

    /**
     * [Pertemuan 4: static method]
     * Mengembalikan total objek kendaraan yang pernah diinstansiasi.
     *
     * @return jumlah total kendaraan yang dibuat
     */
    public static int getTotalKendaraanDibuat() {
        return totalKendaraanDibuat;
    }

    /**
     * [Pertemuan 4: static method] [Pertemuan 2: control flow if]
     * Menyelaraskan nilai counter statis (misalnya setelah deserialisasi file).
     *
     * @param total jumlah kendaraan non-negatif
     */
    public static void setTotalKendaraanDibuat(int total) {
        if (total >= 0) {
            totalKendaraanDibuat = total;
        }
    }

    /**
     * [Pertemuan 4: getter & this]
     *
     * @return plat nomor kendaraan (huruf kapital)
     */
    public String getPlatNomor() {
        return this.platNomor;
    }

    /**
     * [Pertemuan 4: setter] [Pertemuan 9: Exception handling — throw]
     *
     * @param platNomor plat nomor kendaraan yang tidak boleh kosong
     * @throws IllegalArgumentException jika {@code platNomor} null atau kosong
     */
    public void setPlatNomor(String platNomor) {
        if (platNomor == null || platNomor.trim().isEmpty()) {
            throw new IllegalArgumentException("Plat nomor tidak boleh kosong!");
        }
        this.platNomor = platNomor.trim().toUpperCase();
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return nama pemilik kendaraan
     */
    public String getPemilik() {
        return this.pemilik;
    }

    /**
     * [Pertemuan 4: setter] [Pertemuan 9: throw]
     *
     * @param pemilik nama pemilik yang tidak boleh kosong
     * @throws IllegalArgumentException jika {@code pemilik} null atau kosong
     */
    public void setPemilik(String pemilik) {
        if (pemilik == null || pemilik.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pemilik tidak boleh kosong!");
        }
        this.pemilik = pemilik.trim();
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return tahun produksi kendaraan
     */
    public int getTahun() {
        return this.tahun;
    }

    /**
     * [Pertemuan 2: operator perbandingan & logika ||]
     * [Pertemuan 4: setter] [Pertemuan 9: throw]
     *
     * @param tahun tahun produksi antara {@value #TAHUN_MINIMAL} hingga {@value #TAHUN_MAKSIMAL}
     * @throws IllegalArgumentException jika tahun di luar rentang yang diizinkan
     */
    public void setTahun(int tahun) {
        if (tahun < TAHUN_MINIMAL || tahun > TAHUN_MAKSIMAL) {
            throw new IllegalArgumentException(
                    "Tahun produksi harus antara " + TAHUN_MINIMAL + " hingga " + TAHUN_MAKSIMAL + "!");
        }
        this.tahun = tahun;
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return kategori servis kendaraan
     */
    public String getKategoriServis() {
        return this.kategoriServis;
    }

    /**
     * [Pertemuan 4: setter]
     *
     * @param kategoriServis nama kategori servis
     */
    public void setKategoriServis(String kategoriServis) {
        if (kategoriServis != null && !kategoriServis.trim().isEmpty()) {
            this.kategoriServis = kategoriServis.trim();
        }
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return tanggal kendaraan masuk bengkel
     */
    public LocalDate getTanggalMasuk() {
        return this.tanggalMasuk;
    }

    /**
     * [Pertemuan 2: operator ternary] [Pertemuan 4: setter]
     *
     * @param tanggalMasuk tanggal masuk (default hari ini jika null)
     */
    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = (tanggalMasuk != null) ? tanggalMasuk : LocalDate.now();
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return catatan keluhan kendaraan
     */
    public String getCatatanKeluhan() {
        return this.catatanKeluhan;
    }

    /**
     * [Pertemuan 2: operator ternary] [Pertemuan 4: setter]
     *
     * @param catatanKeluhan keluhan pelanggan (otomatis "-" jika kosong)
     */
    public void setCatatanKeluhan(String catatanKeluhan) {
        this.catatanKeluhan = (catatanKeluhan == null || catatanKeluhan.trim().isEmpty())
                ? "-"
                : catatanKeluhan.trim();
    }

    /**
     * [Pertemuan 4: getter tipe boolean]
     *
     * @return {@code true} jika kendaraan memilih layanan prioritas express
     */
    public boolean isPrioritasExpress() {
        return this.prioritasExpress;
    }

    /**
     * [Pertemuan 4: setter]
     *
     * @param prioritasExpress status prioritas express
     */
    public void setPrioritasExpress(boolean prioritasExpress) {
        this.prioritasExpress = prioritasExpress;
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return status pengerjaan servis saat ini
     */
    public String getStatusServis() {
        return this.statusServis;
    }

    /**
     * [Pertemuan 4: setter]
     *
     * @param statusServis status servis baru (Menunggu / Dikerjakan / Selesai)
     */
    public void setStatusServis(String statusServis) {
        if (statusServis != null && !statusServis.trim().isEmpty()) {
            this.statusServis = statusServis.trim();
        }
    }

    /**
     * [Pertemuan 6: Runtime Polymorphism & Dynamic Binding — memanggil method abstrak subclass]
     * [Pertemuan 13: Method pengembali String untuk komponen GUI ListView/ComboBox]
     *
     * @return ringkasan singkat kendaraan dalam satu baris
     */
    public String getInfoTeks() {
        String tagExpress = this.prioritasExpress ? " [EXPRESS]" : "";
        return String.format("[%s] Plat: %s | Pemilik: %s | Tahun: %d | %s | Status: %s%s",
                getJenisKendaraan(), this.platNomor, this.pemilik, this.tahun,
                getDetailKhusus(), this.statusServis, tagExpress);
    }

    /**
     * [Pertemuan 6: Runtime Polymorphism — memanggil getDeskripsiLayanan & hitungEstimasiBiayaServis]
     * Mengembalikan detail lengkap kendaraan untuk dialog informasi GUI.
     *
     * @return teks multi-baris berisi seluruh informasi kendaraan dan estimasi biaya
     */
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

    /**
     * [Pertemuan 5: Method Overriding — toString()]
     * [Pertemuan 15: Refactoring — mendukung ListView&lt;Kendaraan&gt; dan ComboBox&lt;Kendaraan&gt; langsung]
     *
     * @return representasi teks kendaraan
     */
    @Override
    public String toString() {
        return getInfoTeks();
    }

    // [Pertemuan 7: Abstract Method — wajib diimplementasikan oleh setiap subclass]

    /**
     * @return label jenis kendaraan (MOBIL / MOTOR / BUS)
     */
    public abstract String getJenisKendaraan();

    /**
     * @return detail spesifikasi unik tiap jenis kendaraan
     */
    public abstract String getDetailKhusus();

    /**
     * @return deskripsi paket layanan servis standar kendaraan
     */
    public abstract String getDeskripsiLayanan();

    /**
     * @return estimasi biaya servis dalam Rupiah
     */
    public abstract int hitungEstimasiBiayaServis();
}
