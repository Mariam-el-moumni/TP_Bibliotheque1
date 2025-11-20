package com.example.library.app;

import com.example.library.model.Livre;
import com.example.library.model.Adherent;
import com.example.library.service.BibliothequeService;

public class MainLibraryApp {
    public static void main(String[] args) {
        BibliothequeService bs = new BibliothequeService();

        bs.ajouterLivre(new Livre("123", "Java Basics", "Alice"));
        bs.ajouterLivre(new Livre("456", "OOP avancé", "Bob"));

        bs.ajouterAdherent(new Adherent("1", "Charlie", "c@mail.com"));
        bs.ajouterAdherent(new Adherent("2", "David", "d@mail.com"));

        System.out.println(bs.getLivres());
        System.out.println(bs.getAdherents());
    }
}
