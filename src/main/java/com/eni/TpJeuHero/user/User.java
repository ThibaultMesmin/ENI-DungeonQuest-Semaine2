package com.eni.TpJeuHero.user;

import com.eni.TpJeuHero.objet.Cle;
import com.eni.TpJeuHero.objet.Item;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final List<Item> inventaire = new ArrayList<>();

    public void ajouter(Item item) {
        inventaire.add(item);
        System.out.println(item.getNom() + " a été ajouté à l'inventaire");
    }

    public boolean possedeCle() {
        return inventaire.stream().anyMatch(i -> i instanceof Cle);
    }

    // retourne la clé utilisée et la retire de l'inventaire
    public Cle prendreCle() {
        for (int i = 0; i < inventaire.size(); i++) {
            Item item = inventaire.get(i);
            // si mon item est bien une clé
            if (item instanceof Cle cle) {
                inventaire.remove(i);
                return cle;
            }
        }
        return null;
    }
}

