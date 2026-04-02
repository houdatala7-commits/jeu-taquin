package vue;

import modele.Grille;
import modele.GrilleListener;

import java.util.Scanner;

/**
 * @author MOALI &amp; TALAMALEK 

 * Vue et contrôleur en ligne de commande du jeu Taquin.
 *
 * <p>Implémente {@link GrilleListener} pour être notifiée des changements
 * du modèle ({@link Grille}) et affiche la grille dans la console.</p>
 *
 * <p>Commandes disponibles :
 * <ul>
 *   <li><b>z</b> / <b>haut</b>  : déplacer la pièce du bas   vers le trou</li>
 *   <li><b>s</b> / <b>bas</b>   : déplacer la pièce du haut  vers le trou</li>
 *   <li><b>q</b> / <b>gauche</b>: déplacer la pièce de droite vers le trou</li>
 *   <li><b>d</b> / <b>droite</b>: déplacer la pièce de gauche vers le trou</li>
 *   <li><b>r</b>                : réinitialiser (configuration gagnante)</li>
 *   <li><b>n</b>                : nouvelle partie (mélange)</li>
 *   <li><b>q</b> (en dehors du jeu) / <b>quitter</b>: quitter</li>
 * </ul>
 * </p>
 */
public class VueConsole implements GrilleListener {

    private final Grille modele;
    private final Scanner scanner;
    private boolean partieTerminee;

    /**
     * Construit la vue console et l'enregistre comme observateur du modèle.
     *
     * @param modele le modèle du jeu
     */
    public VueConsole(Grille modele) {
        this.modele = modele;
        this.scanner = new Scanner(System.in);
        modele.ajouterListener(this);
    }

    // Boucle principale

    /**
     * Lance la boucle de jeu en ligne de commande.
     * S'arrête lorsque le joueur saisit "quitter" ou lorsque la partie est gagnée.
     */
    public void demarrer() {
        afficherAide();
        afficherGrille();

        while (true) {
            System.out.print("Commande > ");
            String cmd = scanner.nextLine().trim().toLowerCase();

            switch (cmd) {
                case "z":
                    // Z = la pièce EN DESSOUS du trou monte vers lui
                    modele.deplacerVersTrou(modele.getTrou().getX(), modele.getTrou().getY() + 1);
                    break;
                case "s":
                    modele.deplacerVersTrou(modele.getTrou().getX(), modele.getTrou().getY() - 1);
                    break;
                case "q":
                    modele.deplacerVersTrou(modele.getTrou().getX() + 1, modele.getTrou().getY());
                    break;
                case "d":
                    modele.deplacerVersTrou(modele.getTrou().getX() - 1, modele.getTrou().getY());
                    break;
                case "r":
                    modele.reinitialiser();
                    System.out.println("Grille réinitialisée (configuration gagnante).");
                    break;
                case "n":
                    modele.nouvellePartie();
                    partieTerminee = false;
                    System.out.println("Nouvelle partie !");
                    break;
                case "quitter":
                    System.out.println("Au revoir !");
                    return;
                default:
                    System.out.println("Commande inconnue. Tapez 'aide' pour l'aide.");
            }

            if (partieTerminee) {
                System.out.println("Félicitations ! Partie gagnée en " + modele.getNbCoups() + " coups !");
                System.out.println("Tapez 'n' pour une nouvelle partie ou 'quitter' pour sortir.");
            }
        }
    }

    // Implémentation de GrilleListener

    @Override
    public void grilleModifiee() {
        afficherGrille();
    }

    @Override
    public void partieGagnee() {
        partieTerminee = true;
        // Le message de victoire est affiché dans la boucle principale
    }

    // Affichage

    /** Affiche la grille et le compteur de coups dans la console. */
    private void afficherGrille() {
        System.out.println(modele.toString());
        System.out.println("Nombre de coups : " + modele.getNbCoups());
    }

    /** Affiche l'aide des commandes. */
    private void afficherAide() {
        System.out.println("=== Taquin en ligne de commande ===");
        System.out.println("  Z : déplacer la pièce du BAS   vers le trou (trou monte)");
        System.out.println("  S : déplacer la pièce du HAUT  vers le trou (trou descend)");
        System.out.println("  Q : déplacer la pièce de DROITE vers le trou (trou va à gauche)");
        System.out.println("  D : déplacer la pièce de GAUCHE vers le trou (trou va à droite)");
        System.out.println("  R : réinitialiser (configuration gagnante)");
        System.out.println("  N : nouvelle partie");
        System.out.println("  QUITTER : quitter le jeu");
        System.out.println("=====================================\n");
    }
}
