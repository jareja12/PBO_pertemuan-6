/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
public class BilanganPrima {
    public static void main(String[] args) {
        System.out.println("=== Deret Bilangan Prima (0 - 20) ===");
        for (int i = 0; i <= 20; i++) {
            if (cekPrima(i)) {
                System.out.print(i + " ");
            }
        }

        System.out.println("\n\n=== Deret Bilangan Bukan Prima (0 - 20) ===");
        for (int i = 0; i <= 20; i++) {
            if (!cekPrima(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static boolean cekPrima(int n) {
        if (n <= 1) {
            return false; 
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}

