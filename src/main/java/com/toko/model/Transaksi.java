package com.toko.model;

public class Transaksi {
    private String idTrx;
    private Produk produk;
    private Pelanggan pelanggan;
    private int qty;

    public Transaksi(String idTrx, Produk produk, Pelanggan pelanggan, int qty) {
        this.idTrx = idTrx;
        this.produk = produk;
        this.pelanggan = pelanggan;
        this.qty = qty;

        if (produk.getStok() >= qty) {
            double total = hitungTotal();
            produk.kurangiStok(qty);
            pelanggan.tambahBelanja(total);
        }
    }

    public double hitungTotal() {
        return qty * produk.getHarga();
    }

    public void tampilkanInfo() {
        System.out.println(idTrx + " | " + pelanggan.getNama() + " beli " + qty + " " + produk.getNama() + " | Total: Rp" + hitungTotal());
    }
}
