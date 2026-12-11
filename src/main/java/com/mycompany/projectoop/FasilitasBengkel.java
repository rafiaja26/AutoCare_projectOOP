package com.mycompany.projectoop;

import java.io.Serializable;

/**
 * [Pertemuan 10] Class komponen internal Bengkel (Composition).
 * Diinstansiasi langsung di dalam constructor Bengkel.
 */
public class FasilitasBengkel implements Serializable {
    private static final long serialVersionUID = 1L;

    private String namaFasilitas;
    private int kapasitasBay;

    public FasilitasBengkel(String namaFasilitas, int kapasitasBay) {
        setNamaFasilitas(namaFasilitas);
        setKapasitasBay(kapasitasBay);
    }

    public String getNamaFasilitas() {
        return this.namaFasilitas;
    }

    public void setNamaFasilitas(String namaFasilitas) {
        if (namaFasilitas == null || namaFasilitas.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama fasilitas tidak boleh kosong!");
        }
        this.namaFasilitas = namaFasilitas.trim();
    }

    public int getKapasitasBay() {
        return this.kapasitasBay;
    }

    public void setKapasitasBay(int kapasitasBay) {
        if (kapasitasBay <= 0) {
            throw new IllegalArgumentException("Kapasitas bay harus lebih dari 0!");
        }
        this.kapasitasBay = kapasitasBay;
    }

    public String getInfoFasilitas() {
        return "[" + this.namaFasilitas + "] Kapasitas " + this.kapasitasBay + " bay servis";
    }
}
