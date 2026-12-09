package com.toko;

import com.toko.produk.Produk;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

import java.io.FileNotFoundException;
import java.io.IOException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class TransaksiToko {

    private static final String FILE_PRODUK = "produk.txt";
    private static final String FILE_LOG = "log_transaksi.txt";

    // Membaca produk menggunakan BufferedReader
    public static List<Produk> bacaDaftarProduk(String namaFile) {

        List<Produk> daftarProduk = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(namaFile))) {

            String baris;
            int nomorBaris = 0;

            while ((baris = reader.readLine()) != null) {

                nomorBaris++;

                if (baris.trim().isEmpty()) {
                    continue;
                }

                String[] data = baris.split(",", -1);

                if (data.length != 3) {

                    System.out.println(
                        "Format tidak valid pada baris " + nomorBaris
                        + ". Format harus: nama,harga,stok"
                    );

                    continue;
                }

                String nama = data[0].trim();

                try {

                    double harga = Double.parseDouble(data[1].trim());

                    int stok = Integer.parseInt(data[2].trim());

                    if (nama.isEmpty()
                            || !Double.isFinite(harga)
                            || harga < 0
                            || stok < 0) {

                        System.out.println(
                            "Data tidak valid pada baris " + nomorBaris
                        );

                        continue;
                    }

                    Produk produk = new Produk(nama, harga, stok);

                    daftarProduk.add(produk);

                } catch (NumberFormatException e) {

                    System.out.println(
                        "Harga atau stok tidak valid pada baris "
                        + nomorBaris
                    );
                }
            }

        } catch (FileNotFoundException e) {

            System.out.println(
                "File " + namaFile + " tidak ditemukan. "
                + "Jalankan Main terlebih dahulu."
            );

        } catch (IOException e) {

            System.out.println(
                "Gagal membaca file: " + e.getMessage()
            );
        }

        return daftarProduk;
    }

    // Menyimpan perubahan stok ke produk.txt
    public static boolean simpanDaftarProduk(
            List<Produk> daftarProduk, String namaFile) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(namaFile))) {

            for (Produk produk : daftarProduk) {

                writer.write(
                    produk.getNama() + ","
                    + produk.getHarga() + ","
                    + produk.getStok()
                );

                writer.newLine();
            }

            return true;

        } catch (FileNotFoundException e) {

            System.out.println(
                "File tidak dapat dibuat: " + e.getMessage()
            );

        } catch (IOException e) {

            System.out.println(
                "Gagal menyimpan produk: " + e.getMessage()
            );
        }

        return false;
    }

    // Menulis log transaksi menggunakan append mode
    public static boolean tulisLog(
            Produk produk, int jumlah, double total) {

        DateTimeFormatter formatWaktu =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String waktu = LocalDateTime.now().format(formatWaktu);

        try (BufferedWriter writer =
                new BufferedWriter(
                    new FileWriter(FILE_LOG, true)
                )) {

            writer.write(
                waktu
                + " | Produk: " + produk.getNama()
                + " | Jumlah: " + jumlah
                + " | Total: Rp" + String.format(Locale.US, "%.2f", total)
                + " | Sisa stok: " + produk.getStok()
            );

            writer.newLine();

            return true;

        } catch (FileNotFoundException e) {

            System.out.println(
                "File log tidak dapat dibuat: " + e.getMessage()
            );

        } catch (IOException e) {

            System.out.println(
                "Gagal menulis log transaksi: " + e.getMessage()
            );
        }

        return false;
    }

    public static void main(String[] args) {

        System.out.println("=== SISTEM TRANSAKSI TOKO ===");

        // Membaca daftar produk
        List<Produk> daftarProduk =
            bacaDaftarProduk(FILE_PRODUK);

        if (daftarProduk.isEmpty()) {

            System.out.println("Tidak ada produk yang dapat diproses.");
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {

            // Menampilkan produk
            System.out.println("\n=== DAFTAR PRODUK ===");

            for (int i = 0; i < daftarProduk.size(); i++) {

                Produk produk = daftarProduk.get(i);

                System.out.printf(
                    "%d. %s | Harga: %.2f | Stok: %d%n",
                    i + 1,
                    produk.getNama(),
                    produk.getHarga(),
                    produk.getStok()
                );
            }

            // Memilih produk
            System.out.print("\nPilih nomor produk: ");

            if (!scanner.hasNextInt()) {

                System.out.println("Input harus berupa angka.");
                return;
            }

            int pilihan = scanner.nextInt();

            if (pilihan < 1 || pilihan > daftarProduk.size()) {

                System.out.println("Nomor produk tidak tersedia.");
                return;
            }

            Produk produkDipilih = daftarProduk.get(pilihan - 1);

            // Input jumlah pembelian
            System.out.print("Masukkan jumlah pembelian: ");

            if (!scanner.hasNextInt()) {

                System.out.println("Jumlah harus berupa angka.");
                return;
            }

            int jumlah = scanner.nextInt();

            if (jumlah <= 0) {

                System.out.println("Jumlah pembelian harus lebih dari 0.");
                return;
            }

            // Memeriksa stok
            if (jumlah > produkDipilih.getStok()) {

                System.out.println("Stok produk tidak mencukupi.");
                return;
            }

            // Menghitung total harga
            double total = produkDipilih.getHarga() * jumlah;

            // Mengurangi stok
            produkDipilih.setStok(
                produkDipilih.getStok() - jumlah
            );

            // Menyimpan perubahan stok
            boolean berhasilSimpan =
                simpanDaftarProduk(daftarProduk, FILE_PRODUK);

            if (!berhasilSimpan) {

                System.out.println(
                    "Transaksi dibatalkan karena stok gagal disimpan."
                );

                return;
            }

            // Menulis log
            boolean berhasilLog =
                tulisLog(produkDipilih, jumlah, total);

            System.out.println("\n=== HASIL TRANSAKSI ===");

            System.out.println(
                "Nama produk: " + produkDipilih.getNama()
            );

            System.out.println("Jumlah beli: " + jumlah);

            System.out.printf(
                "Total harga: Rp%.2f%n", total
            );

            System.out.println(
                "Sisa stok: " + produkDipilih.getStok()
            );

            if (berhasilLog) {

                System.out.println("Log transaksi berhasil disimpan.");

            } else {

                System.out.println(
                    "Stok telah diperbarui, tetapi log gagal disimpan."
                );
            }
        }
    }
}