/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan;

import java.util.Scanner;

public class Latihan2 {
    public static void main(String args[]) {
        
        float k, n;
        String g = "";
        Scanner simpan = new Scanner(System.in);
        
        System.out.print("Masukkan Kehadiran: ");
        k = simpan.nextFloat();
        System.out.print("Masukkan Nilai Total: ");
        n = simpan.nextFloat();
        
        if (n >= 80) {
            g = "A";
        } else if (n >= 70) {
            g = "B";
        } else if (n >= 60) {
            g = "C";
        } else if (n >= 55) {
            g = "D";
        } else {
            g = "E";
        }
        
        float validasi = k * 75 / 100;
        
        if (k < validasi) {
            System.out.println("Kehadiran tidak mencukupi!");
        } else {
            System.out.println("Nilai : " + n);
            System.out.println("Grade : " + g);
        }
    }
}