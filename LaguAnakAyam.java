/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
import java.util.Scanner;

public class LaguAnakAyam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah anak ayam (N): ");
        int n = input.nextInt();
        
        System.out.println("\n=== Lagu Anak Ayam ===");
        System.out.println("Tekotok kotok kotok, anak ayam turun berkotok...");
        
        for (int i = n; i > 0; i--) {
            System.out.print("Anak ayam turunlah " + i + ", mati satu tinggal ");
            if (i - 1 == 0) {
                System.out.println("induknya.");
            } else {
                System.out.println((i - 1) + ".");
            }
        }
        
        input.close();
    }
}
