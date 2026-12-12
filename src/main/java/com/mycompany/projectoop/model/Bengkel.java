package com.mycompany.projectoop.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

/**
 * [Pertemuan 6: Compile-time Polymorphism — Method Overloading]
 * [Pertemuan 9: Collection Framework — ArrayList & HashMap, Exception handling]
 * [Pertemuan 10: Composition (FasilitasBengkel) & Aggregation (Kendaraan, Pelanggan)]
 * [Pertemuan 11: File I/O, Object Serialization & Deserialization]
 * [Pertemuan 15: Separation of Concerns, MVC — Manager Model (File I/O sebagai Persistence), Dokumentasi Javadoc]
 * Kelas pengelola utama data kendaraan, pelanggan, dan penyimpanan file persisten AutoCare.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class Bengkel {
    public static final String FILE_DATA_DEFAULT = "data_autocare.dat";

    private final String namaBengkel;
    private final String fileData;
    // [Pertemuan 10: Composition — FasilitasBengkel diciptakan dan dimiliki penuh oleh Bengkel]
    private final FasilitasBengkel fasilitasUtama;
    // [Pertemuan 9 & 10: Collection Framework (ArrayList & HashMap) + Aggregation]
    private ArrayList<Kendaraan> daftarKendaraan;
    private HashMap<String, Pelanggan> dataPelanggan;

    /**
     * [Pertemuan 3: Constructor] [Pertemuan 4: Constructor Overloading]
     * Membuat instance Bengkel dengan file penyimpanan default ({@value #FILE_DATA_DEFAULT}).
     *
     * @param namaBengkel nama studio/bengkel
     */
    public Bengkel(String namaBengkel) {
        this(namaBengkel, FILE_DATA_DEFAULT);
    }

    /**
     * [Pertemuan 3: Constructor & Object Instantiation]
     * [Pertemuan 15: Testability — menerima path file agar mudah diuji secara terisolasi]
     *
     * @param namaBengkel nama studio/bengkel
     * @param fileData    nama/path file biner (.dat) untuk serialisasi data
     */
    public Bengkel(String namaBengkel, String fileData) {
        this.namaBengkel = namaBengkel;
        this.fileData = (fileData == null || fileData.trim().isEmpty()) ? FILE_DATA_DEFAULT : fileData.trim();
        this.fasilitasUtama = new FasilitasBengkel("Pit Stop Utama & Hidrolik", 8);
        this.daftarKendaraan = new ArrayList<>();
        this.dataPelanggan = new HashMap<>();
    }

    /**
     * @return nama bengkel
     */
    public String getNamaBengkel() {
        return this.namaBengkel;
    }

    /**
     * @return ringkasan informasi fasilitas bengkel
     */
    public String getInfoFasilitas() {
        return this.fasilitasUtama.getInfoFasilitas();
    }

    // --- [Pertemuan 9: Manajemen Kendaraan dengan ArrayList] ---

    /**
     * Menambahkan objek kendaraan ke daftar bengkel.
     *
     * @param kendaraan objek kendaraan yang akan didaftarkan
     */
    public void tambahKendaraan(Kendaraan kendaraan) {
        this.daftarKendaraan.add(kendaraan);
    }

    /**
     * [Pertemuan 2: control flow if]
     * Menghapus kendaraan berdasarkan indeks pada {@code ArrayList}.
     *
     * @param index posisi indeks kendaraan
     * @return {@code true} jika kendaraan berhasil dihapus, {@code false} jika indeks tidak valid
     */
    public boolean hapusKendaraan(int index) {
        if (index < 0 || index >= this.daftarKendaraan.size()) {
            return false;
        }
        this.daftarKendaraan.remove(index);
        return true;
    }

    /**
     * [Pertemuan 2: control flow for-each]
     * Memeriksa apakah plat nomor sudah terdaftar pada bengkel.
     *
     * @param platNomor plat nomor yang diperiksa
     * @return {@code true} jika plat nomor sudah ada
     */
    public boolean isPlatSudahTerdaftar(String platNomor) {
        for (Kendaraan k : this.daftarKendaraan) {
            if (k.getPlatNomor().equalsIgnoreCase(platNomor.trim())) {
                return true;
            }
        }
        return false;
    }

    /**
     * [Pertemuan 15: Enkapsulasi koleksi dengan Collections.unmodifiableList]
     *
     * @return daftar kendaraan read-only
     */
    public List<Kendaraan> getDaftarKendaraan() {
        return Collections.unmodifiableList(this.daftarKendaraan);
    }

    /**
     * @param index indeks kendaraan
     * @return objek {@link Kendaraan} pada indeks tersebut
     */
    public Kendaraan getKendaraan(int index) {
        return this.daftarKendaraan.get(index);
    }

    /**
     * @return jumlah kendaraan yang terdaftar
     */
    public int getJumlahKendaraan() {
        return this.daftarKendaraan.size();
    }

    /**
     * [Pertemuan 4 & 6: Method Overloading #1 — Compile-time Polymorphism]
     * [Pertemuan 9: Exception handling — throw & throws Custom Exception]
     * Mencari kendaraan secara tepat berdasarkan plat nomor.
     *
     * @param platNomor plat nomor yang dicari
     * @return objek {@link Kendaraan} yang cocok
     * @throws KendaraanTidakDitemukanException jika plat nomor tidak ditemukan
     */
    public Kendaraan cariKendaraan(String platNomor) throws KendaraanTidakDitemukanException {
        for (Kendaraan k : this.daftarKendaraan) {
            if (k.getPlatNomor().equalsIgnoreCase(platNomor.trim())) {
                return k;
            }
        }
        throw new KendaraanTidakDitemukanException(
                "Kendaraan dengan plat '" + platNomor + "' tidak terdaftar di sistem.");
    }

    /**
     * [Pertemuan 2: control flow for-each & if-else]
     * [Pertemuan 4 & 6: Method Overloading #2 — Compile-time Polymorphism]
     * Mencari daftar kendaraan berdasarkan kata kunci plat, pemilik, atau jenis.
     *
     * @param kataKunci     teks pencarian
     * @param cocokSebagian {@code true} untuk pencarian parsial (live search), {@code false} untuk exact match plat
     * @return daftar kendaraan yang cocok dengan kata kunci
     */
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

    // --- [Pertemuan 9: Manajemen Pelanggan dengan HashMap (.put, .containsKey, .get)] ---

    /**
     * Menambahkan pelanggan ke {@code HashMap} menggunakan {@code idKtp} sebagai key.
     *
     * @param pelanggan objek pelanggan baru
     */
    public void tambahPelanggan(Pelanggan pelanggan) {
        this.dataPelanggan.put(pelanggan.getIdKtp(), pelanggan);
    }

    /**
     * Memeriksa keberadaan pelanggan di {@code HashMap} melalui {@code containsKey()}.
     *
     * @param idKtp nomor KTP/ID pelanggan
     * @return {@code true} jika ID sudah terdaftar
     */
    public boolean isPelangganSudahTerdaftar(String idKtp) {
        return idKtp != null && this.dataPelanggan.containsKey(idKtp.trim());
    }

    /**
     * Mengambil data pelanggan berdasarkan key {@code idKtp} melalui {@code HashMap.get()}.
     *
     * @param idKtp nomor KTP/ID pelanggan
     * @return objek {@link Pelanggan} jika ditemukan, atau {@code null} jika tidak ada
     */
    public Pelanggan getPelanggan(String idKtp) {
        if (idKtp == null) {
            return null;
        }
        return this.dataPelanggan.get(idKtp.trim());
    }

    /**
     * [Pertemuan 15: Enkapsulasi koleksi dengan Collections.unmodifiableList]
     *
     * @return daftar seluruh pelanggan read-only
     */
    public List<Pelanggan> getDaftarPelanggan() {
        return Collections.unmodifiableList(new ArrayList<>(this.dataPelanggan.values()));
    }

    /**
     * @return jumlah pelanggan terdaftar
     */
    public int getJumlahPelanggan() {
        return this.dataPelanggan.size();
    }

    // --- [Pertemuan 11: File I/O, Stream, Object Serialization & Deserialization] ---

    /**
     * [Pertemuan 11: Object Serialization dengan ObjectOutputStream]
     * [Pertemuan 9: throws IOException agar Controller dapat menampilkan Alert ERROR]
     * Menyimpan koleksi kendaraan dan pelanggan ke file biner (.dat).
     *
     * @return pesan ringkasan hasil penyimpanan
     * @throws IOException jika terjadi kegagalan saat menulis ke file
     */
    public String simpanDataKeFile() throws IOException {
        try (FileOutputStream fileOut = new FileOutputStream(this.fileData);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(this.daftarKendaraan);
            out.writeObject(this.dataPelanggan);
            return "Data berhasil disimpan ke " + this.fileData + " ("
                    + this.daftarKendaraan.size() + " kendaraan, "
                    + this.dataPelanggan.size() + " pelanggan).";
        }
    }

    /**
     * [Pertemuan 11: Object Deserialization dengan ObjectInputStream]
     * [Pertemuan 9: throws IOException, ClassNotFoundException]
     * Memuat koleksi kendaraan dan pelanggan dari file biner (.dat). Jika file belum ada,
     * data awal contoh akan dimuat secara otomatis.
     *
     * @return pesan ringkasan hasil pemuatan data
     * @throws IOException            jika terjadi kesalahan pembacaan file
     * @throws ClassNotFoundException jika class objek hasil deserialisasi tidak ditemukan
     */
    @SuppressWarnings("unchecked")
    public String muatDataDariFile() throws IOException, ClassNotFoundException {
        File file = new File(this.fileData);
        if (!file.exists()) {
            muatDataAwalJikaKosong();
            return "File " + this.fileData + " belum ada; data awal AutoCare dimuat ("
                    + this.daftarKendaraan.size() + " kendaraan).";
        }

        try (FileInputStream fileIn = new FileInputStream(file);
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            this.daftarKendaraan = (ArrayList<Kendaraan>) in.readObject();
            this.dataPelanggan = (HashMap<String, Pelanggan>) in.readObject();
            Kendaraan.setTotalKendaraanDibuat(this.daftarKendaraan.size());
            return "Data berhasil dimuat dari " + this.fileData + " ("
                    + this.daftarKendaraan.size() + " kendaraan, "
                    + this.dataPelanggan.size() + " pelanggan).";
        }
    }

    /**
     * [Pertemuan 2: control flow while]
     * [Pertemuan 11: Membaca file teks log_servis.txt menggunakan File & Scanner]
     *
     * @return seluruh isi file log servis atau pesan status jika belum tersedia
     */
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

    // [Pertemuan 3: Object Instantiation] [Pertemuan 13: Data awal agar GUI langsung terisi]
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
