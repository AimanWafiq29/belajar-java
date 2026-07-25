import java.util.Scanner;

public class Lesson3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int stok = 10;

        System.out.println("Mau beli berapa? ");
        int jumlahBeli = scanner.nextInt();

        if (jumlahBeli <= 0) {
            System.out.println("Jumlah beli harus lebih dari 0!");
        } else if (jumlahBeli > stok) {
            System.out.println("Maaf sisa stok tidak cukup. Sisa stok: " + stok);
        } else if (jumlahBeli == stok) {
            System.out.println("Berhasil beli " + jumlahBeli + " barang.");
            System.out.println("Stok akan habis setelah ini!");
        } else {
            int sisaStok = stok - jumlahBeli;
            System.out.println("Berhasil beli " + jumlahBeli + " barang.");
            System.out.println("Sisa stok sekarang: " + sisaStok);
        }

        scanner.close();
    }
}
