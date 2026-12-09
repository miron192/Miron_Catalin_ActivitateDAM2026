package com.example.myapplication;

public class Cafea {
    private String denumire;
    private boolean contineLapte;
    private int volum;
    private double pret;

    public Cafea(String denumire, boolean contineLapte, int volum, double pret) {
        this.denumire = denumire;
        this.contineLapte = contineLapte;
        this.volum = volum;
        this.pret = pret;
    }

    @Override
    public String toString() {
        return "Cafea{" +
                "denumire='" + denumire + '\'' +
                ", contineLapte=" + contineLapte +
                ", volum=" + volum +
                ", pret=" + pret +
                '}';
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public boolean isContineLapte() {
        return contineLapte;
    }

    public void setContineLapte(boolean contineLapte) {
        this.contineLapte = contineLapte;
    }

    public double getVolum() {
        return volum;
    }

    public void setVolum(int volum) {
        this.volum = volum;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }
}
