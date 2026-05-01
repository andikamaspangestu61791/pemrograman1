/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Latihan;

import java.util.Scanner;

public class Latihan1 {
    public static void main(String args[]) {
        
        Scanner simpan = new Scanner(System.in);
        int pilihan;
        String makanan = "";
        
        System.out.print("Input pilihan: ");
        pilihan = simpan.nextInt();
        
        if (pilihan == 1) {
            makanan = "Ayam Goreng";
        } else if (pilihan == 2) {
            makanan = "Mie Goreng";
        } else {
            makanan = "Pilihan tidak tersedia";
        }
        
        System.out.println("Makanan yang dipilih: " + makanan);
        
    }  // ← penutup main
}      // ← penutup class