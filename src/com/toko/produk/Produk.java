package com.toko.produk;

import java.io.Serializable;

public class Produk Implement Serializable {
    private static final long serialVersionUID = 11;

    private String nama;
    private double harga;
    protected int stok;

    // Constructor

    public Produk(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter nama
    public String getNama() {
        return nama;
    }

    // Setter nama 
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter harga
    public double getHarga() {
        return harga;
    }

    // Setter harga 
    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Getter stok
    public int getStok() {
        return stok;
    }

    // Setter stok
    public void setStok(int stok) {
        this.stok = stok;
    }

    @Override
    public String toString() {
        return "Nama : " + nama +
                    ", Harga : " + harga +
                    ", Stok : " + stok; 
    }
}