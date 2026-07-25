package miniKasir.src.main.java.com.belajar;

import miniKasir.src.main.java.com.belajar.minikasir.exception.StokHabisException;
import miniKasir.src.main.java.com.belajar.minikasir.model.ProdukMakanan;
import miniKasir.src.main.java.com.belajar.minikasir.service.ProdukFileRepository;
import miniKasir.src.main.java.com.belajar.minikasir.service.Transaksi;

public class Main {
    public static void main(String[] args) {
        // Contoh pakai model
        ProdukMakanan bihun = new ProdukMakanan("Bihunku Goreng", 3500, 50, "Makanan", "2026-12-31");
        bihun.tampilkanInfo();

        // Contoh pakai Transaksi (interface BisaDibayar + BisaDiskon)
        Transaksi transaksi = new Transaksi();
        transaksi.tambahProduk(bihun);
        transaksi.cetakStruk();

        // Contoh pakai exception
        try {
            beliBarang(0, 8);
        } catch (StokHabisException e) {
            System.out.println("Gagal: " + e.getMessage());
        }

        // Contoh pakai file repository
        ProdukFileRepository repo = new ProdukFileRepository("mini-kasir-data.txt");
        repo.simpan("Kopi Sachet", 1500, 60);
        for (String baris : repo.semuaProduk()) {
            System.out.println(baris);
        }
    }

    static void beliBarang(int stok, int jumlah) throws StokHabisException {
        if (jumlah > stok) {
            throw new StokHabisException("Stok tidak cukup!");
        }
        System.out.println("Berhasil beli " + jumlah);
    }
}
