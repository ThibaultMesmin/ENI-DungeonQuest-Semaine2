package com.eni.TpJeuHero.enums;

public enum TypePotion {

    SOIN("Potion de soin", 20, "Restaure des points de vie."),
    MANA("Potion de mana", 15, "Régénère l'énergie magique."),
    FORCE("Potion de force", 10, "Augmente temporairement la puissance d'attaque."),
    VITESSE("Potion de vitesse", 8, "Améliore les réflexes et la rapidité."),
    INVISIBILITE("Potion d'invisibilité", 0, "Rend invisible pendant un court instant."),
    POISON("Potion empoisonnée", -15, "Inflige des dégâts au buveur.");


    private final String nom;
    private final int puissance;
    private final String description;


    TypePotion(String nom, int puissance, String description) {
        this.nom = nom;
        this.puissance = puissance;
        this.description = description;
    }


    public String getNom() { return nom; }
    public int getPuissance() { return puissance; }
    public String getDescription() { return description; }


    public static TypePotion getRandom() {
        TypePotion[] values = TypePotion.values();
        int index = (int) (Math.random() * values.length);
        return values[index];
    }
}
