/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
public class HurufZA {
    public static void main(String[] args) {
        System.out.println("=== Deret Huruf Z - A ===");
        char huruf = 'Z';
        
        do {
            System.out.print(huruf + " ");
            huruf--; 
        } while (huruf >= 'A');
        
        System.out.println();
    }
}
