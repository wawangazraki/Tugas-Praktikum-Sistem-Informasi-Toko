package com.toko.model;

public class Produk {
    private String kode, nama;
    private double harga;
    private int stok;

    public Produk(String kode, String nama, double harga, int stok){
        this.kode=kode;
        this.nama=nama;
        this.harga=harga;
        this.stok=stok;
    }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    public void kurangiStok(int qty) {
        if (this.stok >= qty) this.stok-= qty;
    }

    @Override
    public String toString() {
        return String.format("%s | %-12s | Rp%-10.1f | stok: %d", kode, nama, harga, stok);
    }
}
