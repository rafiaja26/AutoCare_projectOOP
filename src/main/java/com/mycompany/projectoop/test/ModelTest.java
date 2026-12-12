package com.mycompany.projectoop.test;

import com.mycompany.projectoop.model.Bengkel;
import com.mycompany.projectoop.model.Bus;
import com.mycompany.projectoop.model.DapatDicuci;
import com.mycompany.projectoop.model.DapatGaransi;
import com.mycompany.projectoop.model.Kendaraan;
import com.mycompany.projectoop.model.KendaraanTidakDitemukanException;
import com.mycompany.projectoop.model.Mobil;
import com.mycompany.projectoop.model.Motor;
import com.mycompany.projectoop.model.Pelanggan;
import java.io.File;
import java.util.List;

/**
 * [Pertemuan 15: Testing — Unit Testing & Integration Testing Lapisan Model menggunakan assert]
 * Menguji 3 seam utama lapisan Model secara otomatis tanpa menjalankan JavaFX:
 * 1. Entitas & Polimorfisme (Mobil, Motor, Bus, Pelanggan, Interface)
 * 2. Repository & Collection Framework (Bengkel: ArrayList, HashMap, Custom Exception, unmodifiableList)
 * 3. Integrasi File I/O (Object Serialization & Deserialization pada file sementara)
 *
 * <p>Jalankan dengan opsi VM {@code -ea} (enable assertions):
 * {@code java -ea -cp target/classes com.mycompany.projectoop.test.ModelTest}
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class ModelTest {

    public static void main(String[] args) {
        System.out.println("=== MENJALANKAN UNIT & INTEGRATION TEST MODEL AUTOCARE ===");
        int lulus = 0;
        int gagal = 0;

        // --- [Pertemuan 15: Unit Testing Seam 1 — Entitas, Polimorfisme, & Interface] ---

        // [Pertemuan 5, 6, 7: Inheritance, Runtime Polymorphism, Interface & instanceof]
        // TC-01 (Positive): Pembuatan objek Mobil/Motor/Bus & perhitungan biaya polimorfik
        try {
            Kendaraan mobil = new Mobil("B 1234 ABC", "Andi Pratama", 2022, 4);
            mobil.setPrioritasExpress(true);
            Kendaraan motor = new Motor("D 5678 XYZ", "Siti Rahma", 2023, "Automatic CVT");
            Kendaraan bus = new Bus("L 9012 BUS", "PO Nusantara", 2020, 45);

            assert mobil.hitungEstimasiBiayaServis() == 900_000 : "Biaya Mobil Express harus 900.000";
            assert motor.hitungEstimasiBiayaServis() == 250_000 : "Biaya Motor Reguler harus 250.000";
            assert bus.hitungEstimasiBiayaServis() == 1_800_000 : "Biaya Bus Reguler harus 1.800.000";
            assert (mobil instanceof DapatDicuci) && (mobil instanceof DapatGaransi) : "Mobil harus implements DapatDicuci & DapatGaransi";
            assert !(motor instanceof DapatDicuci) && (motor instanceof DapatGaransi) : "Motor hanya implements DapatGaransi";
            assert (bus instanceof DapatDicuci) && !(bus instanceof DapatGaransi) : "Bus hanya implements DapatDicuci";

            System.out.println("[PASS] TC-01: Entitas, Polimorfisme biaya, dan Interface valid.");
            lulus++;
        } catch (Throwable t) {
            System.out.println("[FAIL] TC-01: " + t.getMessage());
            gagal++;
        }

        // [Pertemuan 4 & 9: Encapsulation (validasi setter) & Exception handling (IllegalArgumentException)]
        // TC-02 (Negative): Menolak tahun produksi & jumlah pintu tidak valid
        try {
            boolean tahunDitolak = false;
            try {
                new Mobil("B 1111 AAA", "Budi", 2099, 4);
            } catch (IllegalArgumentException e) {
                tahunDitolak = true;
            }
            assert tahunDitolak : "Seharusnya melempar IllegalArgumentException untuk tahun 2099";

            boolean pintuDitolak = false;
            try {
                new Mobil("B 1111 AAA", "Budi", 2022, 0);
            } catch (IllegalArgumentException e) {
                pintuDitolak = true;
            }
            assert pintuDitolak : "Seharusnya melempar IllegalArgumentException untuk jumlah pintu 0";

            System.out.println("[PASS] TC-02: Validasi batas tahun & jumlah pintu menolak input tidak valid.");
            lulus++;
        } catch (Throwable t) {
            System.out.println("[FAIL] TC-02: " + t.getMessage());
            gagal++;
        }

        // --- [Pertemuan 15: Unit Testing Seam 2 — Repository Bengkel] ---

        // [Pertemuan 6 & 9: Method Overloading, ArrayList, & Custom Exception (KendaraanTidakDitemukanException)]
        // TC-03 (Positive & Negative): Pencarian plat nomor & Custom Exception
        try {
            Bengkel bengkel = new Bengkel("AutoCare Test");
            bengkel.tambahKendaraan(new Mobil("B 9999 TST", "Rafi", 2024, 4));

            Kendaraan ketemu = bengkel.cariKendaraan("b 9999 tst");
            assert ketemu.getPemilik().equals("Rafi") : "Pemilik kendaraan yang ditemukan tidak sesuai";

            boolean customExDilempar = false;
            try {
                bengkel.cariKendaraan("Z 0000 XXX");
            } catch (KendaraanTidakDitemukanException e) {
                customExDilempar = true;
            }
            assert customExDilempar : "Seharusnya melempar KendaraanTidakDitemukanException";

            System.out.println("[PASS] TC-03: Pencarian plat & KendaraanTidakDitemukanException berjalan benar.");
            lulus++;
        } catch (Throwable t) {
            System.out.println("[FAIL] TC-03: " + t.getMessage());
            gagal++;
        }

        // [Pertemuan 9 & 15: HashMap (.put, .containsKey, .get) & Collections.unmodifiableList]
        // TC-04 (Positive): HashMap Pelanggan (.put, .containsKey, .get) & Collections.unmodifiableList
        try {
            Bengkel bengkel = new Bengkel("AutoCare Test");
            bengkel.tambahPelanggan(new Pelanggan("3201999", "Dina Putri", "dina@autocare.id"));

            assert bengkel.isPelangganSudahTerdaftar("3201999") : "ID KTP harus terdeteksi oleh containsKey";
            assert bengkel.getPelanggan("3201999").getNama().equals("Dina Putri") : "Nama hasil HashMap.get tidak sesuai";
            assert bengkel.getPelanggan("0000000") == null : "ID tidak terdaftar harus mengembalikan null";

            boolean listReadOnly = false;
            try {
                List<Kendaraan> daftar = bengkel.getDaftarKendaraan();
                daftar.add(new Motor("D 1111 AA", "X", 2022, "Manual"));
            } catch (UnsupportedOperationException e) {
                listReadOnly = true;
            }
            assert listReadOnly : "getDaftarKendaraan() harus mengembalikan unmodifiableList";

            System.out.println("[PASS] TC-04: Lookup HashMap & proteksi unmodifiableList berjalan benar.");
            lulus++;
        } catch (Throwable t) {
            System.out.println("[FAIL] TC-04: " + t.getMessage());
            gagal++;
        }

        // --- [Pertemuan 15: Integration Testing Seam 3 — File I/O] ---

        // [Pertemuan 11 & 15: Object Serialization, Deserialization, & Integration Testing]
        // TC-05 (Integration): Simpan ke file .dat sementara lalu muat kembali di instance baru
        File fileSementara = new File("target/test_autocare_temp.dat");
        try {
            if (fileSementara.exists()) {
                fileSementara.delete();
            }

            Bengkel modelSimpan = new Bengkel("AutoCare Simpan", fileSementara.getPath());
            modelSimpan.tambahKendaraan(new Bus("L 7777 IO", "PO Uji", 2021, 50));
            modelSimpan.tambahPelanggan(new Pelanggan("9990001", "Tester IO", "io@autocare.id"));
            modelSimpan.simpanDataKeFile();

            Bengkel modelMuat = new Bengkel("AutoCare Muat", fileSementara.getPath());
            modelMuat.muatDataDariFile();

            assert modelMuat.getJumlahKendaraan() == 1 : "Jumlah kendaraan hasil muat harus 1";
            assert modelMuat.cariKendaraan("L 7777 IO").getPemilik().equals("PO Uji") : "Data Bus tidak cocok setelah dimuat";
            assert modelMuat.getPelanggan("9990001").getNama().equals("Tester IO") : "Data Pelanggan tidak cocok setelah dimuat";

            System.out.println("[PASS] TC-05: Integrasi File I/O (Serialization & Deserialization) berhasil.");
            lulus++;
        } catch (Throwable t) {
            System.out.println("[FAIL] TC-05: " + t.getMessage());
            gagal++;
        } finally {
            if (fileSementara.exists()) {
                fileSementara.delete();
            }
        }

        System.out.println("=== RINGKASAN: " + lulus + " PASS, " + gagal + " FAIL ===");
        if (gagal > 0) {
            System.exit(1);
        }
    }
}
