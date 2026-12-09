package com.example.telefoane;

public class Telefon {
    private String marca;
    private String model;
    private int an;
    private double pret;

    public Telefon(String marca, String model, int an, double pret) {
        this.marca = marca;
        this.model = model;
        this.an = an;
        this.pret = pret;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getAn() {
        return an;
    }

    public void setAn(int an) {
        this.an = an;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    @Override
    public String toString() {
        return "Telefon:" + '\n'+
                "marca = '" + marca + '\'' +
                ", model = '" + model + '\'' +
                ", an = " + an +
                ", pret = " + pret+ '\'';
    }
}
