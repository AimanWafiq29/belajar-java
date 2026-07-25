import java.util.Scanner;

public class Lesson2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukkkan nama produk : ");
        String namaProduk = scanner.nextLine();

        System.out.println("Masukkkan harga produk : ");
        double hargaProduk = scanner.nextDouble();

        System.out.println("Masukkkan stok produk : ");
        int stokProduk = scanner.nextInt();

        System.out.println("\nProduk yang kamu masukkan : ");
        System.out.println("Produk : " + namaProduk);
        System.out.println("Harga : Rp. " + hargaProduk);
        System.out.println("Stok : " + stokProduk);

        scanner.close();
    }
}
