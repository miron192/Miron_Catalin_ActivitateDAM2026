package com.example.myapplication;

import java.io.Serializable;

public class Tableta implements Serializable {
    private static int contor;
    private int idTableta;
    private String model;
    private int spatiuMemorie;
    private boolean android;

    public Tableta(String model, int spatiuMemorie, boolean android) {
        this.idTableta = ++contor;
        this.model = model;
        this.spatiuMemorie = spatiuMemorie;
        this.android = android;
    }

    public int getIdTableta() {
        return idTableta;
    }



    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getSpatiuMemorie() {
        return spatiuMemorie;
    }

    public void setSpatiuMemorie(int spatiuMemorie) {
        this.spatiuMemorie = spatiuMemorie;
    }

    public boolean isAndroid() {
        return android;
    }

    public void setAndroid(boolean android) {
        this.android = android;
    }

    @Override
    public String toString() {
        return "Tableta{" +
                "idTableta=" + idTableta +
                ", model='" + model + '\'' +
                ", spatiuMemorie=" + spatiuMemorie +
                ", android=" + android +
                '}';
    }
}
