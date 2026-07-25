package tahap3io;

import miniKasir.src.main.java.com.belajar.minikasir.service.ProdukFileRepository;

public class Lesson14b {
    public static void main(String[] args) {
        ProdukFileRepository repo = new ProdukFileRepository("produk-repo.txt");
        repo.simpan("PC Fritzy Rosmerian", 6000, 60);
        repo.simpan("PC Hilary Abigail", 100000, 25);

        System.out.println("Semua produk tersimpan:");
        for (String baris : repo.semuaProduk()) {
            System.out.println(baris);
        }
    }
}
