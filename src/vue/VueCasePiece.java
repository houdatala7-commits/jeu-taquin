package vue;

import modele.Piece;

import javax.swing.*;
import java.awt.*;

/**
 * @author MOALI &amp; TALAMALEK 

 * Composant graphique représentant une case (pièce ou trou) dans la grille.
 *
 * <p>Ce composant est un simple {@link JPanel} dont l'apparence varie selon que
 * la case est le trou, une pièce déplaçable survolée, ou une pièce normale.</p>
 */
public class VueCasePiece extends JPanel {

    /** Couleur de fond générale (non utilisée directement). */
    private static final Color COULEUR_FOND         = new Color(240, 240, 245);
    /** Couleur d'une pièce normale (mal placée). */
    private static final Color COULEUR_PIECE         = new Color(60, 100, 200);
    /** Couleur d'une pièce déplaçable survolée par la souris. */
    private static final Color COULEUR_DEPLACABLE    = new Color(30, 180, 80);
    /** Couleur d'une pièce à sa position gagnante. */
    private static final Color COULEUR_BIEN_PLACEE   = new Color(34, 139, 34);
    /** Couleur de la case vide (trou). */
    private static final Color COULEUR_TROU          = new Color(30, 30, 40);
    /** Couleur du texte affiché sur les pièces. */
    private static final Color COULEUR_TEXTE         = Color.WHITE;

    /** La pièce du modèle associée à ce composant graphique. */
    private Piece piece;
    /** Indique si la souris survole actuellement ce composant. */
    private boolean survole;

    /**
     * Construit un composant pour la pièce donnée.
     *
     * @param piece la pièce à afficher (peut être le trou)
     */
    public VueCasePiece(Piece piece) {
        this.piece = piece;
        this.survole = false;
        setPreferredSize(new Dimension(80, 80));
        setBorder(BorderFactory.createLineBorder(new Color(20, 20, 30), 2));
    }

    /**
     * Met à jour la pièce affichée par ce composant et redessine.
     *
     * @param p la nouvelle pièce
     */
    public void setPiece(Piece p) {
        this.piece = p;
        repaint();
    }

    /**
     * Retourne la pièce actuellement affichée par ce composant.
     * @return la pièce associée
     */
    public Piece getPiece() { return piece; }

    /**
     * Indique si la souris survole ce composant (pour l'effet de highlight).
     *
     * @param survole true si survolé
     */
    public void setSurvole(boolean survole) {
        this.survole = survole;
        repaint();
    }

    // Dessin personnalisé

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth(), h = getHeight();

        if (piece.estTrou()) {
            // Case vide : fond sombre, aucun texte
            g2.setColor(COULEUR_TROU);
            g2.fillRoundRect(2, 2, w - 4, h - 4, 12, 12);
        } else {
            // Couleur de fond selon l'état :
            // survol (déplaçable) > bien placée > normale
            Color fond;
            if (survole) {
                fond = COULEUR_DEPLACABLE;
            } else if (piece.estBienPlacee()) {
                fond = COULEUR_BIEN_PLACEE;
            } else {
                fond = COULEUR_PIECE;
            }
            g2.setColor(fond);
            g2.fillRoundRect(2, 2, w - 4, h - 4, 12, 12);

            // Léger reflet en haut
            g2.setColor(new Color(255, 255, 255, 40));
            g2.fillRoundRect(4, 4, w - 8, (h - 8) / 2, 10, 10);

            // Texte centré
            g2.setColor(COULEUR_TEXTE);
            int taille = (w < 60) ? 16 : 22;
            g2.setFont(new Font("SansSerif", Font.BOLD, taille));
            FontMetrics fm = g2.getFontMetrics();
            String txt = String.valueOf(piece.getValeur());
            int tx = (w - fm.stringWidth(txt)) / 2;
            int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(txt, tx, ty);
        }
    }
}
