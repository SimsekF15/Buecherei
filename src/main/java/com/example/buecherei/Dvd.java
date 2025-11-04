package com.example.buecherei;

public class Dvd {

    private String regisseur;
    private String titel;
    private String code;

    public Dvd() {}

    public Dvd(String regisseur, String titel, String code) {
        this.regisseur = regisseur;
        this.titel = titel;
        this.code = code;
    }

    public String getRegisseur() { return regisseur; }
    public String getTitel() { return titel; }
    public String getCode() { return code; }
}
