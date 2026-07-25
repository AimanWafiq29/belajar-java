import java.util.Scanner;

/**
 * Lesson4
 */
public class Lesson4 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Sapa saya");
            System.out.println("2. Keluar");
            System.out.println("3. Perulangan");
            System.out.println("Pilih: ");
            int pilihan = scanner.nextInt();
            if (pilihan == 1) {
                System.out.println("Halo! Semangat belajar java!");
            } else if (pilihan == 2) {
                berjalan = false;
                System.out.println("Sampai jumpa");
            } else if (pilihan == 3) {
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Perulangan ke- " + i);
                }
            } else {
                System.out.println("Pilihan tidak dikenal");
            }
        }

        scanner.close();
    }

}