package com.seblak.seblak.backend.pesanan;

import com.seblak.seblak.backend.topping.Topping;
import java.util.List;

public class PesananRequest {
    private Pesanan pesanan;
    private List<DetailPesanan> details;
    private List<List<Topping>> toppingsPerItem;

    public PesananRequest() {
    }

    public Pesanan getPesanan() {
        return pesanan;
    }

    public void setPesanan(Pesanan pesanan) {
        this.pesanan = pesanan;
    }

    public List<DetailPesanan> getDetails() {
        return details;
    }

    public void setDetails(List<DetailPesanan> details) {
        this.details = details;
    }

    public List<List<Topping>> getToppingsPerItem() {
        return toppingsPerItem;
    }

    public void setToppingsPerItem(List<List<Topping>> toppingsPerItem) {
        this.toppingsPerItem = toppingsPerItem;
    }
}