/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
public class GanjilGenap {
    public static void main(String[] args) {
        System.out.println("=== Deret Bilangan Genap (0 - 20) ===");
        int genap = 0;
        while (genap <= 20) {
            if (genap % 2 == 0) {
                System.out.print(genap + " ");
            }
            genap++;
        }

        System.out.println("\n\n=== Deret Bilangan Ganjil (0 - 20) ===");
        int ganjil = 0;
        while (ganjil <= 20) {
            if (ganjil % 2 != 0) {
                System.out.print(ganjil + " ");
            }
            ganjil++;
        }
        System.out.println();
    }
}
