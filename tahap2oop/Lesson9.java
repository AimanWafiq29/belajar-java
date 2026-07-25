package tahap2oop;

public class Lesson9 {
    public static void main(String[] args) {

        Produk produk1 = new Produk("PC Fritzy Rosmerian", 60000, 15, "Photo card");
        produk1.tampilkanInfo();

        produk1.setHarga(80000);
        System.out.println("Harga baru: " + produk1.getHarga());

        try {
            produk1.setStok(-9);
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal: " + e.getMessage());
        }

        try {
            produk1.setKategori("");
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal: " + e.getMessage());
        }

    }
}