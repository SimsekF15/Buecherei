package com.example.buecherei;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;

@RestController
public class Kundencontroller {
    ArrayList<Kunde> kunden = new ArrayList<Kunde>();

    @PostConstruct
    public void init() {
        kunden.add(new Kunde("Tobisch", "231316"));
        kunden.add(new Kunde("Emrosch", "23132216"));
        kunden.add(new Kunde("Matosch", "6465646"));
        kunden.add(new Kunde("Fatih", "231332116"));
        kunden.add(new Kunde("Anna", "1234567"));
    }

    @PostMapping("/kunden")
    public void addKunde(@RequestBody Kunde kunde) {
        kunden.add(kunde);
    }


    // alle Bücher anzeigen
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


}
