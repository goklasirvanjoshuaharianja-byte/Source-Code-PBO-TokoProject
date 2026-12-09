package com.toko;

import com.toko.produk.Produk;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ClassNotFoundException;

import java.util.ArrayList;
import java.util.List;


public class TokoManager {
    private static final String FILE_BINARY = "produk.dat";

    // Menyimpan daftar produk ke dalam file binary
    public static void simpanProduk(List<Produk> daftarProduk);

    try(ObjectOutputStream output = new ObjectOutputStream(new FIleOutputStream(FILE_BINARY))) {
        output.writeObject(daftarProduk);

        System.out.println("Data berhasil diserialisasi.");

    }catch(IOException e) {
        System.out.println("Gagal menyimpan objek: " + e.getMessage());

    }

    // Membaca objek dari file binary
    public static List<Produk> muatProduk() {
        List<Produk> daftarProduk = new ArrayList<>();

        try(ObjectInputStream = new ObjectInputStream(new FileInputStream(FILE_BINARY))) {
            Object objek = input.readObject();

            if(!(objek instanceof List<?>)) {
                System.out.println("Isi file bukan dari file produk.");
                return daftarProduk;
            }

            List<?> data = (List<?>) objek;

            for (Object item : data) {
                if (item instanceof Produk) {
                    daftarProduk.add((Produk) item);
                }else {
                    System.out.println("Ada objek yang bukan Produk.");
                    return new ArrayList<>();
                }
            }
        }catch(FileNotFoundException e) {
            System.out.println("File produk.dat belum tersedia." 
            + "Silahkan lakukan penyimpanan terlebih dahulu.");

        }catch(IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file: " 
            + e.getMessage());
        }catch(ClassNotFoundException e) {
            System.out.println("Kelas objek tidak ditemukan: " + e.getMessage());
        }

        return daftarProduk;
    }

    public static void main(String[] args) {
        System.out.println("=== SERIALISASI PRODUK ===");

        // Mencoba membaca file terlebih dahulu
        List<Produk> daftarProduk = muatProduk();


        File file = new File(FILE_BINARY);

        if(!file.exists()) {
            System.out.println("Membuat data produk awal.....");

            daftarProduk = Main,buatProdukContoh();

            simpanProduk(daftarProduk);

            daftarProduk = muatProduk();
        }

        // Menampilkan hasil bacaan 
        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada data produk.");
        }else {
            for (Produk produk : daftarProduk) {
                System.out.println(produk);
            }
        }
    }
}