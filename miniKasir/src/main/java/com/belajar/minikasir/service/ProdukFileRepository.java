package miniKasir.src.main.java.com.belajar.minikasir.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProdukFileRepository {

    private String namaFile;

    public ProdukFileRepository(String namaFile) {
        this.namaFile = namaFile;
    }

    public void simpan(String nama, double harga, int stok) {
        String baruDitulis = nama + "," + harga + "," + stok;

        boolean sudahAda = false;
        for (String baris : semuaProduk()) {
            if (baris.equals(baruDitulis)) {
                sudahAda = true;
                break; // sudah ketemu, nggak perlu cek baris lain lagi
            }
        }

        if (sudahAda) {
            System.out.println("Produk sudah ada, tidak disimpan lagi.");
            return; // keluar dari method, jangan lanjut nulis
        }

        try (FileWriter writer = new FileWriter(namaFile, true)) {
            writer.write(baruDitulis + "\n");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan: " + e.getMessage());
        }
    }

    public List<String> semuaProduk() {
        List<String> hasil = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                hasil.add(baris);
            }
        } catch (Exception e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }
        return hasil;
    }
}
