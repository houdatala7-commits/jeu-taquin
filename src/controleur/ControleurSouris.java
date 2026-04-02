package controleur;

import modele.Grille;
import modele.Piece;
import vue.VueCasePiece;
import vue.VueGrilleGraphique;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** 
 * Contrôleur souris du jeu Taquin.
 *
 * @author MOALI &amp; TALAMALEK 
 * <p>Gère deux interactions :
 * <ul>
 *   <li><b>Clic</b> sur une pièce déplaçable → demande au modèle de la déplacer.</li>
 *   <li><b>Survol</b> d'une pièce déplaçable → la met en surbrillance verte
 *       (extension 1 du sujet).</li>
 * </ul>
 * </p>
 *
 * <p>Ce contrôleur est instancié par {@link vue.VueGrilleGraphique} et ajouté
 * à chaque {@link VueCasePiece}.</p>
 */
public class ControleurSouris extends MouseAdapter {

    private final Grille modele;
    private final VueGrilleGraphique vueGrille;

    /** Dernière pièce survolée (pour retirer le highlight lors du départ). */
    private VueCasePiece derniereCase;

    /**
     * Construit le contrôleur souris.
     *
     * @param modele    le modèle du jeu
     * @param vueGrille la vue graphique (pour retrouver les composants)
     */
    public ControleurSouris(Grille modele, VueGrilleGraphique vueGrille) {
        this.modele = modele;
        this.vueGrille = vueGrille;
    }

    // Gestion du clic

    @Override
    public void mouseClicked(MouseEvent e) {
        VueCasePiece vcp = (VueCasePiece) e.getSource();
        Piece piece = vcp.getPiece();
        if (!piece.estTrou()) {
            modele.deplacerVersTrou(piece.getX(), piece.getY());
        }
        // On redonne le focus à la fenêtre pour que les touches clavier fonctionnent
        vcp.getTopLevelAncestor().requestFocus();
    }

    // Gestion du survol (extension 1 : highlight des pièces déplaçables)

    @Override
    public void mouseEntered(MouseEvent e) {
        VueCasePiece vcp = (VueCasePiece) e.getSource();
        Piece piece = vcp.getPiece();
        if (!piece.estTrou() && modele.estDeplacable(piece.getX(), piece.getY())) {
            vcp.setSurvole(true);
            derniereCase = vcp;
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        VueCasePiece vcp = (VueCasePiece) e.getSource();
        vcp.setSurvole(false);
        if (derniereCase == vcp) derniereCase = null;
    }
}
