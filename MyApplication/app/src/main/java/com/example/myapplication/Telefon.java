package com.example.myapplication;

public class Telefon {
    private string marca;
    private string model;
    private double pret;
    int an;

    public string getMarca() {
        return marca;
    }

    public void setMarca(string marca) {
        this.marca = marca;
    }

    public string getModel() {
        return model;
    }

    public void setModel(string model) {
        this.model = model;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public int getAn() {
        return an;
    }

    public void setAn(int an) {
        this.an = an;
    }

    @Override
    public String toString() {
        return "Telefon{" +
                "marca=" + marca +
                ", model=" + model +
                ", pret=" + pret +
                ", an=" + an +
                '}';
    }
}
