package com.mycompany.projectoop;

import java.io.Serializable;

/**
 * [Pertemuan 4, 10, 11, 14] Class entitas Pelanggan (Aggregation pada Bengkel).
 * Dilengkapi atribut email untuk demonstrasi validasi Regex pada Pertemuan 14.
 */
public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String idKtp;
    private String nama;
    private String email;

    public Pelanggan(String idKtp, String nama, String email) {
        setIdKtp(idKtp);
        setNama(nama);
        setEmail(email);
    }

    public String getIdKtp() {
        return this.idKtp;
    }

    public void setIdKtp(String idKtp) {
        if (idKtp == null || idKtp.trim().isEmpty()) {
            throw new IllegalArgumentException("No KTP/ID pelanggan tidak boleh kosong!");
        }
        this.idKtp = idKtp.trim();
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pelanggan tidak boleh kosong!");
        }
        this.nama = nama.trim();
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email pelanggan tidak boleh kosong!");
        }
        this.email = email.trim();
    }

    public String getInfoTeks() {
        return String.format("ID: %s | Nama: %s | Email: %s", this.idKtp, this.nama, this.email);
    }
}
