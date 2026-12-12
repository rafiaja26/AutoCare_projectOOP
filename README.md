# AutoCare Service Studio — Aplikasi Manajemen Bengkel (JavaFX MVC)

Aplikasi desktop berbasis **JavaFX** untuk mengelola data kendaraan servis, pelanggan, transaksi servis, serta log & penyimpanan data persisten menggunakan **File I/O (Object Serialization & FileWriter)**. Proyek ini menerapkan seluruh konsep Pemrograman Berorientasi Objek dari **Pertemuan 2 hingga Pertemuan 15**.

## Arsitektur Sistem (MVC — Pertemuan 15)

```text
src/
└── main/
    ├── java/com/mycompany/projectoop/
    │   ├── Launcher.java                # Entry point Maven untuk JavaFX
    │   ├── AutoCareApp.java             # Bootstrapper, Scene 1 Login (Programmatic), & Wiring MVC
    │   ├── model/                       # Lapisan Model (100% murni OOP, tanpa import javafx.*)
    │   │   ├── Bengkel.java             # Manager koleksi (ArrayList, HashMap) & File I/O (.dat)
    │   │   ├── Kendaraan.java           # Abstract Superclass (Encapsulation, static, Serializable)
    │   │   ├── Mobil.java               # Subclass + Multiple Implements (DapatDicuci, DapatGaransi)
    │   │   ├── Motor.java               # Subclass + Implements (DapatGaransi)
    │   │   ├── Bus.java                 # Subclass + Implements (DapatDicuci)
    │   │   ├── Pelanggan.java           # Entitas Pelanggan (Aggregation)
    │   │   ├── FasilitasBengkel.java    # Komponen internal Bengkel (Composition)
    │   │   ├── TransaksiServis.java     # Association Pelanggan-Kendaraan & FileWriter (log_servis.txt)
    │   │   ├── DapatDicuci.java         # Interface layanan cuci
    │   │   ├── DapatGaransi.java        # Interface layanan garansi
    │   │   └── KendaraanTidakDitemukanException.java  # Custom Checked Exception
    │   ├── controller/                  # Lapisan Controller (Event Handling, Validasi, Alert/Dialog)
    │   │   ├── DashboardController.java
    │   │   └── DialogHelper.java
    │   └── test/                        # Unit & Integration Testing lapisan Model
    │       └── ModelTest.java
    └── resources/com/mycompany/projectoop/
        └── view/                        # Lapisan View Deklaratif (FXML)
            └── DashboardView.fxml
```

## Pemetaan Konsep Materi (Pertemuan 2–15)

| Pertemuan | Konsep yang Diterapkan | Lokasi Implementasi |
| :--- | :--- | :--- |
| **Pertemuan 2** | Struktur dasar Java, tipe data, variabel, operator, control flow (`if/else`, `for-each`, `while`) | Seluruh class `model` & `controller` |
| **Pertemuan 3** | Class, Object, Field, Method, Constructor, Object Instantiation | `Kendaraan`, `Pelanggan`, `FasilitasBengkel`, `Bengkel` |
| **Pertemuan 4** | Encapsulation, `private`, getter/setter tervalidasi, `static`, method/constructor overloading, `this` | `Kendaraan`, `Bengkel`, `Pelanggan`, `FasilitasBengkel` |
| **Pertemuan 5** | Inheritance (`extends`, `super`), Method Overriding (`@Override`) | `Mobil`, `Motor`, `Bus` mewarisi `Kendaraan` |
| **Pertemuan 6** | Compile-time Polymorphism (Overloading) & Runtime Polymorphism (Dynamic Binding) | `Bengkel.cariKendaraan(...)`, `Kendaraan.hitungEstimasiBiayaServis()` |
| **Pertemuan 7** | Abstract Class, Abstract Method, Interface, Multiple `implements`, `instanceof` | `Kendaraan`, `DapatDicuci`, `DapatGaransi`, `TransaksiServis` |
| **Pertemuan 9** | `try-catch-finally`, `throw`/`throws`, Custom Exception, `ArrayList`, `HashMap` | `KendaraanTidakDitemukanException`, `Bengkel`, `DashboardController` |
| **Pertemuan 10** | Composition, Aggregation, Association | `Bengkel`–`FasilitasBengkel`, `Bengkel`–`Kendaraan`/`Pelanggan`, `TransaksiServis` |
| **Pertemuan 11** | File I/O, `ObjectOutputStream`/`ObjectInputStream`, `FileWriter`, `Scanner` | `Bengkel`, `TransaksiServis` |
| **Pertemuan 13** | JavaFX `Stage`, `Scene`, Layout (`VBox`, `HBox`, `GridPane`, `BorderPane`), Event Dasar | `AutoCareApp`, `Launcher`, `DashboardView.fxml` |
| **Pertemuan 14** | FXML, `@FXML`, `initialize()`, Form Input, Regex Validation, Alert & Dialog (`Optional`) | `DashboardController`, `DialogHelper`, `DashboardView.fxml` |
| **Pertemuan 15** | Separation of Concerns, MVC, Refactoring, Unit/Integration Test, Javadoc & README | Paket `model`/`controller`/`view`, `ModelTest.java`, `README.md` |

## Prasyarat Sistem

- **JDK 17** atau lebih baru
- **Apache Maven 3.8+**
- **JavaFX 21** (otomatis diunduh oleh Maven melalui `pom.xml`)

## Cara Menjalankan Aplikasi

1. **Kompilasi & Jalankan Aplikasi JavaFX:**
   ```bash
   mvn clean javafx:run
   ```
   Login petugas default:
   - **Username:** `admin`
   - **Password:** `autocare123`

2. **Menjalankan Unit & Integration Test Lapisan Model (`ModelTest`):**
   ```bash
   mvn compile
   java -ea -cp target/classes com.mycompany.projectoop.test.ModelTest
   ```

## Tabel Skenario Pengujian UI (Black-Box Testing)

| ID Uji | Skenario Pengujian | Jenis Uji | Masukan | Hasil yang Diharapkan |
| :--- | :--- | :--- | :--- | :--- |
| **UI-01** | Login dengan kredensial valid | Positive | `admin` / `autocare123` | Masuk ke Dashboard Utama; ukuran jendela menyesuaikan. |
| **UI-02** | Login dengan password salah | Negative | `admin` / `salah` | Muncul `AlertType.ERROR`; tetap di Scene Login. |
| **UI-03** | Tambah kendaraan valid | Positive | Plat `B 2025 OOP`, Pemilik `Rafi`, Tahun `2024`, Pintu `4` | Muncul `AlertType.INFORMATION`, form bersih, data tampil di `ListView`. |
| **UI-04** | Tambah kendaraan dengan tahun huruf | Negative | Tahun `"dua ribu"` | `NumberFormatException` tertangkap; muncul `AlertType.ERROR`. |
| **UI-05** | Cari pelanggan berdasarkan ID KTP | Positive | ID `3201001` di Tab Pelanggan | `HashMap.containsKey` & `.get` menemukan data; tampil di Alert info. |
| **UI-06** | Logout kembali ke Login | Positive | Klik tombol `Logout` lalu OK | Data disimpan, ukuran minimum Stage direset, kembali ke Scene Login. |
| **UI-07** | Persistensi data antar sesi | Integration | Simpan data, tutup aplikasi, jalankan ulang | Data tersimpan di `data_autocare.dat` dimuat kembali secara otomatis. |
