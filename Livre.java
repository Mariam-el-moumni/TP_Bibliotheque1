package com.example.library.model;

public class Livre {
    private String isbn, titre, auteur;

    public Livre(String isbn, String titre, String auteur) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
    }

    public String getIsbn() { return isbn; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }

    @Override
    public String toString() {
        return "Livre{titre='" + titre + "', auteur='" + auteur + "', isbn='" + isbn + "'}";
    }
}
