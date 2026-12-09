package com.toko;

import com.toko.produk.Produk;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

public class Main {

    // Membuat data produk contoh
    public static List<Produk> buatProdukContoh() {

        List<Produk> daftarProduk = new ArrayList<>();

        daftarProduk.add(new Produk("Laptop", 7500000, 5));
        daftarProduk.add(new Produk("Mouse", 150000, 10));
        daftarProduk.add(new Produk("Keyboard", 300000, 7));

        return daftarProduk;
    }

    public static void main(String[] args) {

        List<Produk> daftarProduk = buatProdukContoh();

        System.out.println("=== MENYIMPAN DATA PRODUK ===");

        // Menulis data ke file
        try (FileWriter writer = new FileWriter("produk.txt")) {

            for (Produk produk : daftarProduk) {

                writer.write(
                    produk.getNama() + ","
                    + produk.getHarga() + ","
                    + produk.getStok()
                );

                writer.write(System.lineSeparator());
            }

            System.out.println("Data produk berhasil disimpan.");

        } catch (FileNotFoundException e) {

            System.out.println("File tidak ditemukan: " + e.getMessage());

        } catch (IOException e) {

            System.out.println("Gagal menulis file: " + e.getMessage());
        }

        // Membaca file menggunakan FileReader
        System.out.println("\n=== MEMBACA DATA PRODUK ===");

        try (FileReader reader = new FileReader("produk.txt")) {

            int karakter;

            while ((karakter = reader.read()) != -1) {

                System.out.print((char) karakter);
            }

        } catch (FileNotFoundException e) {

            System.out.println("File produk.txt tidak ditemukan.");

        } catch (IOException e) {

            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }
}