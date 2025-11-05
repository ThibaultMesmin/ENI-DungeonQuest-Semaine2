package com.eni.TpJeuHero.objet.tresor.etat;

import com.eni.TpJeuHero.objet.Item;
import com.eni.TpJeuHero.objet.tresor.EtatTresor;
import com.eni.TpJeuHero.objet.tresor.Tresor;

public class EtatVide implements EtatTresor {

    @Override public String nom() { return "VIDE"; }

    @Override
    public String examiner(Tresor tresor) {
        return "Le coffre est VIDE.";
    }

    @Override
    public String ouvrir(Tresor tresor, Item cle) {
        return "Il est ouvert… et vide.";
    }

    @Override
    public Item prendre(Tresor tresor) {
        return null;
    }
}

