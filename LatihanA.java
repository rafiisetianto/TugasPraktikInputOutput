/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum5;

/**
 *
 * @author LENOVO
 */
import java.util.Scanner;

public class LatihanA {
    
    public static void main(String[] args) {
        // Membuat objek Scanner untuk input dari keyboard
        Scanner input = new Scanner(System.in);

        // Membaca dua bilangan integer
        System.out.print("Masukkan bilangan pertama: ");
        int bilangan1 = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int bilangan2 = input.nextInt();

        // Menghitung jumlahnya
        int jumlah = bilangan1 + bilangan2;

        // Menampilkan hasil
        System.out.println("Jumlah dari " + bilangan1 + " + " + bilangan2 + " = " + jumlah);

        // Menutup scanner
        input.close();
    }
}

