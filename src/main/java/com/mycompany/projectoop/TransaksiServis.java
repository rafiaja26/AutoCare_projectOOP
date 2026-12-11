package com.mycompany.projectoop;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * [Pertemuan 7, 10, 11, 14] Class TransaksiServis (Association antara Pelanggan dan Kendaraan).
 * Menggunakan pengecekan instanceof untuk interface DapatDicuci & DapatGaransi,
 * menulis riwayat ke file teks log_servis.txt, dan mengembalikan struk String untuk Alert GUI.
 */
public class TransaksiServis {
    public static final String FILE_LOG = "log_servis.txt";
    private static final DateTimeFormatter FORMAT_WAKTU = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static String prosesTransaksi(Pelanggan pelanggan, Kendaraan kendaraan) {
        StringBuilder struk = new StringBuilder();
        struk.append("===== STRUK TRANSAKSI SERVIS AUTOCARE =====\n");
        struk.append("Waktu     : ").append(LocalDateTime.now().format(FORMAT_WAKTU)).append("\n");
        struk.append("Pelanggan : ").append(pelanggan.getNama())
             .append(" (").append(pelanggan.getIdKtp()).append(")\n");
        struk.append("Kendaraan : ").append(kendaraan.getInfoTeks()).append("\n");
        struk.append("Layanan   : ").append(kendaraan.getDeskripsiLayanan()).append("\n");
        struk.append("Biaya     : Rp ")
             .append(String.format("%,d", kendaraan.hitungEstimasiBiayaServis())).append("\n");

        // [Pertemuan 7] Pengecekan instanceof sebelum memanggil method interface
        if (kendaraan instanceof DapatDicuci) {
            struk.append(((DapatDicuci) kendaraan).prosesCuci()).append("\n");
        }
        if (kendaraan instanceof DapatGaransi) {
            struk.append(((DapatGaransi) kendaraan).klaimGaransi(30)).append("\n");
        }
        struk.append("===========================================");

        kendaraan.setStatusServis("Dikerjakan");
        tulisLogServis(pelanggan, kendaraan);
        return struk.toString();
    }

    // [Pertemuan 9 & 11] Menulis log transaksi ke file teks dengan FileWriter dan try-catch-finally
    private static void tulisLogServis(Pelanggan pelanggan, Kendaraan kendaraan) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(FILE_LOG, true);
            String barisLog = String.format("[%s] Pelanggan: %s (%s) | Plat: %s | %s | Biaya: Rp %,d%n",
                    LocalDateTime.now().format(FORMAT_WAKTU),
                    pelanggan.getNama(),
                    pelanggan.getIdKtp(),
                    kendaraan.getPlatNomor(),
                    kendaraan.getJenisKendaraan(),
                    kendaraan.hitungEstimasiBiayaServis());
            writer.write(barisLog);
        } catch (IOException e) {
            System.out.println("Peringatan: Gagal menulis log transaksi ke file. " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException ignored) {
                    // Abaikan error saat menutup stream
                }
            }
        }
    }
}
