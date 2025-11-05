# 🏰 DungeonQuest - Livre dont vous êtes le héros - ENI semaine 2

## 🎮 Description

DungeonQuest est une application Java en mode console inspirée des livres dont vous êtes le héros. Le joueur explore un petit donjon composé de plusieurs salles, interagit avec des objets (armes, potions, trésors, etc.) et prend des décisions pour progresser.

Ce projet met en œuvre plusieurs **Design Patterns de création** (Factory Method, Abstract Factory, Builder, Prototype, Singleton) et **State Pattern** pour illustrer une architecture extensible et propre.

---

## 🚀 Démarrage du jeu

### ✅ Prérequis

- Java 17 ou plus
- Gradle installé (ou utiliser le wrapper fourni)

### ▶️ Lancer le jeu

Dans le terminal, à la racine du projet :

```bash
./gradlew run
```

---

## 🧭 Fonctionnement

- Un premier texte s'affiche en console au lancement
- Le donjon est généré automatiquement
- Chaque salle peut contenir un objet généré aléatoirement
- Le joueur peut :
    - Entrer dans une salle
    - Examiner ou ramasser un objet
    - Se déplacer vers une autre salle

---

## 🧱 Architecture

- Création des objets via `Factory Method` et `Abstract Factory`
- Objets complexes (ex. armes enchantées) via `Builder`
- Clonage d’objets via `Prototype`
- Configuration centralisée via `Singleton`
- États des trésors gérés par `State Pattern` (Fermé, Ouvert, Vide)

---

## 📁 Structure du projet

```
src/
├── main/
│   ├── java/
│   │   └── com.eni.TpJeuObjet/
│   │       ├── enums/
│   │       ├── factory/
│   │       ├── objet/
│   │       ├── user/
```

---

## 🧪 Exemple d’interaction

- Le joueur entre dans une salle
- Un coffre a été trouvé
- Le coffre est fermé il vous faut une clé !

---