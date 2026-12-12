package com.mycompany.projectoop.controller;

import com.mycompany.projectoop.model.Bengkel;
import com.mycompany.projectoop.model.Bus;
import com.mycompany.projectoop.model.Kendaraan;
import com.mycompany.projectoop.model.KendaraanTidakDitemukanException;
import com.mycompany.projectoop.model.Mobil;
import com.mycompany.projectoop.model.Motor;
import com.mycompany.projectoop.model.Pelanggan;
import com.mycompany.projectoop.model.TransaksiServis;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

/**
 * [Pertemuan 14: Controller FXML — @FXML, initialize(), Event Handling, Validasi Input, Error Handling, Alert/Dialog]
 * [Pertemuan 15: Separation of Concerns, MVC — Lapisan Controller, Refactoring, Dokumentasi Javadoc]
 * Menghubungkan {@code DashboardView.fxml} (View) dengan {@link Bengkel} (Model).
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class DashboardController {

    // [Pertemuan 14: Validasi Regex] [Pertemuan 15: Introduce Constant]
    private static final String REGEX_PLAT = "^[A-Z]{1,2}\\s?[0-9]{1,4}\\s?[A-Z]{1,3}$";
    private static final String REGEX_EMAIL = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final List<String> OPSI_STATUS_SERVIS = Arrays.asList("Menunggu", "Dikerjakan", "Selesai");

    // [Pertemuan 15: Dependency Injection — referensi Model disuntikkan dari AutoCareApp]
    private Bengkel bengkel;
    private Runnable aksiLogout;

    // --- [Pertemuan 14: Injeksi Komponen View via anotasi @FXML] ---
    @FXML private Label lblHeaderInfo;
    @FXML private Label lblStatusBar;
    @FXML private Label lblTotalStatistik;

    // Tab 1: Kendaraan
    @FXML private ToggleGroup grupJenisKendaraan;
    @FXML private RadioButton rbMobil;
    @FXML private RadioButton rbMotor;
    @FXML private RadioButton rbBus;
    @FXML private TextField txtPlatNomor;
    @FXML private TextField txtNamaPemilik;
    @FXML private TextField txtTahun;
    @FXML private Label lblAtributKhusus;
    @FXML private TextField txtAtributKhusus;
    @FXML private ComboBox<String> cbKategoriServis;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private TextArea taCatatanKeluhan;
    @FXML private CheckBox chkPrioritasExpress;
    @FXML private Label lblValidasiKendaraan;
    @FXML private Button btnResetKendaraan;
    @FXML private TextField txtCariKendaraan;
    // [Pertemuan 15: Refactoring — ListView langsung menyimpan objek domain Kendaraan]
    @FXML private ListView<Kendaraan> lvKendaraan;

    // Tab 2: Pelanggan
    @FXML private TextField txtIdKtp;
    @FXML private TextField txtNamaPelanggan;
    @FXML private TextField txtEmailPelanggan;
    @FXML private Label lblValidasiPelanggan;
    @FXML private Button btnResetPelanggan;
    @FXML private TextField txtCariPelanggan;
    @FXML private ListView<Pelanggan> lvPelanggan;

    // Tab 3: Transaksi & Log
    @FXML private ComboBox<Pelanggan> cbPilihPelanggan;
    @FXML private ComboBox<Kendaraan> cbPilihKendaraan;
    @FXML private TextArea taLogServis;

    /**
     * [Pertemuan 14: Method initialize() — dipanggil otomatis oleh FXMLLoader]
     * Mengisi opsi awal ComboBox kategori servis dan tanggal masuk default.
     */
    @FXML
    public void initialize() {
        cbKategoriServis.getItems().addAll(
                "Servis Berkala",
                "Perbaikan Mesin",
                "Body & Cat",
                "Kelistrikan",
                "Inspeksi Kelayakan");
        cbKategoriServis.setValue("Servis Berkala");
        dpTanggalMasuk.setValue(LocalDate.now());
    }

    /**
     * [Pertemuan 15: Implementasi MVC — Dependency Injection Model ke Controller]
     * Menerima konteks aplikasi dari {@code AutoCareApp} lalu menyinkronkan tampilan awal.
     *
     * @param bengkel     instance model {@link Bengkel} yang dibagi antar-scene
     * @param namaPetugas nama petugas yang sedang login
     * @param statusAwal  pesan status hasil pemuatan data awal
     * @param aksiLogout  callback untuk kembali ke Scene Login
     */
    public void setKonteksAplikasi(
            Bengkel bengkel, String namaPetugas, String statusAwal, Runnable aksiLogout) {
        this.bengkel = bengkel;
        this.aksiLogout = aksiLogout;

        lblHeaderInfo.setText(bengkel.getNamaBengkel() + " — Petugas: " + namaPetugas
                + " | " + bengkel.getInfoFasilitas());
        setStatusBar(statusAwal);
        segarkanSemuaTampilan();
    }

    // --- [Pertemuan 14: Event Handling dengan event.getSource()] ---

    @FXML
    private void handleUbahJenisKendaraan(ActionEvent event) {
        // [Pertemuan 2: control flow if-else if]
        Object sumber = event.getSource();
        if (sumber == rbMobil) {
            lblAtributKhusus.setText("Jumlah Pintu:");
            txtAtributKhusus.setPromptText("Contoh: 4");
        } else if (sumber == rbMotor) {
            lblAtributKhusus.setText("Tipe Transmisi:");
            txtAtributKhusus.setPromptText("Contoh: Automatic CVT / Manual");
        } else if (sumber == rbBus) {
            lblAtributKhusus.setText("Kapasitas:");
            txtAtributKhusus.setPromptText("Contoh: 45");
        }
        txtAtributKhusus.clear();
    }

    @FXML
    private void handleResetForm(ActionEvent event) {
        if (event.getSource() == btnResetKendaraan) {
            bersihkanFormKendaraan();
            setStatusBar("Form input kendaraan dibersihkan.");
        } else if (event.getSource() == btnResetPelanggan) {
            bersihkanFormPelanggan();
            setStatusBar("Form input pelanggan dibersihkan.");
        }
    }

    // --- [Pertemuan 14: Validasi Input Berlapis & Error Handling try-catch-finally] ---

    @FXML
    private void handleTambahKendaraan() {
        String plat = txtPlatNomor.getText().trim().toUpperCase();
        String pemilik = txtNamaPemilik.getText().trim();
        String teksTahun = txtTahun.getText().trim();
        String atributKhusus = txtAtributKhusus.getText().trim();
        String kategori = cbKategoriServis.getValue();
        LocalDate tanggal = dpTanggalMasuk.getValue();
        String keluhan = taCatatanKeluhan.getText().trim();
        boolean express = chkPrioritasExpress.isSelected();

        if (plat.isEmpty() || pemilik.isEmpty() || teksTahun.isEmpty() || atributKhusus.isEmpty()) {
            tampilkanPesanValidasi(lblValidasiKendaraan, "Semua kolom wajib diisi!", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Input", "Data Belum Lengkap",
                    "Plat nomor, nama pemilik, tahun, dan atribut khusus wajib diisi.");
            return;
        }

        if (!plat.matches(REGEX_PLAT)) {
            tampilkanPesanValidasi(lblValidasiKendaraan, "Format plat tidak valid (contoh: B 1234 ABC).", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Regex", "Format Plat Nomor Salah",
                    "Gunakan format plat Indonesia yang benar, misalnya: B 1234 ABC.");
            return;
        }

        if (bengkel.isPlatSudahTerdaftar(plat)) {
            tampilkanPesanValidasi(lblValidasiKendaraan, "Plat " + plat + " sudah terdaftar!", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Duplikasi", "Plat Nomor Sudah Ada",
                    "Kendaraan dengan plat " + plat + " sudah terdaftar di bengkel.");
            return;
        }

        // [Pertemuan 9 & 14: try-catch-finally untuk NumberFormatException & IllegalArgumentException]
        try {
            int tahun = Integer.parseInt(teksTahun);
            Kendaraan kendaraanBaru;

            // [Pertemuan 3 & 6: Object Instantiation & Runtime Polymorphism (referensi superclass Kendaraan)]
            if (rbMobil.isSelected()) {
                kendaraanBaru = new Mobil(plat, pemilik, tahun, Integer.parseInt(atributKhusus));
            } else if (rbMotor.isSelected()) {
                kendaraanBaru = new Motor(plat, pemilik, tahun, atributKhusus);
            } else {
                kendaraanBaru = new Bus(plat, pemilik, tahun, Integer.parseInt(atributKhusus));
            }

            kendaraanBaru.setKategoriServis(kategori);
            kendaraanBaru.setTanggalMasuk(tanggal);
            kendaraanBaru.setCatatanKeluhan(keluhan);
            kendaraanBaru.setPrioritasExpress(express);

            bengkel.tambahKendaraan(kendaraanBaru);
            tampilkanPesanValidasi(lblValidasiKendaraan, "Kendaraan " + plat + " berhasil ditambahkan.", false);
            bersihkanFormKendaraan();
            segarkanSemuaTampilan();

            DialogHelper.tampilkanInfo(
                    "Sukses", "Kendaraan Berhasil Ditambahkan",
                    kendaraanBaru.getDetailLengkap());
        } catch (NumberFormatException e) {
            tampilkanPesanValidasi(lblValidasiKendaraan, "Tahun / angka harus berupa bilangan bulat!", true);
            DialogHelper.tampilkanError(
                    "Error Konversi Angka", "Format Angka Tidak Valid",
                    "Pastikan Tahun dan Jumlah Pintu/Kapasitas diisi angka bulat.\nDetail: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            tampilkanPesanValidasi(lblValidasiKendaraan, e.getMessage(), true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Rentang Data", "Nilai Tidak Memenuhi Batas", e.getMessage());
        } finally {
            setStatusBar("Proses validasi & tambah kendaraan selesai dijalankan.");
        }
    }

    // --- [Pertemuan 13 & 14: KeyEvent (Live Search & ESC) + MouseEvent (Double Click)] ---

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        segarkanDaftarKendaraan(txtCariKendaraan.getText());
    }

    @FXML
    private void handleTombolPencarian(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            txtCariKendaraan.clear();
            segarkanDaftarKendaraan("");
            setStatusBar("Pencarian dibersihkan (shortcut ESC).");
        }
    }

    @FXML
    private void handleKlikDaftarKendaraan(MouseEvent event) {
        if (event.getClickCount() == 2) {
            Kendaraan terpilih = getKendaraanTerpilih();
            if (terpilih != null) {
                DialogHelper.tampilkanInfo(
                        "Detail Kendaraan",
                        terpilih.getJenisKendaraan() + " — " + terpilih.getPlatNomor(),
                        terpilih.getDetailLengkap());
            }
        }
    }

    // --- [Pertemuan 14: TextInputDialog, ChoiceDialog, & Custom Exception Handling] ---

    @FXML
    private void handleCariCepatDialog() {
        Optional<String> inputPlat = DialogHelper.tampilkanInputTeks(
                "Cari Cepat Kendaraan",
                "Masukkan Plat Nomor Kendaraan",
                "Plat Nomor:", "");

        if (inputPlat.isEmpty() || inputPlat.get().trim().isEmpty()) {
            return;
        }

        // [Pertemuan 9: Menangkap Custom Exception KendaraanTidakDitemukanException]
        try {
            Kendaraan ditemukan = bengkel.cariKendaraan(inputPlat.get());
            DialogHelper.tampilkanInfo(
                    "Kendaraan Ditemukan",
                    "Data Kendaraan " + ditemukan.getPlatNomor(),
                    ditemukan.getDetailLengkap());
        } catch (KendaraanTidakDitemukanException e) {
            DialogHelper.tampilkanPeringatan(
                    "Data Tidak Ditemukan", "Pencarian Gagal", e.getMessage());
        } finally {
            setStatusBar("Pencarian cepat plat selesai.");
        }
    }

    @FXML
    private void handleUbahStatus() {
        Kendaraan terpilih = getKendaraanTerpilih();
        if (terpilih == null) {
            DialogHelper.tampilkanPeringatan(
                    "Pilih Data", "Belum Ada Kendaraan Dipilih",
                    "Silakan pilih kendaraan pada daftar terlebih dahulu.");
            return;
        }

        Optional<String> pilihan = DialogHelper.tampilkanPilihan(
                "Ubah Status Servis",
                "Kendaraan: " + terpilih.getPlatNomor(),
                "Pilih status baru:",
                terpilih.getStatusServis(),
                OPSI_STATUS_SERVIS);

        pilihan.ifPresent(statusBaru -> {
            terpilih.setStatusServis(statusBaru);
            segarkanSemuaTampilan();
            setStatusBar("Status kendaraan " + terpilih.getPlatNomor() + " diubah menjadi " + statusBaru + ".");
        });
    }

    @FXML
    private void handleHapusKendaraan() {
        Kendaraan terpilih = getKendaraanTerpilih();
        if (terpilih == null) {
            DialogHelper.tampilkanPeringatan(
                    "Pilih Data", "Belum Ada Kendaraan Dipilih",
                    "Pilih kendaraan yang ingin dihapus terlebih dahulu.");
            return;
        }

        boolean konfirmasi = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Hapus",
                "Hapus kendaraan " + terpilih.getPlatNomor() + "?",
                "Pemilik: " + terpilih.getPemilik() + "\nAksi ini tidak dapat dibatalkan.");

        if (konfirmasi) {
            int indeksAsli = bengkel.getDaftarKendaraan().indexOf(terpilih);
            if (bengkel.hapusKendaraan(indeksAsli)) {
                segarkanSemuaTampilan();
                setStatusBar("Kendaraan " + terpilih.getPlatNomor() + " berhasil dihapus.");
            }
        }
    }

    // --- [Pertemuan 9 & 14: Tab 2 Pelanggan — HashMap (.put, .containsKey, .get) & Validasi Regex] ---

    @FXML
    private void handleTambahPelanggan() {
        String id = txtIdKtp.getText().trim();
        String nama = txtNamaPelanggan.getText().trim();
        String email = txtEmailPelanggan.getText().trim();

        if (id.isEmpty() || nama.isEmpty() || email.isEmpty()) {
            tampilkanPesanValidasi(lblValidasiPelanggan, "ID KTP, Nama, dan Email wajib diisi!", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Input", "Data Pelanggan Belum Lengkap",
                    "Lengkapi seluruh kolom sebelum menyimpan.");
            return;
        }

        if (!email.matches(REGEX_EMAIL)) {
            tampilkanPesanValidasi(lblValidasiPelanggan, "Format email tidak valid!", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Regex", "Format Email Salah",
                    "Masukkan format email yang benar, contoh: budi@autocare.id.");
            return;
        }

        if (bengkel.isPelangganSudahTerdaftar(id)) {
            tampilkanPesanValidasi(lblValidasiPelanggan, "No KTP/ID " + id + " sudah terdaftar!", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Duplikasi", "ID Pelanggan Sudah Ada",
                    "Pelanggan dengan ID " + id + " sudah terdaftar.");
            return;
        }

        Pelanggan pelangganBaru = new Pelanggan(id, nama, email);
        bengkel.tambahPelanggan(pelangganBaru);
        tampilkanPesanValidasi(lblValidasiPelanggan, "Pelanggan " + nama + " berhasil ditambahkan.", false);
        bersihkanFormPelanggan();
        segarkanSemuaTampilan();
        DialogHelper.tampilkanInfo("Sukses", "Pelanggan Ditambahkan", pelangganBaru.getInfoTeks());
    }

    /**
     * [Pertemuan 9: Pencarian HashMap berdasarkan KEY menggunakan .containsKey() & .get()]
     */
    @FXML
    private void handleCariPelanggan() {
        String idCari = txtCariPelanggan.getText().trim();
        if (idCari.isEmpty()) {
            DialogHelper.tampilkanPeringatan(
                    "Cari Pelanggan", "ID KTP Kosong",
                    "Masukkan No KTP/ID pelanggan yang ingin dicari.");
            return;
        }

        if (bengkel.isPelangganSudahTerdaftar(idCari)) {
            Pelanggan ditemukan = bengkel.getPelanggan(idCari);
            DialogHelper.tampilkanInfo(
                    "Pelanggan Ditemukan",
                    "ID KTP: " + ditemukan.getIdKtp(),
                    ditemukan.getInfoTeks());
            setStatusBar("Pelanggan dengan ID " + idCari + " ditemukan.");
        } else {
            DialogHelper.tampilkanPeringatan(
                    "Data Tidak Ditemukan",
                    "Pelanggan Belum Terdaftar",
                    "Tidak ada pelanggan dengan No KTP/ID '" + idCari + "'.");
            setStatusBar("Pelanggan dengan ID " + idCari + " tidak ditemukan.");
        }
    }

    // --- [Pertemuan 9, 10, 11, 14: Tab 3 Transaksi Servis (Association) & Log File Teks] ---

    @FXML
    private void handleProsesServis() {
        Pelanggan pilihanPelanggan = cbPilihPelanggan.getValue();
        Kendaraan pilihanKendaraan = cbPilihKendaraan.getValue();

        if (pilihanPelanggan == null || pilihanKendaraan == null) {
            DialogHelper.tampilkanPeringatan(
                    "Data Belum Dipilih", "Pilih Pelanggan dan Kendaraan",
                    "Silakan pilih pelanggan serta kendaraan yang akan diservis.");
            return;
        }

        try {
            // [Pertemuan 9: Lookup pelanggan dari HashMap menggunakan key idKtp (.get)]
            Pelanggan pelanggan = bengkel.getPelanggan(pilihanPelanggan.getIdKtp());
            String struk = TransaksiServis.prosesTransaksi(pelanggan, pilihanKendaraan);

            segarkanSemuaTampilan();
            DialogHelper.tampilkanInfo("Transaksi Berhasil", "Struk Servis AutoCare", struk);
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanError(
                    "Error Transaksi", "Gagal Memproses Servis",
                    "Data pilihan tidak valid: " + e.getMessage());
        } finally {
            setStatusBar("Proses transaksi servis selesai.");
        }
    }

    @FXML
    private void handleRefreshLog() {
        taLogServis.setText(bengkel.bacaLogServis());
        setStatusBar("Log servis dimuat ulang dari " + TransaksiServis.FILE_LOG + ".");
    }

    // --- [Pertemuan 11 & 14: Simpan/Muat Serialisasi dengan Alert ERROR saat Gagal I/O] ---

    @FXML
    private void handleSimpanData() {
        try {
            String hasil = bengkel.simpanDataKeFile();
            setStatusBar(hasil);
            DialogHelper.tampilkanInfo("Simpan Data", "Status Penyimpanan", hasil);
        } catch (IOException e) {
            setStatusBar("Gagal menyimpan data: " + e.getMessage());
            DialogHelper.tampilkanError(
                    "Error File I/O", "Gagal Menyimpan Data",
                    "Terjadi kesalahan saat menyimpan ke file: " + e.getMessage());
        }
    }

    @FXML
    private void handleMuatData() {
        try {
            String hasil = bengkel.muatDataDariFile();
            segarkanSemuaTampilan();
            setStatusBar(hasil);
            DialogHelper.tampilkanInfo("Muat Data", "Status Pemuatan", hasil);
        } catch (IOException | ClassNotFoundException e) {
            setStatusBar("Gagal memuat data: " + e.getMessage());
            DialogHelper.tampilkanError(
                    "Error File I/O", "Gagal Memuat Data",
                    "Terjadi kesalahan saat membaca file data: " + e.getMessage());
        }
    }

    @FXML
    private void handleLogout() {
        boolean yakin = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout",
                "Kembali ke halaman login?",
                "Data akan disimpan otomatis sebelum kembali ke Scene Login.");
        if (yakin && aksiLogout != null) {
            try {
                bengkel.simpanDataKeFile();
            } catch (IOException e) {
                DialogHelper.tampilkanError(
                        "Error File I/O", "Gagal Menyimpan Sebelum Logout", e.getMessage());
            }
            aksiLogout.run();
        }
    }

    // --- [Pertemuan 15: Refactoring — Extract Method untuk helper internal Controller] ---

    private Kendaraan getKendaraanTerpilih() {
        return lvKendaraan.getSelectionModel().getSelectedItem();
    }

    private void segarkanSemuaTampilan() {
        segarkanDaftarKendaraan(txtCariKendaraan.getText());
        lvPelanggan.getItems().setAll(bengkel.getDaftarPelanggan());
        cbPilihPelanggan.getItems().setAll(bengkel.getDaftarPelanggan());
        cbPilihKendaraan.getItems().setAll(bengkel.getDaftarKendaraan());
        taLogServis.setText(bengkel.bacaLogServis());
        lblTotalStatistik.setText(
                "Kendaraan: " + bengkel.getJumlahKendaraan()
                        + " (Total dibuat: " + Kendaraan.getTotalKendaraanDibuat() + ")"
                        + " | Pelanggan: " + bengkel.getJumlahPelanggan());
    }

    private void segarkanDaftarKendaraan(String kataKunci) {
        lvKendaraan.getItems().setAll(bengkel.cariKendaraan(kataKunci, true));
    }

    private void bersihkanFormKendaraan() {
        txtPlatNomor.clear();
        txtNamaPemilik.clear();
        txtTahun.clear();
        txtAtributKhusus.clear();
        taCatatanKeluhan.clear();
        chkPrioritasExpress.setSelected(false);
        cbKategoriServis.setValue("Servis Berkala");
        dpTanggalMasuk.setValue(LocalDate.now());
    }

    private void bersihkanFormPelanggan() {
        txtIdKtp.clear();
        txtNamaPelanggan.clear();
        txtEmailPelanggan.clear();
    }

    private void tampilkanPesanValidasi(Label target, String pesan, boolean isError) {
        target.setText(pesan);
        target.setStyle(isError
                ? "-fx-text-fill: #c0392b; -fx-font-weight: bold;"
                : "-fx-text-fill: #27ae60; -fx-font-weight: bold;");
    }

    private void setStatusBar(String pesan) {
        lblStatusBar.setText(pesan);
    }
}
