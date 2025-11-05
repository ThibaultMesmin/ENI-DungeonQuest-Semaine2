package com.eni.TpJeuHero.objet;

/**
 * Représente le contrat commun à tous les objets du jeu.
 *
 * Chaque objet (Arme, Potion, Clé, Trésor, etc.) doit pouvoir fournir :
 *   - un nom (getNom)
 *   - une description (getDescription)
 */

public interface Item {
    String getNom();
    String getDescription();
}

