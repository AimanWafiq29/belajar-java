package miniKasir.src.main.java.com.belajar.minikasir.service;

import java.util.ArrayList;
import java.util.List;

import miniKasir.src.main.java.com.belajar.minikasir.model.Produk;

public class Transaksi implements BisaDibayar, BisaDiskon {

    private List<Produk> daftarProduks = new ArrayList<>();

    public void tambahProduk(Produk produk) {
        daftarProduks.add(produk);
    }

    @Override
    public double hitungDiskon() {
        double diskon = 0;

        if (hitungTotalBayar() > 5000) {
            diskon = 0.1;
        }

        return diskon;
    }

    @Override
    public double hitungTotalBayar() {
        double total = 0;
        for (Produk produk : daftarProduks) {
            total += produk.getHarga();
        }
        return total;
    }

    @Override
    public void cetakStruk() {
        System.out.println("=== STRUK ===");
        for (Produk produk : daftarProduks) {
            System.out.println(produk.getNama() + " - Rp." + produk.getHarga());
        }
        double diskon = hitungTotalBayar() * hitungDiskon();
        double setelahDiskon = hitungTotalBayar() - diskon;
        System.out.println("Total       : Rp" + hitungTotalBayar());
        System.out.println("Diskon      : Rp" + diskon);
        System.out.println("Total bayar : Rp" + setelahDiskon);
    }
}
