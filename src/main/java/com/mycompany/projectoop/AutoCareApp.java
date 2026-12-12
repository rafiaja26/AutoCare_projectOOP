package com.mycompany.projectoop;

import com.mycompany.projectoop.controller.DashboardController;
import com.mycompany.projectoop.controller.DialogHelper;
import com.mycompany.projectoop.model.Bengkel;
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
 * [Pertemuan 13: Pengenalan JavaFX — Stage, Scene, Layout, Controls, dan Event Dasar]
 * [Pertemuan 14: FXMLLoader, WindowEvent (setOnCloseRequest), Alert/Dialog]
 * [Pertemuan 15: Implementasi MVC pada JavaFX — Bootstrapper & Dependency Injection Wiring, Dokumentasi Javadoc]
 * Titik masuk utama JavaFX yang menghubungkan Model ({@link Bengkel}), View ({@code DashboardView.fxml}),
 * dan Controller ({@link DashboardController}).
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class AutoCareApp extends Application {

    // [Pertemuan 15: Introduce Constant untuk kredensial login]
    private static final String USERNAME_VALID = "admin";
    private static final String PASSWORD_VALID = "autocare123";
    private static final String PATH_DASHBOARD_FXML = "/com/mycompany/projectoop/view/DashboardView.fxml";

    private Stage primaryStage;
    private Bengkel bengkel;
    private String statusMuatAwal;

    /**
     * [Pertemuan 13: Siklus hidup JavaFX Application.start(Stage)]
     * [Pertemuan 15: Tahap bootstrapping MVC — inisialisasi Model & pemuatan file persisten]
     *
     * @param stage jendela utama JavaFX
     */
    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        // [Pertemuan 11 & 15: Inisialisasi Model Bengkel dan Deserialization data persisten]
        this.bengkel = new Bengkel("AutoCare Service Studio");
        try {
            this.statusMuatAwal = this.bengkel.muatDataDariFile();
        } catch (IOException | ClassNotFoundException e) {
            this.statusMuatAwal = "Peringatan: gagal memuat file data (" + e.getMessage() + ").";
            DialogHelper.tampilkanError(
                    "Error Pemuatan Data",
                    "Gagal Membaca File Data Awal",
                    e.getMessage());
        }

        // [Pertemuan 13 & 14: Pengaturan Stage & WindowEvent setOnCloseRequest + event.consume()]
        this.primaryStage.setOnCloseRequest(event -> {
            boolean yakinKeluar = DialogHelper.tampilkanKonfirmasi(
                    "Konfirmasi Keluar",
                    "Simpan data dan tutup AutoCare?",
                    "Seluruh data kendaraan dan pelanggan akan disimpan otomatis ke file.");
            if (yakinKeluar) {
                try {
                    this.bengkel.simpanDataKeFile();
                } catch (IOException e) {
                    DialogHelper.tampilkanError(
                            "Error File I/O", "Gagal Menyimpan Data Saat Keluar", e.getMessage());
                }
            } else {
                event.consume();
            }
        });

        tampilkanSceneLogin();
        this.primaryStage.show();
    }

    /**
     * [Pertemuan 13: Scene 1 — Halaman Login Programmatic (VBox, GridPane, HBox, Controls, Event Dasar)]
     * Menampilkan halaman login petugas sekaligus mereset ukuran minimum jendela Stage.
     */
    public void tampilkanSceneLogin() {
        Label lblJudul = new Label("AUTOCARE SERVICE STUDIO");
        lblJudul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1f3c88;");

        Label lblSubjudul = new Label("Login Petugas Bengkel (" + this.bengkel.getInfoFasilitas() + ")");
        lblSubjudul.setStyle("-fx-font-size: 11px; -fx-text-fill: #555555;");

        // [Pertemuan 13: Layout GridPane & Controls Label, TextField, PasswordField]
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

        // [Pertemuan 13: Layout HBox & Button]
        Button btnMasuk = new Button("Masuk");
        String gayaNormal = "-fx-background-color: #1f3c88; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 6 18;";
        String gayaHover = "-fx-background-color: #2f55b8; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 6 18;";
        btnMasuk.setStyle(gayaNormal);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-padding: 6 14;");

        HBox boxTombol = new HBox(10, btnMasuk, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        // [Pertemuan 13 & 14: Event Dasar (ActionEvent, MouseEvent, KeyEvent) & Validasi Login]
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

        btnMasuk.setOnAction(event -> prosesLogin.run());
        txtPassword.setOnAction(event -> prosesLogin.run());

        btnReset.setOnAction(event -> {
            txtUsername.clear();
            txtPassword.clear();
            lblPesanLogin.setText("Form login dibersihkan.");
            lblPesanLogin.setStyle("-fx-text-fill: #555555;");
            txtUsername.requestFocus();
        });

        // [Pertemuan 13: MouseEvent hover pada tombol Masuk]
        btnMasuk.setOnMouseEntered(event -> btnMasuk.setStyle(gayaHover));
        btnMasuk.setOnMouseExited(event -> btnMasuk.setStyle(gayaNormal));

        VBox rootLogin = new VBox(14, lblJudul, lblSubjudul, gridForm, boxTombol, lblPesanLogin);
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setPadding(new Insets(24));
        rootLogin.setStyle("-fx-background-color: #f4f6fa;");

        Scene sceneLogin = new Scene(rootLogin, 440, 320);

        // [Pertemuan 13: KeyEvent shortcut ESC untuk reset form login]
        sceneLogin.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                btnReset.fire();
            }
        });

        // [Pertemuan 13: Pengaturan & reset properti Stage agar ukuran jendela proporsional setelah logout]
        this.primaryStage.setTitle("AutoCare Service Studio — Login Petugas");
        this.primaryStage.setMinWidth(420);
        this.primaryStage.setMinHeight(320);
        this.primaryStage.setResizable(false);
        this.primaryStage.setScene(sceneLogin);
        this.primaryStage.sizeToScene();
        this.primaryStage.centerOnScreen();
    }

    /**
     * [Pertemuan 14 & 15: Memuat View FXML dengan FXMLLoader & menyuntikkan Model ke Controller (Wiring MVC)]
     */
    private void tampilkanSceneDashboard(String namaPetugas) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_DASHBOARD_FXML));
            Parent rootDashboard = loader.load();

            // [Pertemuan 15: FXMLLoader.getController() + Dependency Injection Model]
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
            DialogHelper.tampilkanError(
                    "Gagal Memuat Tampilan",
                    "File DashboardView.fxml tidak dapat dimuat.",
                    "Detail error: " + e.getMessage());
        }
    }

    /**
     * [Pertemuan 2: Struktur dasar Java — main method]
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        launch(args);
    }
}
