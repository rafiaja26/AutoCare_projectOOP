package com.mycompany.projectoop.model;

import java.io.Serializable;

/**
 * [Pertemuan 3: Class, Object, Field, Method, Constructor]
 * [Pertemuan 4: Encapsulation, access modifier, getter/setter, this]
 * [Pertemuan 10: Aggregation — entitas Pelanggan dikelola oleh Bengkel]
 * [Pertemuan 11: Object Serialization — implements Serializable]
 * [Pertemuan 15: MVC — Lapisan Model, Dokumentasi Javadoc]
 * Merepresentasikan data pelanggan bengkel AutoCare.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    // [Pertemuan 2: tipe data & variabel] [Pertemuan 4: Encapsulation — private field]
    private String idKtp;
    private String nama;
    private String email;

    /**
     * [Pertemuan 3: Constructor]
     * Membuat objek pelanggan baru dengan validasi seluruh atribut wajib.
     *
     * @param idKtp nomor KTP atau ID unik pelanggan (digunakan sebagai key HashMap)
     * @param nama  nama lengkap pelanggan
     * @param email alamat email pelanggan
     * @throws IllegalArgumentException jika salah satu atribut null atau kosong
     */
    public Pelanggan(String idKtp, String nama, String email) {
        setIdKtp(idKtp);
        setNama(nama);
        setEmail(email);
    }

    /**
     * [Pertemuan 4: getter & this]
     *
     * @return ID KTP pelanggan
     */
    public String getIdKtp() {
        return this.idKtp;
    }

    /**
     * [Pertemuan 2: control flow if] [Pertemuan 4: setter] [Pertemuan 9: throw]
     *
     * @param idKtp nomor KTP/ID pelanggan yang tidak boleh kosong
     * @throws IllegalArgumentException jika {@code idKtp} null atau kosong
     */
    public void setIdKtp(String idKtp) {
        if (idKtp == null || idKtp.trim().isEmpty()) {
            throw new IllegalArgumentException("No KTP/ID pelanggan tidak boleh kosong!");
        }
        this.idKtp = idKtp.trim();
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return nama lengkap pelanggan
     */
    public String getNama() {
        return this.nama;
    }

    /**
     * [Pertemuan 4: setter] [Pertemuan 9: throw]
     *
     * @param nama nama lengkap pelanggan
     * @throws IllegalArgumentException jika {@code nama} null atau kosong
     */
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pelanggan tidak boleh kosong!");
        }
        this.nama = nama.trim();
    }

    /**
     * [Pertemuan 4: getter]
     *
     * @return email pelanggan
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * [Pertemuan 4: setter] [Pertemuan 9: throw]
     *
     * @param email alamat email pelanggan
     * @throws IllegalArgumentException jika {@code email} null atau kosong
     */
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email pelanggan tidak boleh kosong!");
        }
        this.email = email.trim();
    }

    /**
     * [Pertemuan 3: Method]
     * Mengembalikan teks ringkas identitas pelanggan.
     *
     * @return string berformat ID, nama, dan email pelanggan
     */
    public String getInfoTeks() {
        return String.format("ID: %s | Nama: %s | Email: %s", this.idKtp, this.nama, this.email);
    }

    /**
     * [Pertemuan 5: Method Overriding — toString()]
     * [Pertemuan 15: Refactoring — mendukung ListView&lt;Pelanggan&gt; dan ComboBox&lt;Pelanggan&gt; langsung]
     *
     * @return representasi teks pelanggan untuk tampilan UI
     */
    @Override
    public String toString() {
        return getInfoTeks();
    }
}
