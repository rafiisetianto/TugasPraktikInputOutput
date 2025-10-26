/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum5;

/**
 *
 * @author LENOVO
 */

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class LatihanC {
    public static void main(String[] args) {
        // Nama file input dan output
        Path inputFile = Paths.get("input.txt");
        Path outputFile = Paths.get("count.txt");

        // HashMap untuk menyimpan frekuensi kata
        Map<String, Integer> frekuensiKata = new HashMap<>();

        // Membaca file baris per baris
        try (BufferedReader reader = Files.newBufferedReader(inputFile)) {
            String line;

            while ((line = reader.readLine()) != null) {
                // Ubah ke huruf kecil dan hapus tanda baca sederhana
                line = line.toLowerCase().replaceAll("[^a-z0-9\\s]", "");

                // Pisah berdasarkan spasi
                String[] words = line.trim().split("\\s+");

                // Tambahkan setiap kata ke HashMap
                for (String word : words) {
                    if (!word.isEmpty()) {
                        frekuensiKata.put(word, frekuensiKata.getOrDefault(word, 0) + 1);
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
            return;
        }

        // Menulis hasil ke file count.txt
        try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
            for (Map.Entry<String, Integer> entry : frekuensiKata.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
            System.out.println("Hasil telah disimpan ke " + outputFile.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Terjadi kesalahan saat menulis file: " + e.getMessage());
        }
    }
}
