package com.mycompany.projectoop;

import java.util.List;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;

/**
 * =========================================================================
 * [Pertemuan 14: Alert & Dialog Reusable (dengan Optional)]
 * =========================================================================
 * Utilitas bersama untuk menampilkan 4 variasi Alert (INFORMATION, WARNING,
 * ERROR, CONFIRMATION) serta 2 Dialog interaktif (TextInputDialog & ChoiceDialog).
 */
public class DialogHelper {

    // --- [Pertemuan 14: Alert INFORMATION] ---
    public static void tampilkanInfo(String judul, String header, String pesan) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // --- [Pertemuan 14: Alert WARNING] ---
    public static void tampilkanPeringatan(String judul, String header, String pesan) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // --- [Pertemuan 14: Alert ERROR] ---
    public static void tampilkanError(String judul, String header, String pesan) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // --- [Pertemuan 14: Alert CONFIRMATION menggunakan Optional<ButtonType>] ---
    public static boolean tampilkanKonfirmasi(String judul, String header, String pesan) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(pesan);

        Optional<ButtonType> hasil = alert.showAndWait();
        return hasil.isPresent() && hasil.get() == ButtonType.OK;
    }

    // --- [Pertemuan 14: TextInputDialog menggunakan Optional<String>] ---
    public static Optional<String> tampilkanInputTeks(
            String judul, String header, String labelPrompt, String nilaiDefault) {
        TextInputDialog dialog = new TextInputDialog(nilaiDefault);
        dialog.setTitle(judul);
        dialog.setHeaderText(header);
        dialog.setContentText(labelPrompt);
        return dialog.showAndWait();
    }

    // --- [Pertemuan 14: ChoiceDialog<String> menggunakan Optional<String>] ---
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
