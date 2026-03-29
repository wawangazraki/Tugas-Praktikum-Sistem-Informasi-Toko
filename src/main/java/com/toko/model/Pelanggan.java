package com.toko.model;

public class Pelanggan {
    private String id, nama, email;
    private double totalBelanja;

    public Pelanggan(String id, String nama, String email){
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.totalBelanja = 0;
    }
    public String getNama() { return nama; }
    public double getTotalBelanja() { return totalBelanja; }
    public void tambahBelanja(double nominal) {
        this.totalBelanja += nominal;
    }
}
