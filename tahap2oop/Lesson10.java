package tahap2oop;

import miniKasir.src.main.java.com.belajar.minikasir.exception.StokHabisException;

public class Lesson10 {
    public static void main(String[] args) {

        try {
            int hasil = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            int[] angka = { 1, 2, 3 };
            System.out.println(angka[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index di luar batas: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error lain: " + e.getMessage());
        }

        try {
            System.out.println("Mencoba sesuatu...");
            throw new RuntimeException("Sengaja error");
        } catch (RuntimeException e) {
            System.out.println("Ditangkap: " + e.getMessage());
        } finally {
            System.out.println("Ini selalu jalan, dipakai buat cleanup (misal tutup file/koneksi)");
        }

        try {
            validasiUmur(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Validasi gagal: " + e.getMessage());
        }

        try {
            beliBarang(0, 8);
        } catch (StokHabisException e) {
            System.out.println("Validasi gagal: " + e.getMessage());
        }

    }

    static void validasiUmur(int umur) {
        if (umur < 0) {
            throw new IllegalArgumentException("Umur tidak boleh negatif!");
        }
        System.out.println("Umur valid: " + umur);
    }

    static void beliBarang(int stok, int jumlah) throws StokHabisException {
        if (jumlah > stok) {
            throw new StokHabisException("Stok tidak cukup!");
        }
        System.out.println("Berhasil beli " + jumlah);
    }
}