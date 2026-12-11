package com.mycompany.projectoop;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

/**
 * [Pertemuan 6, 9, 10, 11, 13, 14] Class induk pengelola sistem AutoCare.
 * - Composition: menginstansiasi FasilitasBengkel di dalam constructor.
 * - Aggregation: mengelola ArrayList<Kendaraan> dan HashMap<String, Pelanggan>.
 * - Method Overloading: cariKendaraan(plat) dan cariKendaraan(kataKunci, cocokSebagian).
 * - File I/O & Serialization: simpan/muat data_autocare.dat dan baca log_servis.txt.
 */
public class Bengkel {
    private static final String FILE_DATA = "data_autocare.dat";

    private final String namaBengkel;
    private final FasilitasBengkel fasilitasUtama; // [Pertemuan 10] Composition
    private ArrayList<Kendaraan> daftarKendaraan;  // [Pertemuan 9 & 10] Aggregation
    private HashMap<String, Pelanggan> dataPelanggan; // [Pertemuan 9 & 10] Aggregation

    public Bengkel(String namaBengkel) {
        this.namaBengkel = namaBengkel;
        this.fasilitasUtama = new FasilitasBengkel("Pit Stop Utama & Hidrolik", 8);
        this.daftarKendaraan = new ArrayList<>();
        this.dataPelanggan = new HashMap<>();
    }

    public String getNamaBengkel() {
        return this.namaBengkel;
    }

    public String getInfoFasilitas() {
        return this.fasilitasUtama.getInfoFasilitas();
    }

    // --- Manajemen Kendaraan (ArrayList) ---

    public void tambahKendaraan(Kendaraan kendaraan) {
        this.daftarKendaraan.add(kendaraan);
    }

    public boolean hapusKendaraan(int index) {
        if (index < 0 || index >= this.daftarKendaraan.size()) {
            return false;
        }
        this.daftarKendaraan.remove(index);
        return true;
    }

    public boolean isPlatSudahTerdaftar(String platNomor) {
        for (Kendaraan k : this.daftarKendaraan) {
            if (k.getPlatNomor().equalsIgnoreCase(platNomor.trim())) {
                return true;
            }
        }
        return false;
    }

    public List<Kendaraan> getDaftarKendaraan() {
        return Collections.unmodifiableList(this.daftarKendaraan);
    }

    public Kendaraan getKendaraan(int index) {
        return this.daftarKendaraan.get(index);
    }

    public int getJumlahKendaraan() {
        return this.daftarKendaraan.size();
    }

    // [Pertemuan 6 & 9] Method Overloading #1: Cari tepat berdasarkan plat nomor (melempar Custom Exception)
    public Kendaraan cariKendaraan(String platNomor) throws KendaraanTidakDitemukanException {
        for (Kendaraan k : this.daftarKendaraan) {
            if (k.getPlatNomor().equalsIgnoreCase(platNomor.trim())) {
                return k;
            }
        }
        throw new KendaraanTidakDitemukanException(
                "Kendaraan dengan plat '" + platNomor + "' tidak terdaftar di sistem.");
    }

    // [Pertemuan 6] Method Overloading #2: Live search berdasarkan plat/pemilik/jenis (untuk KeyEvent GUI)
    public List<Kendaraan> cariKendaraan(String kataKunci, boolean cocokSebagian) {
        List<Kendaraan> hasil = new ArrayList<>();
        String query = (kataKunci == null) ? "" : kataKunci.trim().toLowerCase();
        for (Kendaraan k : this.daftarKendaraan) {
            if (query.isEmpty()) {
                hasil.add(k);
                continue;
            }
            if (cocokSebagian) {
                boolean cocok = k.getPlatNomor().toLowerCase().contains(query)
                        || k.getPemilik().toLowerCase().contains(query)
                        || k.getJenisKendaraan().toLowerCase().contains(query);
                if (cocok) {
                    hasil.add(k);
                }
            } else if (k.getPlatNomor().equalsIgnoreCase(query)) {
                hasil.add(k);
            }
        }
        return hasil;
    }

    // --- Manajemen Pelanggan (HashMap) ---

    public void tambahPelanggan(Pelanggan pelanggan) {
        this.dataPelanggan.put(pelanggan.getIdKtp(), pelanggan);
    }

    public boolean isPelangganSudahTerdaftar(String idKtp) {
        return this.dataPelanggan.containsKey(idKtp.trim());
    }

    public Pelanggan getPelanggan(String idKtp) {
        return this.dataPelanggan.get(idKtp.trim());
    }

    public List<Pelanggan> getDaftarPelanggan() {
        return new ArrayList<>(this.dataPelanggan.values());
    }

    public int getJumlahPelanggan() {
        return this.dataPelanggan.size();
    }

    // --- [Pertemuan 11] Object Serialization & Deserialization ---

    public String simpanDataKeFile() {
        try (FileOutputStream fileOut = new FileOutputStream(FILE_DATA);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(this.daftarKendaraan);
            out.writeObject(this.dataPelanggan);
            return "Data berhasil disimpan ke " + FILE_DATA + " ("
                    + this.daftarKendaraan.size() + " kendaraan, "
                    + this.dataPelanggan.size() + " pelanggan).";
        } catch (Exception e) {
            return "Gagal menyimpan data: " + e.getMessage();
        }
    }

    @SuppressWarnings("unchecked")
    public String muatDataDariFile() {
        File fileData = new File(FILE_DATA);
        if (!fileData.exists()) {
            muatDataAwalJikaKosong();
            return "File " + FILE_DATA + " belum ada; data awal AutoCare dimuat ("
                    + this.daftarKendaraan.size() + " kendaraan).";
        }

        try (FileInputStream fileIn = new FileInputStream(fileData);
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            this.daftarKendaraan = (ArrayList<Kendaraan>) in.readObject();
            this.dataPelanggan = (HashMap<String, Pelanggan>) in.readObject();
            Kendaraan.setTotalKendaraanDibuat(this.daftarKendaraan.size());
            return "Data berhasil dimuat dari " + FILE_DATA + " ("
                    + this.daftarKendaraan.size() + " kendaraan, "
                    + this.dataPelanggan.size() + " pelanggan).";
        } catch (Exception e) {
            return "Gagal memuat data: " + e.getMessage();
        }
    }

    // [Pertemuan 11] Membaca file teks log_servis.txt menggunakan File & Scanner
    public String bacaLogServis() {
        File fileLog = new File(TransaksiServis.FILE_LOG);
        if (!fileLog.exists()) {
            return "Belum ada riwayat log servis kendaraan (" + TransaksiServis.FILE_LOG + ").";
        }

        StringBuilder isi = new StringBuilder();
        try (Scanner scanner = new Scanner(fileLog)) {
            while (scanner.hasNextLine()) {
                isi.append(scanner.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca file log: " + e.getMessage();
        }
        return isi.length() == 0 ? "File log servis masih kosong." : isi.toString();
    }

    // [Pertemuan 13] Data awal 4 kendaraan & 3 pelanggan agar GUI langsung terisi saat pertama dijalankan
    private void muatDataAwalJikaKosong() {
        if (!this.daftarKendaraan.isEmpty()) {
            return;
        }
        Mobil m1 = new Mobil("B 1234 ABC", "Andi Pratama", 2022, 4);
        m1.setKategoriServis("Servis Berkala");
        m1.setCatatanKeluhan("AC kurang dingin dan ganti oli rutin");
        m1.setPrioritasExpress(true);

        Motor mt1 = new Motor("D 5678 XYZ", "Siti Rahma", 2023, "Automatic CVT");
        mt1.setKategoriServis("Perbaikan Mesin");
        mt1.setCatatanKeluhan("Tarikan awal agak berat");

        Bus b1 = new Bus("L 9012 BUS", "PO Nusantara", 2020, 45);
        b1.setKategoriServis("Inspeksi Kelayakan");
        b1.setCatatanKeluhan("Pengecekan rem angin sebelum rute jauh");

        Mobil m2 = new Mobil("F 4321 DEF", "Budi Santoso", 2021, 5);
        m2.setKategoriServis("Body & Cat");
        m2.setCatatanKeluhan("Baret halus di bemper belakang");

        this.daftarKendaraan.add(m1);
        this.daftarKendaraan.add(mt1);
        this.daftarKendaraan.add(b1);
        this.daftarKendaraan.add(m2);

        this.dataPelanggan.put("3201001", new Pelanggan("3201001", "Andi Pratama", "andi@autocare.id"));
        this.dataPelanggan.put("3201002", new Pelanggan("3201002", "Siti Rahma", "siti.rahma@gmail.com"));
        this.dataPelanggan.put("3201003", new Pelanggan("3201003", "Budi Santoso", "budi.s@yahoo.com"));
    }
}
