package tahap3io;

import java.util.HashMap;
import java.util.Map;

public class Lesson13 {

    public static void main(String[] args) {

        Map<String, Double> hargaProduk = new HashMap<>();
        hargaProduk.put("PC Fritzy Rosmerian", 70000.0);
        hargaProduk.put("PC Hilary Abigail", 90000.0);
        hargaProduk.put("PC Oline Manuel", 80000.0);

        double harga = hargaProduk.get("PC Fritzy Rosmerian");
        System.out.println("Harga PC Fritzy Rosmerian: " + harga);

        if (hargaProduk.containsKey("PC Catherine Vallencia")) {
            System.out.println("Ada PC Catherine Vallencia");
        } else {
            System.out.println("PC Catherine Vallencia tidak ditemukan di daftar");
        }

        // Loop semua isi Map
        System.out.println("\n=== Semua Produk ===");
        for (Map.Entry<String, Double> entry : hargaProduk.entrySet()) {
            System.out.println(entry.getKey() + " -> Rp." + entry.getValue());
        }

        hargaProduk.put("PC Fritzy Rosmerian", 80000.0);
        System.out.println("\nPC Fritzy Rosmerian setelah update: " + hargaProduk.get("PC Fritzy Rosmerian"));

        hargaProduk.remove("PC Oline Manuel");
        System.out.println("Ukuran setelah hapus PC Oline Manuel: " + hargaProduk.size());

        Map<String, Integer> stokProduk = new HashMap<>();

        stokProduk.put("PC Fritzy Rosmerian", 15);
        stokProduk.put("PC Hilary Abigail", 9);
        stokProduk.put("PC Oline Manuel", 8);
        stokProduk.put("PC Adelyne Wijaya", 8);

        // Loop semua isi Map
        System.out.println("\n=== Semua Produk ===");
        for (Map.Entry<String, Integer> entry : stokProduk.entrySet()) {
            if (entry.getValue() < 10) {
                System.out.println(entry.getKey() + " -> stok: " + entry.getValue());
            }
        }

    }
}
