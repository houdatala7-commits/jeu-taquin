# 🧩 Jeu du Taquin

Jeu du taquin en Java avec interface graphique Swing, réalisé en binôme dans le cadre de la licence informatique à l'Université de Caen Normandie.

## Architecture (MVC)
- **modele** : `Grille`, `Piece`, `Trou`, et `GrilleListener` (pattern Observateur pour notifier les vues)
- **vue** : `FenetrePrincipale`, `VueGrilleGraphique`, `VueCasePiece` (Swing) et `VueConsole`
- **controleur** : `ControleurClavier` et `ControleurSouris`


![Aperçu du jeu](apercu.png)


## Lancer le jeu

Prérequis : Java (JDK) et Apache Ant.

```bash
ant run       # compile, génère le JAR et lance le jeu
```

Autres commandes :

| Commande      | Action                                         |
|---------------|------------------------------------------------|
| `ant compile` | Compile les sources                            |
| `ant jar`     | Génère le fichier JAR dans `livraison/dist/`   |
| `ant run`     | Compile, génère le JAR et exécute l'application |
| `ant clean`   | Nettoie les fichiers générés                   |

📄 Le rapport complet du projet est disponible dans [rapport.pdf](rapport.pdf).

## Technologies
Java · Swing · MVC · Pattern Observateur · Ant · Javadoc · Git

## Auteur
- TALAMALEK Nour El Houda
