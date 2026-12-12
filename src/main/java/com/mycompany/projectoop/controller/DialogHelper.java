package com.mycompany.projectoop.controller;

import java.util.List;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;

/**
 * [Pertemuan 14: Alert & Dialog Reusable dengan Optional]
 * [Pertemuan 15: Refactoring — Extract Method (DRY) & Dokumentasi Javadoc]
 * Utilitas bersama untuk menampilkan 4 variasi Alert (INFORMATION, WARNING,
 * ERROR, CONFIRMATION) serta 2 Dialog interaktif (TextInputDialog & ChoiceDialog).
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class DialogHelper {

    // [Pertemuan 15: Refactoring — Extract Method untuk menghilangkan Duplicated Code Alert]
    private static Alert buatAlert(AlertType tipe, String judul, String header, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(pesan);
        return alert;
    }

    /**
     * [Pertemuan 14: Alert INFORMATION]
     * Menampilkan dialog informasi kepada pengguna.
     *
     * @param judul  judul jendela dialog
     * @param header judul singkat di bagian atas dialog
     * @param pesan  isi pesan informasi
     */
    public static void tampilkanInfo(String judul, String header, String pesan) {
        buatAlert(AlertType.INFORMATION, judul, header, pesan).showAndWait();
    }

    /**
     * [Pertemuan 14: Alert WARNING]
     * Menampilkan dialog peringatan validasi input kepada pengguna.
     *
     * @param judul  judul jendela dialog
     * @param header judul singkat di bagian atas dialog
     * @param pesan  isi pesan peringatan
     */
    public static void tampilkanPeringatan(String judul, String header, String pesan) {
        buatAlert(AlertType.WARNING, judul, header, pesan).showAndWait();
    }

    /**
     * [Pertemuan 14: Alert ERROR]
     * Menampilkan dialog kesalahan sistem atau kegagalan konversi/File I/O.
     *
     * @param judul  judul jendela dialog
     * @param header judul singkat di bagian atas dialog
     * @param pesan  detail pesan kesalahan
     */
    public static void tampilkanError(String judul, String header, String pesan) {
        buatAlert(AlertType.ERROR, judul, header, pesan).showAndWait();
    }

    /**
     * [Pertemuan 14: Alert CONFIRMATION menggunakan Optional&lt;ButtonType&gt;]
     * Menampilkan dialog konfirmasi OK/Cancel.
     *
     * @param judul  judul jendela dialog
     * @param header judul singkat konfirmasi
     * @param pesan  isi pertanyaan konfirmasi
     * @return {@code true} jika pengguna menekan tombol OK
     */
    public static boolean tampilkanKonfirmasi(String judul, String header, String pesan) {
        Optional<ButtonType> hasil = buatAlert(AlertType.CONFIRMATION, judul, header, pesan).showAndWait();
        return hasil.isPresent() && hasil.get() == ButtonType.OK;
    }

    /**
     * [Pertemuan 14: TextInputDialog menggunakan Optional&lt;String&gt;]
     * Menampilkan dialog masukan teks satu baris.
     *
     * @param judul        judul jendela dialog
     * @param header       judul singkat dialog
     * @param labelPrompt  label di samping kotak teks
     * @param nilaiDefault teks bawaan pada kotak input
     * @return {@link Optional} berisi teks masukan pengguna jika menekan OK
     */
    public static Optional<String> tampilkanInputTeks(
            String judul, String header, String labelPrompt, String nilaiDefault) {
        TextInputDialog dialog = new TextInputDialog(nilaiDefault);
        dialog.setTitle(judul);
        dialog.setHeaderText(header);
        dialog.setContentText(labelPrompt);
        return dialog.showAndWait();
    }

    /**
     * [Pertemuan 14: ChoiceDialog&lt;String&gt; menggunakan Optional&lt;String&gt;]
     * Menampilkan dialog pilihan dropdown.
     *
     * @param judul          judul jendela dialog
     * @param header         judul singkat dialog
     * @param labelPrompt    label di samping pilihan
     * @param pilihanDefault nilai yang terpilih secara awal
     * @param daftarPilihan  daftar opsi yang ditampilkan
     * @return {@link Optional} berisi opsi yang dipilih pengguna
     */
    public static Optional<String> tampilkanPilihan(
            String judul, String header, String labelPrompt,
            String pilihanDefault, List<String> daftarPilihan) {
        ChoiceDialog<String> dialog = new ChoiceDialog<>(pilihanDefault, daftarPilihan);
        dialog.setTitle(judul);
        dialog.setHeaderText(header);
        dialog.setContentText(labelPrompt);
        return dialog.showAndWait();
    }
}
