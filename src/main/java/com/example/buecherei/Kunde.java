package com.example.buecherei;

import java.util.ArrayList;

public class Kunde {

    String name;
    String kundennummer;

    // einfache Liste der geliehenen Dinge: "book:ISBN", "dvd:CODE", "mag:CODE"
    ArrayList<String> geliehen = new ArrayList<String>();

    // Standard-Konstruktor (für Spring / JSON nötig)
    public Kunde() {}

    // Konstruktor für eigene Objekte
    public Kunde(String name, String kundennummer) {
        this.name = name;
        this.kundennummer = kundennummer;
    }

    public String getName(){return name;}
    public String getKundennummer(){return kundennummer;}
    public ArrayList<String> getGeliehen(){return geliehen;}
}
