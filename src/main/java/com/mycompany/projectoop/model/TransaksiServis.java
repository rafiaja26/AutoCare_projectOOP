package com.mycompany.projectoop.model;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * [Pertemuan 7: Interface — pengecekan instanceof]
 * [Pertemuan 10: Association — relasi sementara antara Pelanggan dan Kendaraan]
 * [Pertemuan 11: File I/O — Menulis file teks log_servis.txt dengan FileWriter]
 * [Pertemuan 15: MVC — Lapisan Model, Dokumentasi Javadoc]
 * Memproses transaksi servis kendaraan untuk seorang pelanggan dan mencatat log servis.
 *
 * @author AutoCare Team
 * @version 2.0
 */
public class TransaksiServis {
    public static final String FILE_LOG = "log_servis.txt";
    private static final DateTimeFormatter FORMAT_WAKTU = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /**
     * [Pertemuan 4: static method]
     * [Pertemuan 6: Runtime Polymorphism — memanggil method polimorfik Kendaraan]
     * [Pertemuan 10: Association — menghubungkan objek Pelanggan dan Kendaraan]
     * Memproses transaksi servis, mengubah status kendaraan menjadi "Dikerjakan",
     * mencatat log ke file teks, dan mengembalikan struk transaksi.
     *
     * @param pelanggan objek pelanggan pemilik transaksi
     * @param kendaraan objek kendaraan yang diservis
     * @return teks struk transaksi servis siap tampil
     * @throws IllegalArgumentException jika pelanggan atau kendaraan bernilai null
     */
    public static String prosesTransaksi(Pelanggan pelanggan, Kendaraan kendaraan) {
        if (pelanggan == null || kendaraan == null) {
            throw new IllegalArgumentException("Pelanggan dan kendaraan tidak boleh null!");
        }

        StringBuilder struk = new StringBuilder();
        struk.append("===== STRUK TRANSAKSI SERVIS AUTOCARE =====\n");
        struk.append("Waktu     : ").append(LocalDateTime.now().format(FORMAT_WAKTU)).append("\n");
        struk.append("Pelanggan : ").append(pelanggan.getNama())
             .append(" (").append(pelanggan.getIdKtp()).append(")\n");
        struk.append("Kendaraan : ").append(kendaraan.getInfoTeks()).append("\n");
        struk.append("Layanan   : ").append(kendaraan.getDeskripsiLayanan()).append("\n");
        struk.append("Biaya     : Rp ")
             .append(String.format("%,d", kendaraan.hitungEstimasiBiayaServis())).append("\n");

        // [Pertemuan 7: Pengecekan instanceof untuk Interface DapatDicuci & DapatGaransi]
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

    /**
     * [Pertemuan 9: Exception handling — try-catch-finally]
     * [Pertemuan 11: File I/O — Menulis file teks mode append dengan FileWriter]
     */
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
