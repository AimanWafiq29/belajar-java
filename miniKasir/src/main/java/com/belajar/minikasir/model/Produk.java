package miniKasir.src.main.java.com.belajar.minikasir.model;

public class Produk {

    private String nama;
    private double harga;
    private int stok;
    private String kategori;

    // public Produk() {
    // }

    public Produk(String nama, double harga, int stok, String kategori) {
        this.nama = nama;
        setHarga(harga);
        setStok(stok);
        this.kategori = kategori;
    }

    public String getNama() {
        return this.nama;
    }

    public double getHarga() {
        return this.harga;
    }

    public int getStok() {
        return this.stok;
    }

    public String getKategori() {
        return this.kategori;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(double harga) {
        if (harga < 0) {
            throw new IllegalArgumentException("harga tidak boleh negatif!");
        }
        this.harga = harga;
    }

    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif!");
        }
        this.stok = stok;
    }

    public void setKategori(String kategori) {
        if (kategori.isBlank()) {
            throw new IllegalArgumentException("Kategori tidak boleh kosong!");
        }
        this.kategori = kategori;
    }

    public void tampilkanInfo() {
        System.out
                .println(this.nama + " - Rp." + this.harga + " - stok: " + this.stok + " - kategori: " + this.kategori);
    }
}
