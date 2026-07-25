package miniKasir.src.main.java.com.belajar.minikasir.model;

public class ProdukMakanan extends Produk {

    private String tanggalKadaluarsa;

    public ProdukMakanan(String nama, double harga, int stok, String kategori, String tanggalKadaluarsa) {
        super(nama, harga, stok, kategori);
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }

    public String getTanggalKadaluarsa() {
        return tanggalKadaluarsa;
    }

    public void cekKadaluarsa() {
        System.out.println(getNama() + " kadaluarsa pada: " + tanggalKadaluarsa);
    }
}
