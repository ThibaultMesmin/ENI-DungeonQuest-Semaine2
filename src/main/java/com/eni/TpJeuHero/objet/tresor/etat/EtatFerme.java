// EtatFerme.java
package com.eni.TpJeuHero.objet.tresor.etat;

import com.eni.TpJeuHero.objet.*;
import com.eni.TpJeuHero.objet.tresor.EtatTresor;
import com.eni.TpJeuHero.objet.tresor.Tresor;

public class EtatFerme implements EtatTresor {
    @Override public String nom() { return "FERMÉ"; }

    @Override
    public String examiner(Tresor t) {
        return "Trésor " + t.getRarete() + " (FERMÉ)";
    }

    @Override
    public String ouvrir(Tresor t, Item cle) {
        if (cle instanceof Cle) {
            t.setEtat(new EtatOuvert());
            return "Vous ouvrez le coffre avec une clé. (→ OUVERT)";
        }
        return "le coffre est fermé il vous faut une clé !";
    }

    @Override
    public Item prendre(Tresor t) { return null; }
}
