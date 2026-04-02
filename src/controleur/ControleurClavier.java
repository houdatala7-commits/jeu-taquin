package controleur;

import modele.Grille;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/** 
 * Contrôleur clavier du jeu Taquin.
 *
 * @author MOALI &amp; TALAMALEK 
 * <p>Les touches suivantes déplacent la pièce adjacente au trou
 * dans la direction indiquée (du point de vue du joueur) :</p>
 * <ul>
 *   <li><b>Z</b> : déplacer la pièce qui est en bas du trou → le trou monte</li>
 *   <li><b>S</b> : déplacer la pièce qui est en haut du trou → le trou descend</li>
 *   <li><b>Q</b> : déplacer la pièce qui est à droite du trou → le trou va à gauche</li>
 *   <li><b>D</b> : déplacer la pièce qui est à gauche du trou → le trou va à droite</li>
 * </ul>
 *
 * <p>Ce contrôleur est attaché à la {@link vue.FenetrePrincipale}.</p>
 */
public class ControleurClavier extends KeyAdapter {

    private final Grille modele;

    /**
     * Construit le contrôleur clavier.
     *
     * @param modele le modèle du jeu
     */
    public ControleurClavier(Grille modele) {
        this.modele = modele;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int tx = modele.getTrou().getX();
        int ty = modele.getTrou().getY();

        switch (e.getKeyCode()) {
            case KeyEvent.VK_S:
                // La pièce DU BAS glisse vers le haut (vers le trou)
                modele.deplacerVersTrou(tx, ty + 1);
                break;
            case KeyEvent.VK_Z:
                // La pièce DU HAUT glisse vers le bas (vers le trou)
                modele.deplacerVersTrou(tx, ty - 1);
                break;
            case KeyEvent.VK_D:
                // La pièce DE DROITE glisse vers la gauche (vers le trou)
                modele.deplacerVersTrou(tx + 1, ty);
                break;
            case KeyEvent.VK_Q:
                // La pièce DE GAUCHE glisse vers la droite (vers le trou)
                modele.deplacerVersTrou(tx - 1, ty);
                break;
            default:
                break;
        }
    }
}
