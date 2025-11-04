package com.example.buecherei;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;

import java.util.ArrayList;

@RestController
public class Kundencontroller {

    // Referenz auf deine Bucherei, damit wir auf inventory/dvdInventory/magazineInventory zugreifen können
    private final Bucherei bucherei;

    public Kundencontroller(Bucherei bucherei) {
        this.bucherei = bucherei;
    }

    ArrayList<Kunde> kunden = new ArrayList<Kunde>();

    @PostConstruct
    public void init() {
        kunden.add(new Kunde("Tobisch", "231316"));
        kunden.add(new Kunde("Emrosch", "23132216"));
        kunden.add(new Kunde("Matosch", "6465646"));
        kunden.add(new Kunde("Fatih", "231332116"));
        kunden.add(new Kunde("Anna", "1234567"));
    }


    // Registrierung & Abfrage


    @PostMapping("/kunden")
    public void addKunde(@RequestBody Kunde kunde) {
        kunden.add(kunde);
    }

    @GetMapping("/kunden")
    public ArrayList<Kunde> getKunde() {
        return kunden;
    }

    @GetMapping("/kunden/{kundennummer}")
    public Kunde getKunde(@PathVariable String kundennummer) {
        for (Kunde kunde : kunden) {
            if (kunde.getKundennummer().equals(kundennummer)) {
                return kunde;
            }
        }
        return null;
    }

    // Abmelden NUR wenn keine Ausleihen mehr offen sind
    @DeleteMapping("/kunden/{kundennummer}")
    public String deleteKunde(@PathVariable String kundennummer) {
        Kunde k = findKunde(kundennummer);
        if (k == null) return "Kunde nicht gefunden";
        if (!k.getGeliehen().isEmpty()) return "Abmelden nicht möglich: es sind noch Dinge ausgeliehen";
        kunden.remove(k);
        return "Kunde abgemeldet";
    }

    // Optional: Überblick, was der Kunde aktuell hat
    @GetMapping("/kunden/{kundennummer}/borrowed")
    public ArrayList<String> borrowed(@PathVariable String kundennummer) {
        Kunde k = findKunde(kundennummer);
        if (k == null) return new ArrayList<>();
        return k.getGeliehen();
    }


    // Buch ausleihen
    @PostMapping("/kunden/{kundennummer}/borrow/book/{isbn}")
    public String borrowBook(@PathVariable String kundennummer, @PathVariable String isbn) {
        Kunde k = findKunde(kundennummer);
        if (k == null) return "Kunde nicht gefunden";

        if (k.getGeliehen().size() >= 5) return "Maximal 5 Dinge gleichzeitig ausleihbar";

        int verfuegbar = bucherei.inventory.getOrDefault(isbn, 0);
        if (verfuegbar <= 0) return "Kein Exemplar verfügbar";

        bucherei.inventory.put(isbn, verfuegbar - 1);
        k.getGeliehen().add("book:" + isbn);
        return "Buch ausgeliehen";
    }

    // DVD ausleihen
    @PostMapping("/kunden/{kundennummer}/borrow/dvd/{code}")
    public String borrowDvd(@PathVariable String kundennummer, @PathVariable String code) {
        Kunde k = findKunde(kundennummer);
        if (k == null) return "Kunde nicht gefunden";

        if (k.getGeliehen().size() >= 5) return "Maximal 5 Dinge gleichzeitig ausleihbar";

        int verfuegbar = bucherei.dvdInventory.getOrDefault(code, 0);
        if (verfuegbar <= 0) return "Kein Exemplar verfügbar";

        bucherei.dvdInventory.put(code, verfuegbar - 1);
        k.getGeliehen().add("dvd:" + code);
        return "DVD ausgeliehen";
    }

    // Magazin ausleihen
    @PostMapping("/kunden/{kundennummer}/borrow/magazine/{code}")
    public String borrowMagazine(@PathVariable String kundennummer, @PathVariable String code) {
        Kunde k = findKunde(kundennummer);
        if (k == null) return "Kunde nicht gefunden";

        if (k.getGeliehen().size() >= 5) return "Maximal 5 Dinge gleichzeitig ausleihbar";

        int verfuegbar = bucherei.magazineInventory.getOrDefault(code, 0);
        if (verfuegbar <= 0) return "Kein Exemplar verfügbar";

        bucherei.magazineInventory.put(code, verfuegbar - 1);
        k.getGeliehen().add("mag:" + code);
        return "Magazin ausgeliehen";
    }


    // ZURÜCKGEBEN


    // Buch zurückgeben
    @PostMapping("/kunden/{kundennummer}/return/book/{isbn}")
    public String returnBook(@PathVariable String kundennummer, @PathVariable String isbn) {
        Kunde k = findKunde(kundennummer);
        if (k == null) return "Kunde nicht gefunden";

        String key = "book:" + isbn;
        if (!k.getGeliehen().remove(key)) return "Dieses Buch ist bei diesem Kunden nicht ausgeliehen";

        bucherei.inventory.merge(isbn, 1, Integer::sum);
        return "Buch zurückgegeben";
    }

    // DVD zurückgeben
    @PostMapping("/kunden/{kundennummer}/return/dvd/{code}")
    public String returnDvd(@PathVariable String kundennummer, @PathVariable String code) {
        Kunde k = findKunde(kundennummer);
        if (k == null) return "Kunde nicht gefunden";

        String key = "dvd:" + code;
        if (!k.getGeliehen().remove(key)) return "Diese DVD ist bei diesem Kunden nicht ausgeliehen";

        bucherei.dvdInventory.merge(code, 1, Integer::sum);
        return "DVD zurückgegeben";
    }

    // Magazin zurückgeben
    @PostMapping("/kunden/{kundennummer}/return/magazine/{code}")
    public String returnMagazine(@PathVariable String kundennummer, @PathVariable String code) {
        Kunde k = findKunde(kundennummer);
        if (k == null) return "Kunde nicht gefunden";

        String key = "mag:" + code;
        if (!k.getGeliehen().remove(key)) return "Dieses Magazin ist bei diesem Kunden nicht ausgeliehen";

        bucherei.magazineInventory.merge(code, 1, Integer::sum);
        return "Magazin zurückgegeben";
    }


    // Helper

    private Kunde findKunde(String kundennummer) {
        for (Kunde k : kunden) {
            if (k.getKundennummer().equals(kundennummer)) return k;
        }
        return null;
    }
}
