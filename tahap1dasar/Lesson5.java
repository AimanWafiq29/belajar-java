/**
 * Lesson5
 */
public class Lesson5 {
    public static void main(String[] args) {

        sapa("Fritzy Rosmerian");
        sapa("Fiony Alveria Tantri");
        sapa("Freya Jayawardhana");

        int total = hitungTotal(120000, 3);
        System.out.println("Total: Rp." + total);

        double luas = hitungLuasPersegiPanjang(5, 4);
        System.out.println("luas: " + luas);

        double kembalian = hitungKembalian(120000, 200000);
        System.out.println("Kembalian: " + kembalian);

    }

    // Method tanpa nilai balik (void), cuma cetak
    public static void sapa(String nama) {
        System.out.println("Halo " + nama + "!");
    }

    // Method dengan nilai balik (return int)
    public static int hitungTotal(int harga, int jumlah) {
        int total = harga * jumlah;
        return total;
    }

    // Method dengan nilai balik double
    public static double hitungLuasPersegiPanjang(double panjang, double lebar) {
        return panjang * lebar;
    }

    public static double hitungKembalian(double totalBayar, double uangDibayar) {
        return uangDibayar - totalBayar;
    }
}