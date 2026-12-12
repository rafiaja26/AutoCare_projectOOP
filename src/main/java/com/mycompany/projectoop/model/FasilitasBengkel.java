package com.mycompany.projectoop.model;

import java.io.Serializable;

/**
 * [Pertemuan 3: Class, Field, Method, Constructor]
 * [Pertemuan 10: Composition — komponen internal yang dimiliki penuh oleh Bengkel]
 * [Pertemuan 11: Object Serialization — implements Serializable]
 * [Pertemuan 15: MVC — Lapisan Model, Dokumentasi Javadoc]
 * Merepresentasikan fasilitas utama bengkel (nama fasilitas dan kapasitas bay servis).
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class FasilitasBengkel implements Serializable {
    private static final long serialVersionUID = 1L;

    // [Pertemuan 2: tipe data & variabel] [Pertemuan 4: Encapsulation — access modifier private]
    private String namaFasilitas;
    private int kapasitasBay;

    /**
     * [Pertemuan 3: Constructor]
     * Membuat objek fasilitas bengkel dengan validasi nama dan kapasitas bay.
     *
     * @param namaFasilitas nama area/fasilitas bengkel
     * @param kapasitasBay  jumlah bay servis yang tersedia (harus lebih dari 0)
     * @throws IllegalArgumentException jika nama kosong atau kapasitas bay {@code <= 0}
     */
    public FasilitasBengkel(String namaFasilitas, int kapasitasBay) {
        setNamaFasilitas(namaFasilitas);
        setKapasitasBay(kapasitasBay);
    }

    /**
     * [Pertemuan 4: getter & keyword this]
     * Mengembalikan nama fasilitas bengkel.
     *
     * @return nama fasilitas bengkel
     */
    public String getNamaFasilitas() {
        return this.namaFasilitas;
    }

    /**
     * [Pertemuan 2: control flow if, operator ||]
     * [Pertemuan 4: setter & validasi Encapsulation]
     * [Pertemuan 9: Exception handling — throw]
     * Mengatur nama fasilitas bengkel.
     *
     * @param namaFasilitas nama fasilitas yang tidak boleh kosong
     * @throws IllegalArgumentException jika nama fasilitas null atau kosong
     */
    public void setNamaFasilitas(String namaFasilitas) {
        if (namaFasilitas == null || namaFasilitas.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama fasilitas tidak boleh kosong!");
        }
        this.namaFasilitas = namaFasilitas.trim();
    }

    /**
     * [Pertemuan 4: getter]
     * Mengembalikan jumlah kapasitas bay servis.
     *
     * @return kapasitas bay servis
     */
    public int getKapasitasBay() {
        return this.kapasitasBay;
    }

    /**
     * [Pertemuan 2: control flow if, operator <=]
     * [Pertemuan 4: setter] [Pertemuan 9: throw]
     * Mengatur kapasitas bay servis.
     *
     * @param kapasitasBay jumlah bay servis (harus lebih dari 0)
     * @throws IllegalArgumentException jika kapasitas bay {@code <= 0}
     */
    public void setKapasitasBay(int kapasitasBay) {
        if (kapasitasBay <= 0) {
            throw new IllegalArgumentException("Kapasitas bay harus lebih dari 0!");
        }
        this.kapasitasBay = kapasitasBay;
    }

    /**
     * [Pertemuan 3: Method]
     * Mengembalikan ringkasan teks informasi fasilitas bengkel.
     *
     * @return teks ringkasan fasilitas dan kapasitas bay
     */
    public String getInfoFasilitas() {
        return "[" + this.namaFasilitas + "] Kapasitas " + this.kapasitasBay + " bay servis";
    }
}
