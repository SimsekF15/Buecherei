package com.example.buecherei;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
public class Bucherei {
    ArrayList<Buch> books = new ArrayList<Buch>();

    @PostMapping("/books")
    public void addBook(@RequestBody Buch book) {
        books.add(book);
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

    @GetMapping("/books/{isbn}")
    public Buch getBooksByIsbn(@PathVariable String isbn) {
        for (Buch book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }

        return null;
    }


    //zum Löschen
    @DeleteMapping("/books/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
    }


}