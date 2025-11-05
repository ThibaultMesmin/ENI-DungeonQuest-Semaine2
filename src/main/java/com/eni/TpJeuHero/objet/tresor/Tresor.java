package com.eni.TpJeuHero.objet.tresor;

import com.eni.TpJeuHero.objet.Item;
import com.eni.TpJeuHero.objet.tresor.etat.EtatFerme;
import lombok.Getter;
import lombok.Setter;

/**
 * -------------------------------------------
 * Classe Trésor (implémente le pattern Factory)
 * -------------------------------------------
 * Un trésor est un objet spécial qui peut contenir :
 *  - une arme
 *  - une potion
 *  - une clé
 *  - ou rien (coffre vide)
 *
 * Le contenu est lui-même un Item, ce qui permet
 * d'utiliser n'importe quel objet du jeu à l'intérieur.
 */
@Getter
@Setter
public class Tresor implements Item {


    private String rarete; // Niveau de rareté
    private Item contenu;
    private EtatTresor etat;

    public Tresor(String rarete, Item contenu) {
        this.rarete = rarete;
        this.contenu = contenu;
        this.etat = new EtatFerme(); // etat initial fermé
    }

    public String examiner() { return etat.examiner(this); }
    public String ouvrir(Item cle) { return etat.ouvrir(this, cle); }
    public Item prendre() {
        return etat.prendre(this);
    }

    // Nom du trésor affiché dans le jeu
    @Override
    public String getNom() {
        return "Trésor " + rarete;
    }

    // Description dynamique selon le contenu
    @Override
    public String getDescription() {
        if (contenu == null) {
            return "Zut le coffre est vide !";
        }
        return "Le coffre contient : " + contenu.getNom() + " → " + contenu.getDescription();
    }

    @Override
    public String toString() {
        return "Un coffre a été trouvé!";
    }
}
