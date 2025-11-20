package com.example.library.model;

public class Adherent {
    private String id, nom, mail;

    public Adherent(String id, String nom, String mail) {
        this.id = id;
        this.nom = nom;
        this.mail = mail;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getMail() { return mail; }

    @Override
    public String toString() {
        return "Adherent{nom='" + nom + "', mail='" + mail + "', id='" + id + "'}";
    }
}
