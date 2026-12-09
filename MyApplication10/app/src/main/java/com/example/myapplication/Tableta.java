package com.example.myapplication;


import java.io.Serializable;

public class Tableta implements Serializable {
    private int idTableta;
    private String model;
    private int spatiuMemorie;
    private boolean are5g;

    public Tableta(int idTableta, String model, int spatiuMemorie, boolean are5g) {
        this.idTableta = idTableta;
        this.model = model;
        this.spatiuMemorie = spatiuMemorie;
        this.are5g = are5g;
    }

    public int getIdTableta() {
        return idTableta;
    }

    public void setIdTableta(int idTableta) {
        this.idTableta = idTableta;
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

    public boolean isAre5g() {
        return are5g;
    }

    public void setAre5g(boolean are5g) {
        this.are5g = are5g;
    }

    @Override
    public String toString() {
        return "Tableta{" +
                "idTableta=" + idTableta +
                ", model='" + model + '\'' +
                ", spatiuMemorie=" + spatiuMemorie +
                ", are5g=" + are5g +
                '}';
    }
}
