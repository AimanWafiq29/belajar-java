package miniKasir.src.main.java.com.belajar.minikasir.model;

public class ProdukElektronik extends Produk {

    private int garansiBulan;

    public ProdukElektronik(String nama, int harga, int stok, String kategori, int garansiBulan) {
        super(nama, harga, stok, kategori);
        this.garansiBulan = garansiBulan;
    }

    public int getGaransiBulan() {
        return this.garansiBulan;
    }

    public void infoGaransi() {
        System.out.println(getNama() + " lama garanasi: " + garansiBulan + " bulan");
    }

}