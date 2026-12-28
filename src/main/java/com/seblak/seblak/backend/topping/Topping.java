package com.seblak.seblak.backend.topping;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "topping")
public class Topping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_topping")
    private int idTopping;

    @Column(name = "nama_topping")
    private String namaTopping;

    @Column(name = "harga")
    private double harga;

    @Column(name = "tersedia")
    private boolean tersedia;

    public Topping() {
    }

    public Topping(int idTopping, String namaTopping, double harga, boolean tersedia) {
        this.idTopping = idTopping;
        this.namaTopping = namaTopping;
        this.harga = harga;
        this.tersedia = tersedia;
    }

    public int getIdTopping() {
        return idTopping;
    }

    public void setIdTopping(int idTopping) {
        this.idTopping = idTopping;
    }

    public String getNamaTopping() {
        return namaTopping;
    }

    public void setNamaTopping(String namaTopping) {
        this.namaTopping = namaTopping;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}