package modele;

/**
 * @author MOALI &amp; TALAMALEK 

 * Représente une pièce du puzzle Taquin.
 * Chaque pièce possède une valeur, une position actuelle (x, y)
 * et une position gagnante (xGagnant, yGagnant) correspondant
 * à sa place dans la configuration résolue.
 *
 * La case vide est modélisée par la sous-classe {@link Trou}.
 */
public class Piece {

    /** Valeur affichée sur la pièce (ex: 1, 2, ..., n*m-1). */
    private final int valeur;

    /** Position actuelle en colonne (0-indexé). */
    private int x;

    /** Position actuelle en ligne (0-indexé). */
    private int y;

    /** Position gagnante en colonne. */
    private final int xGagnant;

    /** Position gagnante en ligne. */
    private final int yGagnant;

    /**
     * Construit une pièce avec sa valeur, sa position initiale et sa position gagnante.
     *
     * @param valeur    valeur numérique de la pièce
     * @param x         colonne de la position actuelle
     * @param y         ligne de la position actuelle
     * @param xGagnant  colonne de la position gagnante
     * @param yGagnant  ligne de la position gagnante
     */
    public Piece(int valeur, int x, int y, int xGagnant, int yGagnant) {
        this.valeur = valeur;
        this.x = x;
        this.y = y;
        this.xGagnant = xGagnant;
        this.yGagnant = yGagnant;
    }

    /**
     * Retourne la valeur numérique de la pièce.
     * @return la valeur de la pièce
     */
    public int getValeur() { return valeur; }

    /**
     * Retourne la colonne de la position actuelle.
     * @return la colonne actuelle (0-indexé)
     */
    public int getX() { return x; }

    /**
     * Retourne la ligne de la position actuelle.
     * @return la ligne actuelle (0-indexé)
     */
    public int getY() { return y; }

    /**
     * Retourne la colonne de la position gagnante.
     * @return la colonne gagnante (0-indexé)
     */
    public int getXGagnant() { return xGagnant; }

    /**
     * Retourne la ligne de la position gagnante.
     * @return la ligne gagnante (0-indexé)
     */
    public int getYGagnant() { return yGagnant; }

    /**
     * Déplace la pièce vers une nouvelle position.
     *
     * @param x nouvelle colonne
     * @param y nouvelle ligne
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Indique si la pièce est à sa position gagnante.
     *
     * @return true si x == xGagnant et y == yGagnant
     */
    public boolean estBienPlacee() {
        return x == xGagnant && y == yGagnant;
    }

    /**
     * Indique si cette pièce est le trou (case vide).
     * Redéfini dans la sous-classe {@link Trou}.
     *
     * @return false par défaut
     */
    public boolean estTrou() { return false; }

    @Override
    public String toString() {
        return String.valueOf(valeur);
    }
}
