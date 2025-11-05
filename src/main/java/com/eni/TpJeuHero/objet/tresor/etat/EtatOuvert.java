package com.eni.TpJeuHero.objet.tresor.etat;

import com.eni.TpJeuHero.objet.Item;
import com.eni.TpJeuHero.objet.tresor.EtatTresor;
import com.eni.TpJeuHero.objet.tresor.Tresor;

public class EtatOuvert implements EtatTresor {

    @Override
    public String nom() { return "OUVERT"; }

    @Override
    public String examiner(Tresor tresor) {
        Item c = tresor.getContenu();
        return (c == null)
                ? "Le coffre est ouvert… mais vide."
                : "Le coffre est ouvert : " + c.getNom();
    }

    @Override
    public String ouvrir(Tresor tresor, Item outil) {
        return "Le coffre est déjà ouvert.";
    }

    @Override
    public Item prendre(Tresor tresor) {
        Item c = tresor.getContenu();
        if (c == null) return null;
        tresor.setContenu(null);
        tresor.setEtat(new EtatVide());
        return c;
    }
}
