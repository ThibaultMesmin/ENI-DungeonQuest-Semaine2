package com.eni.TpJeuHero.objet;

import com.eni.TpJeuHero.enums.TypeArme;

public class Arme implements Item {
    private String nom;
    private String description;
    private int degats;

    public Arme(String nom, String description, int degats) {
        this.nom = nom;
        this.description = description;
        this.degats = degats;
    }

    public Arme(TypeArme type) {
        this.nom = type.getNom();
        this.description = type.getDescription();
        this.degats = type.getDegats();
    }

    @Override
    public String getNom() { return nom; }

    @Override
    public String getDescription() {
        return description + " (" + degats + " dégâts)";
    }

    @Override
    public String toString() {
        return getNom() + " → " + getDescription();
    }
}
