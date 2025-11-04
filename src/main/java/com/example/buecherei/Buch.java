
package com.example.buecherei;

public class Buch {

    private String autor;
    private String titel;
    private String isbn;

    // Standard-Konstruktor
    public Buch() {}

    // Einfacher Konstruktor
    public Buch(String autor, String titel, String isbn) {
        this.autor = autor;
        this.titel = titel;
        this.isbn = isbn;
    }

    public String getAutor() { return autor; }
    public String getTitel() { return titel; }
    public String getIsbn() { return isbn; }
}
