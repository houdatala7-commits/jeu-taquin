package modele;

/**
 * @author MOALI &amp; TALAMALEK 

 * Représente la case vide du puzzle Taquin.
 * La case vide est modélisée comme une pièce de valeur -1,
 * placée en bas à droite dans la configuration gagnante.
 *
 * Cette classe hérite de {@link Piece} et surcharge
 * {@link #estTrou()} pour retourner true.
 */
public class Trou extends Piece {

    /**
     * Construit le trou à la position initiale spécifiée.
     * La position gagnante du trou est toujours le coin inférieur droit,
     * c'est-à-dire (colonnes-1, lignes-1).
     *
     * @param x         colonne initiale du trou
     * @param y         ligne initiale du trou
     * @param xGagnant  colonne gagnante (= nbColonnes - 1)
     * @param yGagnant  ligne gagnante   (= nbLignes  - 1)
     */
    public Trou(int x, int y, int xGagnant, int yGagnant) {
        super(-1, x, y, xGagnant, yGagnant);
    }

    /**
     * Indique que cette pièce est bien le trou.
     *
     * @return true toujours
     */
    @Override
    public boolean estTrou() { return true; }

    @Override
    public String toString() {
        return " ";   // affichage d'une case vide
    }
}
