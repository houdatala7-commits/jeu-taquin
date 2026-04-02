package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @author MOALI &amp; TALAMALEK 

 * Modèle de jeu du Taquin.
 *
 * <p>La grille contient {@code nbLignes * nbColonnes - 1} pièces numérotées
 * de 1 à {@code nbLignes * nbColonnes - 1}, plus un {@link Trou} (case vide).
 * La configuration gagnante place les pièces en ordre croissant de gauche à
 * droite, de haut en bas, avec le trou en bas à droite.</p>
 *
 * <p>Ce modèle est totalement indépendant de l'interface graphique (MVC strict).
 * Les vues s'enregistrent via {@link #ajouterListener(GrilleListener)} et sont
 * notifiées à chaque changement d'état.</p>
 */
public class Grille {



    /** Nombre de lignes de la grille. */
    private final int nbLignes;

    /** Nombre de colonnes de la grille. */
    private final int nbColonnes;

    /**
     * Tableau 2D des pièces indexé par [colonne][ligne] (x, y).
     * {@code cases[x][y]} contient la pièce à la colonne x, ligne y.
     */
    private Piece[][] cases;

    /** Référence directe vers le trou pour y accéder rapidement. */
    private Trou trou;

    /** Nombre de coups joués depuis le début de la partie. */
    private int nbCoups;

    /** Observateurs à notifier lors de chaque modification. */
    private final List<GrilleListener> listeners = new ArrayList<>();

    /** Source d'aléatoire pour le mélange. */
    private final Random random = new Random();

    /**  Directions possibles : haut, bas, gauche, droite */ 
    private final int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

    

    /**
     * Construit une grille de {@code nbLignes} lignes et {@code nbColonnes} colonnes,
     * l'initialise en configuration gagnante, puis la mélange.
     *
     * @param nbLignes   nombre de lignes   (>= 2)
     * @param nbColonnes nombre de colonnes (>= 2)
     */
    public Grille(int nbLignes, int nbColonnes) {
        this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
        initialiserGrille();
        melanger();
    }

    // Initialisation

    /**
     * Place les pièces en configuration gagnante :
     * 1, 2, 3, … de gauche à droite / haut en bas, trou en bas à droite.
     * Remet également le compteur de coups à zéro.
     */
    private void initialiserGrille() {
        cases = new Piece[nbColonnes][nbLignes];
        nbCoups = 0;
        int valeur = 1;
        for (int y = 0; y < nbLignes; y++) {
            for (int x = 0; x < nbColonnes; x++) {
                if (y == nbLignes - 1 && x == nbColonnes - 1) {
                    // derniere case  = trou
                    trou = new Trou(x, y, nbColonnes - 1, nbLignes - 1);
                    cases[x][y] = trou;
                } else {
                    // La position gagnante d'une pièce de valeur v (1-indexé) est :
                    //   xGagnant = (v-1) % nbColonnes formules mathematiquefacile a calculer 
                    //   yGagnant = (v-1) / nbColonnes
                    int xG = (valeur - 1) % nbColonnes;
                    int yG = (valeur - 1) / nbColonnes;
                    cases[x][y] = new Piece(valeur, x, y, xG, yG);
                    valeur++;
                }
            }
        }
    }

    
    // Mélange (eviter les les Taquin impossible a résoudre )

    /**
     * Mélange la grille en effectuant un grand nombre de déplacements aléatoires
     * valides à partir de la configuration gagnante.
     *
     * <p><strong>Pourquoi cette méthode garantit la solvabilité :</strong>
     * En ne faisant que des mouvements légaux (glissement vers le trou),
     * on reste toujours dans l'ensemble des configurations accessibles depuis
     * la configuration résolue. Tout état atteint ainsi est donc soluble par
     * définition — il suffit de « rejouer à l'envers ».</p>
     *
     * <p>Un mélange par permutation aléatoire du tableau aurait ~50 % de chances
     * de produire une configuration insoluble (parité des permutations), d'où ce
     * choix de mélange par glissements.</p>
     *
     * @see #deplacerVersTrou(int, int)
     */
    private void melanger() {
        // Nombre de glissements : au moins 200 * taille pour bien brouiller
        int nbMouvements = Math.max(500, 200 * nbLignes * nbColonnes);
        int dernierDx = 0, dernierDy = 0;  // évite de revenir immédiatement en arrière pour assurer les deplacement du trou 

        

        for (int i = 0; i < nbMouvements; i++) {
            // Construire la liste des voisins déplaçables 
            List<int[]> voisinsValides = new ArrayList<>();
            for (int[] d : directions) {
                int nx = trou.getX() + d[0];
                int ny = trou.getY() + d[1];
                if (estDansGrille(nx, ny) && !(d[0] == -dernierDx && d[1] == -dernierDy)) {
                    voisinsValides.add(new int[]{nx, ny, d[0], d[1]});
                }
            }

            int[] choix = voisinsValides.get(random.nextInt(voisinsValides.size()));
            // Glissement direct sans notifier les listeners 
            echangerAvecTrou(choix[0], choix[1]);
            dernierDx = choix[2];
            dernierDy = choix[3];
        }
    }

    // Actions sur les pieces 

    /**
     * Tente de déplacer la pièce à la position (x, y) vers le trou.
     * Le déplacement n'est possible que si (x, y) est adjacent au trou.
     *
     * @param x colonne de la pièce à déplacer
     * @param y ligne   de la pièce à déplacer
     * @return true si le déplacement a été effectué, false sinon
     */
    public boolean deplacerVersTrou(int x, int y) {
        if (!estDeplacable(x, y)) return false;
        echangerAvecTrou(x, y);
        nbCoups++;
        notifierListeners();
        if (estGagnee()) notifierVictoire();
        return true;
    }

    /**
     * Remet la grille en configuration gagnante et notifie les vues.
     * Utile pour le bouton "Réinitialiser" de l'interface graphique.
     */
    public void reinitialiser() {
        initialiserGrille();
        notifierListeners();
    }

    /**
     * Lance une nouvelle partie : remet la grille en configuration gagnante
     * puis la mélange de nouveau.
     */
    public void nouvellePartie() {
        initialiserGrille();
        melanger();
        notifierListeners();
    }

    // Requêtes sur l'état


    /**
     * Indique si la pièce à (x, y) peut être déplacée vers le trou,
     * c'est-à-dire si elle est directement adjacente (pas en diagonale).
     *
     * @param x colonne
     * @param y ligne
     * @return true si (x, y) est adjacent au trou
     */
    public boolean estDeplacable(int x, int y) {
        if (!estDansGrille(x, y) || cases[x][y].estTrou()) return false;
        int tx = trou.getX(), ty = trou.getY();
        return (Math.abs(x - tx) + Math.abs(y - ty)) == 1;
    }

    /**
     * Indique si la grille est dans la configuration gagnante
     * (toutes les pièces à leur place gagnante).
     *
     * @return true si la partie est gagnée
     */
    public boolean estGagnee() {
        for (int y = 0; y < nbLignes; y++) {
            for (int x = 0; x < nbColonnes; x++) {
                if (!cases[x][y].estBienPlacee()) return false;
            }
        }
        return true;
    }

    // Accesseurs

    /** @return le nombre de lignes */
    public int getNbLignes() { return nbLignes; }

    /** @return le nombre de colonnes */
    public int getNbColonnes() { return nbColonnes; }

    /** @return le nombre de coups joués */
    public int getNbCoups() { return nbCoups; }

    /**
     * Retourne la pièce à la position (x, y).
     *
     * @param x colonne (0-indexé)
     * @param y ligne   (0-indexé)
     * @return la pièce, ou null si hors limites
     */
    public Piece getPiece(int x, int y) {
        if (!estDansGrille(x, y)) return null;
        return cases[x][y];
    }

    /** @return la référence directe vers le trou */
    public Trou getTrou() { return trou; }

    // Gestion des listeners (pattern Observer)

    /**
     * Enregistre un observateur auprès du modèle.
     *
     * @param l l'observateur à ajouter
     */
    public void ajouterListener(GrilleListener l) {
        listeners.add(l);
    }

    /**
     * Supprime un observateur du modèle.
     *
     * @param l l'observateur à retirer
     */
    public void supprimerListener(GrilleListener l) {
        listeners.remove(l);
    }

    /** Notifie tous les observateurs d'une modification de la grille. */
    private void notifierListeners() {
        for (GrilleListener l : listeners) l.grilleModifiee();
    }

    /** Notifie tous les observateurs que la partie est gagnée. */
    private void notifierVictoire() {
        for (GrilleListener l : listeners) l.partieGagnee();
    }

    // Méthodes privées utilitaires

    /**
     * Échange la pièce à (x, y) avec le trou, sans incrémenter le compteur
     * et sans notifier les listeners (usage interne : mélange).
     */
    private void echangerAvecTrou(int x, int y) {
        Piece piece = cases[x][y];
        int tx = trou.getX(), ty = trou.getY();

        // Mise à jour du tableau
        cases[tx][ty] = piece;
        cases[x][y] = trou;

        // Mise à jour des positions stockées dans les objets
        piece.setPosition(tx, ty);
        trou.setPosition(x, y);
    }

    /**
     * Vérifie qu'une position (x, y) est à l'intérieur des limites de la grille.
     *
     * @param x colonne
     * @param y ligne
     * @return true si dans la grille
     */
    private boolean estDansGrille(int x, int y) {
        return x >= 0 && x < nbColonnes && y >= 0 && y < nbLignes;
    }
}
   