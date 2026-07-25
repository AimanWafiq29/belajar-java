package tahap3io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Lesson14 {

    public static void main(String[] args) {
        // ===== MENULIS ke file =====
        String namaFile = "data-produk.txt";

        try (FileWriter writer = new FileWriter(namaFile)) {
            writer.write("PC Hilary Abigail,80000,1\n");
            writer.write("PC Fritzy Rosmerian,50000,4\n");
            writer.write("PC Adeline Wijaya,80000,6\n");
            writer.write("PC Abigail Rachel,60000,5\n");
            writer.write("PC Jacqueline Immanuela,40000,1\n");

            System.out.println("Berhasil menulis ke " + namaFile);
        } catch (IOException e) {
            System.out.println("Gagal menulis file: " + e.getMessage());
        }

        // ===== MEMBACA dari file =====
        System.out.println("\n=== Isi file ===");

        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {

            String baris;
            double totalNilai = 0;

            while ((baris = reader.readLine()) != null) {
                // Pecah tiap baris berdasarkan koma
                String[] bagian = baris.split(",");
                String nama = bagian[0];
                double harga = Double.parseDouble(bagian[1]);
                int stok = Integer.parseInt(bagian[2]);

                System.out.println("Nama: " + nama + ", Harga: " + harga + ", Stok: " + stok);

                totalNilai += harga * stok;

            }

            System.out.println("total nilai produk: " + totalNilai);

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }
}