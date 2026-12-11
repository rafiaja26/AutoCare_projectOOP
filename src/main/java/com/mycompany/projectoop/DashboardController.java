package com.mycompany.projectoop;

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
 * =========================================================================
 * [Pertemuan 14: Controller FXML — @FXML, initialize(), Event, Validasi, Error]
 * =========================================================================
 * Menghubungkan DashboardView.fxml dengan model Bengkel, Pelanggan, Kendaraan,
 * TransaksiServis, serta utilitas DialogHelper.
 */
public class DashboardController {

    // Pola Regex untuk validasi format plat nomor Indonesia & email pelanggan
    private static final String REGEX_PLAT = "^[A-Z]{1,2}\\s?[0-9]{1,4}\\s?[A-Z]{1,3}$";
    private static final String REGEX_EMAIL = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private Bengkel bengkel;
    private Runnable aksiLogout;
    private List<Kendaraan> kendaraanTertampil;

    // --- [Pertemuan 14: Deklarasi @FXML untuk Komponen Form & Navigasi] ---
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
    @FXML private ListView<String> lvKendaraan;

    // Tab 2: Pelanggan
    @FXML private TextField txtIdKtp;
    @FXML private TextField txtNamaPelanggan;
    @FXML private TextField txtEmailPelanggan;
    @FXML private Label lblValidasiPelanggan;
    @FXML private Button btnResetPelanggan;
    @FXML private ListView<String> lvPelanggan;

    // Tab 3: Transaksi & Log
    @FXML private ComboBox<String> cbPilihPelanggan;
    @FXML private ComboBox<String> cbPilihKendaraan;
    @FXML private TextArea taLogServis;

    // =========================================================================
    // [Pertemuan 14: Method initialize() — Dipanggil Otomatis oleh FXMLLoader]
    // =========================================================================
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

    public void setKonteksAplikasi(
            Bengkel bengkel, String namaPetugas, String statusAwal, Runnable aksiLogout) {
        this.bengkel = bengkel;
        this.aksiLogout = aksiLogout;

        lblHeaderInfo.setText(bengkel.getNamaBengkel() + " — Petugas: " + namaPetugas
                + " | " + bengkel.getInfoFasilitas());
        setStatusBar(statusAwal);
        segarkanSemuaTampilan();
    }

    // =========================================================================
    // [Pertemuan 14: Event Handling dengan Parameter Event (event.getSource())]
    // =========================================================================
    @FXML
    private void handleUbahJenisKendaraan(ActionEvent event) {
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

    // =========================================================================
    // [Pertemuan 14: Validasi Input Berlapis & Error Handling (try-catch-finally)]
    // =========================================================================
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

        // Validasi 1: Cek kolom wajib tidak kosong (.trim().isEmpty())
        if (plat.isEmpty() || pemilik.isEmpty() || teksTahun.isEmpty() || atributKhusus.isEmpty()) {
            tampilkanPesanValidasi(lblValidasiKendaraan, "Semua kolom wajib diisi!", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Input", "Data Belum Lengkap",
                    "Plat nomor, nama pemilik, tahun, dan atribut khusus wajib diisi.");
            return;
        }

        // Validasi 2: Cek format plat nomor menggunakan Regex
        if (!plat.matches(REGEX_PLAT)) {
            tampilkanPesanValidasi(lblValidasiKendaraan, "Format plat tidak valid (contoh: B 1234 ABC).", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Regex", "Format Plat Nomor Salah",
                    "Gunakan format plat Indonesia yang benar, misalnya: B 1234 ABC.");
            return;
        }

        // Validasi 3: Cek duplikasi plat nomor
        if (bengkel.isPlatSudahTerdaftar(plat)) {
            tampilkanPesanValidasi(lblValidasiKendaraan, "Plat " + plat + " sudah terdaftar!", true);
            DialogHelper.tampilkanPeringatan(
                    "Validasi Duplikasi", "Plat Nomor Sudah Ada",
                    "Kendaraan dengan plat " + plat + " sudah terdaftar di bengkel.");
            return;
        }

        // Validasi 4 & Error Handling: Konversi angka & rentang nilai (try-catch-finally)
        try {
            int tahun = Integer.parseInt(teksTahun);
            Kendaraan kendaraanBaru;

            if (rbMobil.isSelected()) {
                int pintu = Integer.parseInt(atributKhusus);
                kendaraanBaru = new Mobil(plat, pemilik, tahun, pintu);
            } else if (rbMotor.isSelected()) {
                kendaraanBaru = new Motor(plat, pemilik, tahun, atributKhusus);
            } else {
                int kapasitas = Integer.parseInt(atributKhusus);
                kendaraanBaru = new Bus(plat, pemilik, tahun, kapasitas);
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

    // =========================================================================
    // [Pertemuan 13 & 14: KeyEvent (Live Search & KeyCode.ESCAPE) + MouseEvent]
    // =========================================================================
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
            int idx = lvKendaraan.getSelectionModel().getSelectedIndex();
            if (idx >= 0 && kendaraanTertampil != null && idx < kendaraanTertampil.size()) {
                Kendaraan terpilih = kendaraanTertampil.get(idx);
                DialogHelper.tampilkanInfo(
                        "Detail Kendaraan",
                        terpilih.getJenisKendaraan() + " — " + terpilih.getPlatNomor(),
                        terpilih.getDetailLengkap());
            }
        }
    }

    // =========================================================================
    // [Pertemuan 14: TextInputDialog, ChoiceDialog, & Custom Exception Handling]
    // =========================================================================
    @FXML
    private void handleCariCepatDialog() {
        Optional<String> inputPlat = DialogHelper.tampilkanInputTeks(
                "Cari Cepat Kendaraan",
                "Masukkan Plat Nomor Kendaraan",
                "Plat Nomor:", "");

        if (inputPlat.isEmpty() || inputPlat.get().trim().isEmpty()) {
            return;
        }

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
        int idx = lvKendaraan.getSelectionModel().getSelectedIndex();
        if (idx < 0 || kendaraanTertampil == null || idx >= kendaraanTertampil.size()) {
            DialogHelper.tampilkanPeringatan(
                    "Pilih Data", "Belum Ada Kendaraan Dipilih",
                    "Silakan pilih kendaraan pada daftar terlebih dahulu.");
            return;
        }

        Kendaraan terpilih = kendaraanTertampil.get(idx);
        List<String> opsiStatus = Arrays.asList("Menunggu", "Dikerjakan", "Selesai");
        Optional<String> pilihan = DialogHelper.tampilkanPilihan(
                "Ubah Status Servis",
                "Kendaraan: " + terpilih.getPlatNomor(),
                "Pilih status baru:",
                terpilih.getStatusServis(),
                opsiStatus);

        pilihan.ifPresent(statusBaru -> {
            terpilih.setStatusServis(statusBaru);
            segarkanSemuaTampilan();
            setStatusBar("Status kendaraan " + terpilih.getPlatNomor() + " diubah menjadi " + statusBaru + ".");
        });
    }

    @FXML
    private void handleHapusKendaraan() {
        int idx = lvKendaraan.getSelectionModel().getSelectedIndex();
        if (idx < 0 || kendaraanTertampil == null || idx >= kendaraanTertampil.size()) {
            DialogHelper.tampilkanPeringatan(
                    "Pilih Data", "Belum Ada Kendaraan Dipilih",
                    "Pilih kendaraan yang ingin dihapus terlebih dahulu.");
            return;
        }

        Kendaraan terpilih = kendaraanTertampil.get(idx);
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

    // =========================================================================
    // [Pertemuan 14: Tab 2 Pelanggan — Validasi Regex Email & Cek Duplikasi]
    // =========================================================================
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

    // =========================================================================
    // [Pertemuan 10, 11, 14: Tab 3 Transaksi Servis & Log File Teks]
    // =========================================================================
    @FXML
    private void handleProsesServis() {
        int idxPelanggan = cbPilihPelanggan.getSelectionModel().getSelectedIndex();
        int idxKendaraan = cbPilihKendaraan.getSelectionModel().getSelectedIndex();

        if (idxPelanggan < 0 || idxKendaraan < 0) {
            DialogHelper.tampilkanPeringatan(
                    "Data Belum Dipilih", "Pilih Pelanggan dan Kendaraan",
                    "Silakan pilih pelanggan serta kendaraan yang akan diservis.");
            return;
        }

        try {
            Pelanggan pelanggan = bengkel.getDaftarPelanggan().get(idxPelanggan);
            Kendaraan kendaraan = bengkel.getKendaraan(idxKendaraan);
            String struk = TransaksiServis.prosesTransaksi(pelanggan, kendaraan);

            segarkanSemuaTampilan();
            DialogHelper.tampilkanInfo("Transaksi Berhasil", "Struk Servis AutoCare", struk);
        } catch (NullPointerException | IndexOutOfBoundsException e) {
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

    // =========================================================================
    // [Pertemuan 11 & 13: Simpan/Muat Serialisasi & Logout ke Scene 1]
    // =========================================================================
    @FXML
    private void handleSimpanData() {
        String hasil = bengkel.simpanDataKeFile();
        setStatusBar(hasil);
        DialogHelper.tampilkanInfo("Simpan Data", "Status Penyimpanan", hasil);
    }

    @FXML
    private void handleMuatData() {
        String hasil = bengkel.muatDataDariFile();
        segarkanSemuaTampilan();
        setStatusBar(hasil);
        DialogHelper.tampilkanInfo("Muat Data", "Status Pemuatan", hasil);
    }

    @FXML
    private void handleLogout() {
        boolean yakin = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout",
                "Kembali ke halaman login?",
                "Data akan disimpan otomatis sebelum kembali ke Scene Login.");
        if (yakin && aksiLogout != null) {
            bengkel.simpanDataKeFile();
            aksiLogout.run();
        }
    }

    // --- Helper Internal Pembaruan Tampilan ---

    private void segarkanSemuaTampilan() {
        segarkanDaftarKendaraan(txtCariKendaraan.getText());
        segarkanDaftarPelanggan();
        segarkanComboTransaksi();
        taLogServis.setText(bengkel.bacaLogServis());
        lblTotalStatistik.setText(
                "Kendaraan: " + bengkel.getJumlahKendaraan()
                        + " (Total dibuat: " + Kendaraan.getTotalKendaraanDibuat() + ")"
                        + " | Pelanggan: " + bengkel.getJumlahPelanggan());
    }

    private void segarkanDaftarKendaraan(String kataKunci) {
        lvKendaraan.getItems().clear();
        kendaraanTertampil = bengkel.cariKendaraan(kataKunci, true);
        for (Kendaraan k : kendaraanTertampil) {
            lvKendaraan.getItems().add(k.getInfoTeks());
        }
    }

    private void segarkanDaftarPelanggan() {
        lvPelanggan.getItems().clear();
        for (Pelanggan p : bengkel.getDaftarPelanggan()) {
            lvPelanggan.getItems().add(p.getInfoTeks());
        }
    }

    private void segarkanComboTransaksi() {
        cbPilihPelanggan.getItems().clear();
        for (Pelanggan p : bengkel.getDaftarPelanggan()) {
            cbPilihPelanggan.getItems().add(p.getIdKtp() + " - " + p.getNama());
        }

        cbPilihKendaraan.getItems().clear();
        for (Kendaraan k : bengkel.getDaftarKendaraan()) {
            cbPilihKendaraan.getItems().add(k.getPlatNomor() + " (" + k.getJenisKendaraan() + " - " + k.getPemilik() + ")");
        }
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
