/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum5;

/**
 *
 * @author LENOVO
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LatihanB {
    public static void main(String[] args) throws IOException {
        // Membuat objek BufferedReader untuk membaca input dari keyboard
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Meminta pengguna memasukkan teks
        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = br.readLine();

        // Memisahkan kata berdasarkan spasi (regex: satu atau lebih spasi)
        String[] kata = kalimat.trim().split("\\s+");

        // Menghitung jumlah kata
        int jumlahKata = (kalimat.trim().isEmpty()) ? 0 : kata.length;

        // Menampilkan hasil
        System.out.println("Jumlah kata: " + jumlahKata);
    }
}
