package com.example.buecherei;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.HashMap;
import java.util.Map;

@RestController
public class Bucherei {
    ArrayList<Buch> books = new ArrayList<Buch>();
    Map<String, Integer> inventory = new HashMap<>();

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
}

