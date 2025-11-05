package com.eni.TpJeuHero.factory;

import com.eni.TpJeuHero.enums.TypePotion;
import com.eni.TpJeuHero.objet.*;
import com.eni.TpJeuHero.enums.TypeArme;
import com.eni.TpJeuHero.objet.tresor.Tresor;

public class FabriquerObjet {

    public static Item creer(String type) {
        if (type == null) {
            return null;
        } else {
            return switch (type.toLowerCase()) {
                case "potion" -> new Potion(TypePotion.getRandom());
                case "arme" -> new Arme(TypeArme.getRandom());
                case "cle", "clé" ->
                        new Cle("Clé rouillée", "Ouvre peut-être une porte..."); // TO DO: différente clés + aléatoire
                case "tresor" -> new Tresor("rare", new Arme(TypeArme.getRandom())); // TO DO: objet aléatoire

                default -> null;
            };
        }
    }
}
