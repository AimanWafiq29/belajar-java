package tahap2oop;

import miniKasir.src.main.java.com.belajar.minikasir.service.BisaDibayar;

/**
 * Lesson12
 */
public class Lesson12 {
    public static void main(String[] args) {

        Transaksi transaksi = new Transaksi();
        transaksi.tambahProduk(new Produk("PC Fritzy Rosmerian", 70000, 33, "Photocard"));
        transaksi.tambahProduk(new Produk("PC Hilary Abigail", 90000, 6, "Photocard"));
        transaksi.cetakStruk();

        BisaDibayar sesuatuYangBisaDibayar = transaksi;
        System.out.println("Total lewat interface: " + sesuatuYangBisaDibayar.hitungTotalBayar());

    }
}