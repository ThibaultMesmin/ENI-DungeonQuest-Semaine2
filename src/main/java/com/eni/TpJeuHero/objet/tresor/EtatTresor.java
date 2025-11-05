package com.eni.TpJeuHero.objet.tresor;

import com.eni.TpJeuHero.objet.Item;

public interface EtatTresor {
    String nom();
    String examiner(Tresor tresor);
    String ouvrir(Tresor tresor, Item outil);
    Item   prendre(Tresor tresor);
}
