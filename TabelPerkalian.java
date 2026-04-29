/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
import java.util.Scanner;

public class TabelPerkalian {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.println("====== Program Tabel Perkalian n x n ======");
        do {
            System.out.print("Masukkan nilai n (1 hingga 10): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Keluaran: Harap masukkan angka yang valid.");
                scanner.next(); 
                System.out.print("Masukkan nilai n (1 hingga 10): ");
            }
            n = scanner.nextInt();
            
            if (n < 1 || n > 10) {
                System.out.println("Nilai n tidak valid. Harap masukkan antara 1 dan 10.");
            }
        } while (n < 1 || n > 10);

        System.out.println("\nMenampilkan tabel perkalian " + n + " x " + n + ":");
        System.out.println("----------------------------------------");
        final String spasi = "%3d";

      
        for (int i = 1; i <= n; i++) {
            System.out.printf(spasi, i);
        }
        System.out.println();

        for (int i = 1; i <= n; i++) {

            System.out.printf("%2d", i);
            
            for (int j = 1; j <= n; j++) {
                int product = i * j;
                System.out.printf(spasi, product);
            }
            System.out.println();
        }
        
        System.out.println("----------------------------------------");
        scanner.close();
    }
}

