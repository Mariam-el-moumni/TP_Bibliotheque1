package com.example.library.service;

import com.example.library.model.Livre;
import com.example.library.model.Adherent;
import java.util.*;

public class BibliothequeService {
    private List<Livre> livres;
    private List<Adherent> adherents;

    public BibliothequeService() {
        livres = new ArrayList<>();
        adherents = new ArrayList<>();
    }

    public void ajouterLivre(Livre l) { livres.add(l); }
    public void ajouterAdherent(Adherent a) { adherents.add(a); }

    public List<Livre> getLivres() { return List.copyOf(livres); }
    public List<Adherent> getAdherents() { return List.copyOf(adherents); }
}
