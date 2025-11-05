package com.eni.TpJeuHero.objet;

import com.eni.TpJeuHero.enums.TypePotion;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Potion implements Item {
    private final String nom;
    private final String description;
    private final int puissance;

    public Potion(String nom, String description,  int puissance) {
        this.nom = nom;
        this.description = description;
        this.puissance = puissance;
    }

    public Potion(TypePotion typePotion) {
        this.nom = typePotion.getNom();
        this.description = typePotion.getDescription();
        this.puissance = typePotion.getPuissance();
    }

    @Override
    public String toString() {
        return switch (this.nom) {
            case "Potion de soin" -> nom + " -> " + description + " -> " + puissance + " PV";
            case "Potion de mana" -> nom + " -> " + description + " -> " + puissance + " point d'énergie'";
            case "Potion de force" -> nom + " -> " + description + " -> " + puissance + " point de puissance";
            case "Potion de vitesse" -> nom + " -> " + description + " -> " + puissance + " point de rapidité";
            case "Potion empoisonnée" -> nom + " -> " + description + " -> " + puissance + " point de vie";
            case "Potion d'invisibilité" -> nom + " -> " + description + " -> " + puissance + "seconde d'invisibilité";
            default -> null;
        };
    };

}
