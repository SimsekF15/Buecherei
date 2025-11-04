package com.example.buecherei;

public class Magazin {

    private String titel;
    private String ausgabe;
    private String code;

    public Magazin() {}

    public Magazin(String titel, String ausgabe, String code) {
        this.titel = titel;
        this.ausgabe = ausgabe;
        this.code = code;
    }

    public String getTitel() { return titel; }
    public String getAusgabe() { return ausgabe; }
    public String getCode() { return code; }
}
