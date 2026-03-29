package com.toko.model;

public class MainToko {
    public static void main(String[] args) {
        Produk p1 = new Produk("P001", "Baju Batik", 150000, 20);
        Produk p2 = new Produk("P002", "Celana Jeans", 200000, 15);
        Produk p3 = new Produk("P003", "Kaos Polos", 50000, 50);

        Pelanggan c1 = new Pelanggan("C01", "Budi Santoso", "budi@mail.com");
        Pelanggan c2 = new Pelanggan("C02", "Ani Rahayu", "ani@mail.com");

        System.out.println("=== SIMULASI TRANSAKSI TOKO ===");

        Transaksi t1 = new Transaksi("TRX-001", p1, c1, 2);
        t1.tampilkanInfo();

        Transaksi t2 = new Transaksi("TRX-002", p2, c2, 1);
        t2.tampilkanInfo();

        Transaksi t3 = new Transaksi("TRX-003", p3, c1, 5);
        t3.tampilkanInfo();

        System.out.println("\n=== RINGKASAN AKHIR ===");
        System.out.println(p1);
        System.out.println("Total Belanja " + c1.getNama() + ": Rp" + c1.getTotalBelanja());
        System.out.println("Total Belanja " + c2.getNama() + ": Rp" + c2.getTotalBelanja());
    }
}
