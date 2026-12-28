package com.seblak.seblak.backend.pesanan;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pesanan")
public class Pesanan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pesanan")
    private int idPesanan;

    @Column(name = "metode_pengambilan")
    private String metodePengambilan;

    @Column(name = "ongkir")
    private double ongkir;

    @Column(name = "total_harga")
    private double totalHarga;

    @Column(name = "status_pesanan")
    private String statusPesanan;

    public Pesanan() {
    }

    public Pesanan(String metodePengambilan, double ongkir, double totalHarga) {
        this.metodePengambilan = metodePengambilan;
        this.ongkir = ongkir;
        this.totalHarga = totalHarga;
        this.statusPesanan = "DITERIMA";
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public String getMetodePengambilan() {
        return metodePengambilan;
    }

    public void setMetodePengambilan(String metodePengambilan) {
        this.metodePengambilan = metodePengambilan;
    }

    public double getOngkir() {
        return ongkir;
    }

    public void setOngkir(double ongkir) {
        this.ongkir = ongkir;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(double totalHarga) {
        this.totalHarga = totalHarga;
    }

    public String getStatusPesanan() {
        return statusPesanan;
    }

    public void setStatusPesanan(String statusPesanan) {
        this.statusPesanan = statusPesanan;
    }
}