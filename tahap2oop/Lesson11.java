package tahap2oop;

public class Lesson11 {
    public static void main(String[] args) {

        Produk produkBiasa = new Produk("PC Fritzy Rosmerian", 80000, 20, "Photocard");

        ProdukMakanan bihunku = new ProdukMakanan("Bihunku Goreng", 35000, 36, "Makanan", "2026-12-31");

        bihunku.tampilkanInfo();

        bihunku.cekKadaluarsa();

        System.out.println("Harga Bihunku: " + bihunku.getHarga());

        ProdukElektronik axio = new ProdukElektronik("Axio Laptop", 4500000, 12, "Elektronik", 13);

        axio.infoGaransi();

    }
}
