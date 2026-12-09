package com.example.myapplication;

public class Cafea {
    private String denumire;
    private boolean contineLapte;
    private double pret;
    private int volum;

    public Cafea(String denumire, boolean contineLapte, double pret, int volum) {
        this.denumire = denumire;
        this.contineLapte = contineLapte;
        this.pret = pret;
        this.volum = volum;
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

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public int getVolum() {
        return volum;
    }

    public void setVolum(int volum) {
        this.volum = volum;
    }

    @Override
    public String toString() {
        return "Cafea{" +
                "denumire='" + denumire + '\'' +
                ", contineLapte=" + contineLapte +
                ", pret=" + pret +
                ", volum=" + volum +
                '}';
    }
}
