# 🧩 Jeu du Taquin

Jeu du taquin en Java avec interface graphique Swing, réalisé en binôme dans le cadre de la licence informatique à l'Université de Caen Normandie.

## Architecture (MVC)
- **modele** : `Grille`, `Piece`, `Trou`, et `GrilleListener` (pattern Observateur pour notifier les vues)
- **vue** : `FenetrePrincipale`, `VueGrilleGraphique`, `VueCasePiece` (Swing) et `VueConsole`
- **controleur** : `ControleurClavier` et `ControleurSouris`

## Lancer le jeu
Avec Ant :
    ant

Ou à la main :
    javac -d build $(find src -name "*.java")
    java -cp build Main

## Technologies
Java · Swing · MVC · Pattern Observateur · Ant · Javadoc · Git

## Auteurs
- TALAMALEK Nour El Houda
