package com.eni.TpJeuHero;

import com.eni.TpJeuHero.factory.FabriquerObjet;
import com.eni.TpJeuHero.user.User;
import com.eni.TpJeuHero.objet.*;
import com.eni.TpJeuHero.objet.tresor.Tresor;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpJeuHeroApplication {
    public static void main(String[] args) {
        Item potion = FabriquerObjet.creer("potion");
        Item arme   = FabriquerObjet.creer("arme");
        Tresor tresor = (Tresor) FabriquerObjet.creer("tresor");

        // Inventaire du joueur
        User user = new User();
        user.ajouter(potion); // test ajout d'un objet dans l'inventaire
        user.ajouter(arme); // test ajout d'un objet dans l'inventaire 2
        System.out.println("----------------------------");

        // Affichages
        System.out.println(tresor); // coffre trouvé
        System.out.println(tresor.examiner());
        System.out.println(tresor.ouvrir(user.prendreCle()));
        System.out.println("----------------------------");

        // clé trouvé + ajout inventaire
        Item cle = FabriquerObjet.creer("cle");
        user.ajouter(cle);

        // ouvrir coffre avec clé trouvé
        System.out.println(tresor.ouvrir(user.prendreCle()));
        System.out.println(tresor.examiner());

        //ajout à l'inventaire
        Item loot = tresor.prendre();
        System.out.println(loot != null
                ? "Vous obtenez : " + loot.getNom() + loot.getDescription()
                : "Le coffre ne contenait rien.");
        System.out.println(tresor.examiner());
    }
}

