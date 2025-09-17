package com.example.buecherei;

public class Kunde {

    String name;
    String kundennummer;

    // Standard-Konstruktor (für Spring / JSON nötig)
    public Kunde() {}

    // Konstruktor für eigene Objekte
    public Kunde(String name, String kundennummer) {
        this.name = name;
        this.kundennummer = kundennummer;
    }

    public String getName(){return name;}
    public String getKundennummer(){return kundennummer;}

}


