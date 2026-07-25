package tahap2oop;

import java.util.ArrayList;
import java.util.List;

public class Lesson8 {
    public static void main(String[] args) {

        Produk produk1 = new Produk("PC Fritzy Rosmerian", 60000, 15, "Photo card");
        Produk produk2 = new Produk("PC Nayla Suji", 50000, 24, "Photo card");
        Produk produk3 = new Produk("PC Oline Manuel", 80000, 5, "Photo card");

        List<Produk> listProduk = new ArrayList<Produk>();

        listProduk.add(produk1);
        listProduk.add(produk2);
        listProduk.add(produk3);

        for (Produk produk : listProduk) {
            produk.tampilkanInfo();
        }

    }
}