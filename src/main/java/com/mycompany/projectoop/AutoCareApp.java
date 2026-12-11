package com.mycompany.projectoop;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * =========================================================================
 * [Pertemuan 13 & 14: JavaFX Application — Stage, Multi-Scene, & FXMLLoader]
 * =========================================================================
 * - Scene 1 (Login Petugas): Dibangun secara Java Programmatic (Pertemuan 13).
 * - Scene 2 (Dashboard Utama): Dimuat dari DashboardView.fxml (Pertemuan 14).
 */
public class AutoCareApp extends Application {

    private static final String USERNAME_VALID = "admin";
    private static final String PASSWORD_VALID = "autocare123";

    private Stage primaryStage;
    private Bengkel bengkel;
    private String statusMuatAwal;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        // =====================================================================
        // [Pertemuan 13: Integrasi GUI dengan Model & Data Projek Sebelumnya]
        // =====================================================================
        this.bengkel = new Bengkel("AutoCare Service Studio");
        this.statusMuatAwal = this.bengkel.muatDataDariFile();

        // =====================================================================
        // [Pertemuan 13 & 14: Pengaturan Stage & WindowEvent (setOnCloseRequest)]
        // =====================================================================
        this.primaryStage.setMinWidth(420);
        this.primaryStage.setMinHeight(320);
        this.primaryStage.setOnCloseRequest(event -> {
            boolean yakinKeluar = DialogHelper.tampilkanKonfirmasi(
                    "Konfirmasi Keluar",
                    "Simpan data dan tutup AutoCare?",
                    "Seluruh data kendaraan dan pelanggan akan disimpan otomatis ke file.");
            if (yakinKeluar) {
                this.bengkel.simpanDataKeFile();
            } else {
                // [Pertemuan 14] Menggunakan event.consume() untuk membatalkan penutupan jendela
                event.consume();
            }
        });

        tampilkanSceneLogin();
        this.primaryStage.show();
    }

    // =========================================================================
    // [Pertemuan 13: Scene 1 — Halaman Login (VBox, GridPane, HBox, Controls, Event)]
    // =========================================================================
    public void tampilkanSceneLogin() {
        Label lblJudul = new Label("AUTOCARE SERVICE STUDIO");
        lblJudul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1f3c88;");

        Label lblSubjudul = new Label("Login Petugas Bengkel (" + this.bengkel.getInfoFasilitas() + ")");
        lblSubjudul.setStyle("-fx-font-size: 11px; -fx-text-fill: #555555;");

        // --- [Pertemuan 13: Layout GridPane & Controls (Label, TextField, PasswordField)] ---
        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        TextField txtUsername = new TextField();
        txtUsername.setPromptText("admin");
        txtUsername.setPrefWidth(210);

        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("autocare123");
        txtPassword.setPrefWidth(210);

        gridForm.add(new Label("Username:"), 0, 0);
        gridForm.add(txtUsername, 1, 0);
        gridForm.add(new Label("Password:"), 0, 1);
        gridForm.add(txtPassword, 1, 1);

        Label lblPesanLogin = new Label("Gunakan admin / autocare123 (ESC untuk reset)");
        lblPesanLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");

        // --- [Pertemuan 13: Layout HBox & Button] ---
        Button btnMasuk = new Button("Masuk");
        String gayaNormal = "-fx-background-color: #1f3c88; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 6 18;";
        String gayaHover = "-fx-background-color: #2f55b8; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 6 18;";
        btnMasuk.setStyle(gayaNormal);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-padding: 6 14;");

        HBox boxTombol = new HBox(10, btnMasuk, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        // --- [Pertemuan 13: Event Dasar — ActionEvent, MouseEvent (Hover), KeyEvent (ESC)] ---
        Runnable prosesLogin = () -> {
            String user = txtUsername.getText().trim();
            String pass = txtPassword.getText().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                lblPesanLogin.setText("Username dan password tidak boleh kosong!");
                lblPesanLogin.setStyle("-fx-text-fill: #c0392b; -fx-font-weight: bold;");
                DialogHelper.tampilkanPeringatan(
                        "Validasi Login", "Input Belum Lengkap",
                        "Silakan isi username dan password terlebih dahulu.");
                return;
            }

            if (USERNAME_VALID.equals(user) && PASSWORD_VALID.equals(pass)) {
                tampilkanSceneDashboard(user);
            } else {
                lblPesanLogin.setText("Username atau password salah!");
                lblPesanLogin.setStyle("-fx-text-fill: #c0392b; -fx-font-weight: bold;");
                DialogHelper.tampilkanError(
                        "Login Gagal", "Kredensial Tidak Cocok",
                        "Periksa kembali username (admin) dan password (autocare123).");
            }
        };

        // ActionEvent pada tombol Masuk & tekan Enter di PasswordField
        btnMasuk.setOnAction(event -> prosesLogin.run());
        txtPassword.setOnAction(event -> prosesLogin.run());

        btnReset.setOnAction(event -> {
            txtUsername.clear();
            txtPassword.clear();
            lblPesanLogin.setText("Form login dibersihkan.");
            lblPesanLogin.setStyle("-fx-text-fill: #555555;");
            txtUsername.requestFocus();
        });

        // MouseEvent: efek hover pada tombol Masuk
        btnMasuk.setOnMouseEntered(event -> btnMasuk.setStyle(gayaHover));
        btnMasuk.setOnMouseExited(event -> btnMasuk.setStyle(gayaNormal));

        // --- [Pertemuan 13: Layout VBox sebagai root Scene Login] ---
        VBox rootLogin = new VBox(14, lblJudul, lblSubjudul, gridForm, boxTombol, lblPesanLogin);
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setPadding(new Insets(24));
        rootLogin.setStyle("-fx-background-color: #f4f6fa;");

        Scene sceneLogin = new Scene(rootLogin, 440, 320);

        // KeyEvent: shortcut ESC untuk membersihkan form login
        sceneLogin.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                btnReset.fire();
            }
        });

        // Pengaturan properti Stage untuk Scene 1
        this.primaryStage.setTitle("AutoCare Service Studio — Login Petugas");
        this.primaryStage.setResizable(false);
        this.primaryStage.setScene(sceneLogin);
        this.primaryStage.centerOnScreen();
    }

    // =========================================================================
    // [Pertemuan 13 & 14: Perpindahan ke Scene 2 — Dashboard Utama (FXMLLoader)]
    // =========================================================================
    private void tampilkanSceneDashboard(String namaPetugas) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/mycompany/projectoop/DashboardView.fxml"));
            Parent rootDashboard = loader.load();

            DashboardController controller = loader.getController();
            controller.setKonteksAplikasi(this.bengkel, namaPetugas, this.statusMuatAwal, this::tampilkanSceneLogin);

            Scene sceneDashboard = new Scene(rootDashboard, 960, 640);
            this.primaryStage.setTitle("AutoCare Service Studio — Dashboard Utama (" + namaPetugas + ")");
            this.primaryStage.setMinWidth(820);
            this.primaryStage.setMinHeight(560);
            this.primaryStage.setResizable(true);
            this.primaryStage.setScene(sceneDashboard);
            this.primaryStage.centerOnScreen();
        } catch (IOException e) {
            // [Pertemuan 14] Error handling pemuatan FXML agar aplikasi tidak crash
            DialogHelper.tampilkanError(
                    "Gagal Memuat Tampilan",
                    "File DashboardView.fxml tidak dapat dimuat.",
                    "Detail error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
