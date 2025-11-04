package com.example.buecherei;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.HashMap;
import java.util.Map;

import jakarta.annotation.PostConstruct;


@RestController
public class Bucherei {
    ArrayList<Buch> books = new ArrayList<Buch>();
    Map<String, Integer> inventory = new HashMap<>();

    ArrayList<Dvd> dvds = new ArrayList<Dvd>();
    Map<String, Integer> dvdInventory = new HashMap<>();

    ArrayList<Magazin> magazines = new ArrayList<Magazin>();
    Map<String, Integer> magazineInventory = new HashMap<>();

//------------------------------------------Bestand Bucherei-------------------------------------------------//

    //Bestand welches von Anfang an dabei ist in der Bücherei

    @PostConstruct
    public void init() {

        books.add(new Buch("J.K. Rowling", "Harry Potter", "HP001"));
        books.add(new Buch("George Orwell", "1984", "ORW002"));
        dvds.add(new Dvd("Christopher Nolan", "Inception", "DVD001"));
        dvds.add(new Dvd("Steven Spielberg", "Jurassic Park", "DVD002"));
        magazines.add(new Magazin("National Geographic", "Juli 2025", "MAG001"));
        magazines.add(new Magazin("Time Magazine", "August 2025", "MAG002"));
    }


    //----------------------------------------------Buch-----------------------------------------------------//


    //Buch hinzufügen
    @PostMapping("/books")
    public void addBook(@RequestBody Buch book) {
        books.add(book);

        // Bestand mitzählen
        inventory.merge(book.getIsbn(), 1, Integer::sum);
    }


    // alle Bücher anzeigen
    @GetMapping("/books")

    public ArrayList<Buch> getBooks(@RequestParam(name = "search", required = false) String search) {
        if (search == null || search.isEmpty()) {
            // 🔹 kein Suchparameter => alle Bücher zurückgeben
            return books;
        } else {
            // 🔹 nur Bücher zurückgeben, die Isbn passen
            ArrayList<Buch> result = new ArrayList<>();
            for (Buch b : books) {
                if (b.getIsbn().toLowerCase().contains(search.toLowerCase())) {
                    result.add(b);
                }
            }
            return result;
        }
    }

    //zum Löschen
    @DeleteMapping("/books/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
    }


    //RegEx Suche nacht titel oder autor
    @GetMapping("/books/search/regex")
    public ArrayList<Buch> searchBooksRegex(@RequestParam("pattern") String pattern) {
        ArrayList<Buch> result = new ArrayList<>();
        Pattern p = Pattern.compile(pattern, Pattern.CASE_INSENSITIVE);

        for (Buch b : books) {
            if (p.matcher(b.getTitel()).find() || p.matcher(b.getAutor()).find()) {
                result.add(b);
            }
        }
        return result;
    }

    // Bestand abfragen
    @GetMapping("/books/{isbn}/copies")
    public int getCopies(@PathVariable String isbn) {
        return inventory.getOrDefault(isbn, 0);
    }

    // Ein Exemplar hinzufügen
    @PostMapping("/books/{isbn}/copies")
    public int addCopy(@PathVariable String isbn) {
        int newCount = inventory.merge(isbn, 1, Integer::sum);
        return newCount;
    }

    //  Ein Exemplar entfernen
    @DeleteMapping("/books/{isbn}/copies")
    public int removeCopy(@PathVariable String isbn) {
        Integer current = inventory.getOrDefault(isbn, 0);
        if (current <= 1) {
            inventory.remove(isbn);
            return 0;
        } else {
            int newCount = current - 1;
            inventory.put(isbn, newCount);
            return newCount;
        }
    }


    //----------------------------------------------DVDs-----------------------------------------------------//


    // DVD hinzufügen
    @PostMapping("/dvds")
    public void addDvd(@RequestBody Dvd dvd) {
        dvds.add(dvd);

        // Bestand mitzählen
        dvdInventory.merge(dvd.getCode(), 1, Integer::sum);
    }

    // alle DVDs anzeigen (optional Suche nach code wie bei ISBN)
    @GetMapping("/dvds")
    public ArrayList<Dvd> getDvds(@RequestParam(name = "search", required = false) String search) {
        if (search == null || search.isEmpty()) {
            // 🔹 kein Suchparameter => alle DVDs zurückgeben
            return dvds;
        } else {
            // 🔹 nur DVDs zurückgeben, deren Code passt
            ArrayList<Dvd> result = new ArrayList<>();
            for (Dvd d : dvds) {
                if (d.getCode().toLowerCase().contains(search.toLowerCase())) {
                    result.add(d);
                }
            }
            return result;
        }
    }

    // zum Löschen
    @DeleteMapping("/dvds/{code}")
    public void deleteDvd(@PathVariable String code) {
        dvds.removeIf(dvd -> dvd.getCode().equals(code));
    }

    // RegEx Suche nach Titel (und optional Regisseur)
    @GetMapping("/dvds/search/regex")
    public ArrayList<Dvd> searchDvdsRegex(@RequestParam("pattern") String pattern) {
        ArrayList<Dvd> result = new ArrayList<>();
        Pattern p = Pattern.compile(pattern, Pattern.CASE_INSENSITIVE);

        for (Dvd d : dvds) {
            if (p.matcher(d.getTitel()).find() || p.matcher(d.getRegisseur()).find()) { // nur Titel nötig; Regisseur optional
                result.add(d);
            }
        }
        return result;
    }

    // Bestand abfragen
    @GetMapping("/dvds/{code}/copies")
    public int getDvdCopies(@PathVariable String code) {
        return dvdInventory.getOrDefault(code, 0);
    }

    // Ein Exemplar hinzufügen
    @PostMapping("/dvds/{code}/copies")
    public int addDvdCopy(@PathVariable String code) {
        int newCount = dvdInventory.merge(code, 1, Integer::sum);
        return newCount;
    }

    // Ein Exemplar entfernen
    @DeleteMapping("/dvds/{code}/copies")
    public int removeDvdCopy(@PathVariable String code) {
        Integer current = dvdInventory.getOrDefault(code, 0);
        if (current <= 1) {
            dvdInventory.remove(code);
            return 0;
        } else {
            int newCount = current - 1;
            dvdInventory.put(code, newCount);
            return newCount;
        }
    }

    //----------------------------------------------Magazin-----------------------------------------------------//


    // Magazin hinzufügen
    @PostMapping("/magazines")
    public void addMagazine(@RequestBody Magazin magazine) {
        magazines.add(magazine);
        magazineInventory.merge(magazine.getCode(), 1, Integer::sum);
    }

    // alle Magazine anzeigen (optional Suche nach code)
    @GetMapping("/magazines")
    public ArrayList<Magazin> getMagazines(@RequestParam(name = "search", required = false) String search) {
        if (search == null || search.isEmpty()) {
            // 🔹 kein Suchparameter => alle Magazine zurückgeben
            return magazines;
        } else {
            // 🔹 nur Magazine zurückgeben, deren Code passt
            ArrayList<Magazin> result = new ArrayList<>();
            for (Magazin m : magazines) {
                if (m.getCode().toLowerCase().contains(search.toLowerCase())) {
                    result.add(m);
                }
            }
            return result;
        }
    }

    // Magazin löschen
    @DeleteMapping("/magazines/{code}")
    public void deleteMagazine(@PathVariable String code) {
        magazines.removeIf(m -> m.getCode().equals(code));
    }

    // RegEx Suche nach Titel
    @GetMapping("/magazines/search/regex")
    public ArrayList<Magazin> searchMagazinesRegex(@RequestParam("pattern") String pattern) {
        ArrayList<Magazin> result = new ArrayList<>();
        Pattern p = Pattern.compile(pattern, Pattern.CASE_INSENSITIVE);

        for (Magazin m : magazines) {
            if (p.matcher(m.getTitel()).find()) {
                result.add(m);
            }
        }
        return result;
    }

    // Bestand abfragen
    @GetMapping("/magazines/{code}/copies")
    public int getMagazineCopies(@PathVariable String code) {
        return magazineInventory.getOrDefault(code, 0);
    }

    // Ein Exemplar hinzufügen
    @PostMapping("/magazines/{code}/copies")
    public int addMagazineCopy(@PathVariable String code) {
        int newCount = magazineInventory.merge(code, 1, Integer::sum);
        return newCount;
    }

    // Ein Exemplar entfernen
    @DeleteMapping("/magazines/{code}/copies")
    public int removeMagazineCopy(@PathVariable String code) {
        Integer current = magazineInventory.getOrDefault(code, 0);
        if (current <= 1) {
            magazineInventory.remove(code);
            return 0;
        } else {
            int newCount = current - 1;
            magazineInventory.put(code, newCount);
            return newCount;
        }
    }


}

