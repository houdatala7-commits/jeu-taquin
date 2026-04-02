package vue;

import controleur.ControleurSouris;
import modele.Grille;
import modele.GrilleListener;
import modele.Piece;

import javax.swing.*;
import java.awt.*;

/**
 * @author MOALI &amp; TALAMALEK 

 * Vue graphique (Swing) de la grille de Taquin.
 *
 * <p>Ce panneau affiche la grille sous forme de {@link VueCasePiece},
 * implémente {@link GrilleListener} pour se rafraîchir automatiquement
 * lorsque le modèle change, et installe le {@link ControleurSouris}
 * sur chaque case pour gérer les clics.</p>
 */
public class VueGrilleGraphique extends JPanel implements GrilleListener {

    /** Le modèle du jeu observé par cette vue. */
    private final Grille modele;
    /** Tableau des composants graphiques, indexé par [colonne][ligne]. */
    private final VueCasePiece[][] casesVue;

    /**
     * Construit la vue graphique et s'enregistre auprès du modèle.
     *
     * @param modele le modèle du jeu
     */
    public VueGrilleGraphique(Grille modele) {
        this.modele = modele;
        modele.ajouterListener(this);

        int cols = modele.getNbColonnes();
        int lignes = modele.getNbLignes();
        casesVue = new VueCasePiece[cols][lignes];

        setLayout(new GridLayout(lignes, cols, 4, 4));
        setBackground(new Color(20, 20, 30));
        setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        // Instanciation des composants et du contrôleur souris
        ControleurSouris ctrl = new ControleurSouris(modele, this);
        for (int y = 0; y < lignes; y++) {
            for (int x = 0; x < cols; x++) {
                VueCasePiece vcp = new VueCasePiece(modele.getPiece(x, y));
                casesVue[x][y] = vcp;
                // Le contrôleur gère clics et survols
                vcp.addMouseListener(ctrl);
                vcp.addMouseMotionListener(ctrl);
                add(vcp);
            }
        }
    }

    // Implémentation de GrilleListener

    /**
     * Synchronise les composants graphiques avec l'état du modèle.
     * Appelé après chaque modification (déplacement, mélange, réinitialisation).
     */
    @Override
    public void grilleModifiee() {
        int cols = modele.getNbColonnes();
        int lignes = modele.getNbLignes();
        for (int y = 0; y < lignes; y++) {
            for (int x = 0; x < cols; x++) {
                casesVue[x][y].setPiece(modele.getPiece(x, y));
            }
        }
        repaint();
    }

    @Override
    public void partieGagnee() {
        // La fenêtre parente gère l'affichage du message de victoire
    }

    // Accès aux composants
    // ------------------------------------------------------------------------

    /**
     * Retourne le composant graphique à la position (x, y).
     *
     * @param x colonne
     * @param y ligne
     * @return le composant {@link VueCasePiece} correspondant
     */
    public VueCasePiece getCase(int x, int y) {
        return casesVue[x][y];
    }

    /**
     * Trouve et retourne le composant graphique associé à une pièce donnée.
     *
     * @param piece la pièce recherchée
     * @return la VueCasePiece correspondante, ou null si non trouvée
     */
    public VueCasePiece getVuePour(Piece piece) {
        for (int y = 0; y < modele.getNbLignes(); y++) {
            for (int x = 0; x < modele.getNbColonnes(); x++) {
                if (casesVue[x][y].getPiece() == piece) return casesVue[x][y];
            }
        }
        return null;
    }
}
