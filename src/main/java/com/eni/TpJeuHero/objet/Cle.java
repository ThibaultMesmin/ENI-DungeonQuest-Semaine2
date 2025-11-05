package com.eni.TpJeuHero.objet;

import lombok.*;

/**
 * Entité "Clé" — implémente Item pour être manipulée de façon uniforme.
 */
@Getter @Setter
public class Cle implements Item {

    private String nom;
    private String description;

    public Cle(String nom, String description) {
        this.description = description;
        this.nom = nom;
    }

    @Override
    public String toString() {
        return getNom() + " → " + getDescription();
    }
}
