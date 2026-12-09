package com.example.myapplication;

import java.io.Serializable;

public class Tableta implements Serializable {
    private static int contor;
    private int tabletaId;
    private String model;
    private int memorie;
    private boolean are5g;

    public Tableta(String model, int memorie, boolean are5g) {
        this.tabletaId= ++contor;
        this.model = model;
        this.memorie = memorie;
        this.are5g = are5g;
    }

    public static int getContor() {
        return contor;
    }

    public static void setContor(int contor) {
        Tableta.contor = contor;
    }

    public int getTabletaId() {
        return tabletaId;
    }

    public void setTabletaId(int tabletaId) {
        this.tabletaId = tabletaId;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getMemorie() {
        return memorie;
    }

    public void setMemorie(int memorie) {
        this.memorie = memorie;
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
                "tabletaId=" + tabletaId +
                ", model='" + model + '\'' +
                ", memorie=" + memorie +
                ", are5g=" + are5g +
                '}';
    }
}
