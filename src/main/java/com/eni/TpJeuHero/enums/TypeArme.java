package com.eni.TpJeuHero.enums;

import lombok.Getter;

@Getter
public enum TypeArme {
    EPEE_COURTE("Épée courte", 10, "Une épée en acier basique "),
    EPEE_LONGUE("Épée longue", 20, "Acier premium bien équilibré "),
    HACHE("Hache de guerre", 25, "Arme lourde et puissante "),
    DAGUE("Dague", 7, "Petite lame rapide mais peu puissante "),
    ARC("Arc long", 15, "Permet d’attaquer à distance ");

    private final String nom;
    private final int degats;
    private final String description;

    TypeArme(String nom, int degats, String description) {
        this.nom = nom;
        this.degats = degats;
        this.description = description;
    }

    public String getNom() { return nom; }
    public int getDegats() { return degats; }
    public String getDescription() { return description; }

    public static TypeArme getRandom() {
        TypeArme[] values = TypeArme.values();
        int index = (int) (Math.random() * values.length);
        return values[index];
    }
}
