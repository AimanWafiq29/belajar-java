import java.util.ArrayList;
import java.util.List;

/**
 * Lesson6
 */
public class Lesson6 {

    public static void main(String[] args) {

        String[] namaProdukArray = new String[3];

        namaProdukArray[0] = "PC Fritzy Rosmerian";
        namaProdukArray[1] = "PC Hilary Abigail";
        namaProdukArray[2] = "PC Aurhel Alana";

        System.out.println("\n=== Array ===");
        for (int i = 0; i < namaProdukArray.length; i++) {
            System.out.println((i + 1) + ". " + namaProdukArray[i]);
        }

        List<String> namaProdukList = new ArrayList<>();
        namaProdukList.add("PC Catherina Vallencia");
        namaProdukList.add("PC Oline Manuel");
        namaProdukList.add("PC Adeline Wijaya");

        System.out.println("\n=== List ===");
        for (String nama : namaProdukList) {
            System.out.println("- " + nama);
        }

        System.out.println("\nJumlah produk di list " + namaProdukList.size());

        namaProdukList.remove("PC Adeline Wijaya");
        System.out.println("Setelah Adeline Wijaya dihapus: " + namaProdukList);

        List<Integer> hargaProdukList = new ArrayList<>();
        hargaProdukList.add(50000);
        hargaProdukList.add(60000);
        hargaProdukList.add(80000);

        System.out.println("\n=== List Harga ===");
        for (Integer hargaProduk : hargaProdukList) {
            System.out.println("- " + hargaProduk);
        }

        int total = 0;
        for (int i = 0; i < hargaProdukList.size(); i++) {
            total += hargaProdukList.get(i).intValue();
        }
        System.out.println("Total harga: " + total);

    }
}