import modele.Grille;
import vue.FenetrePrincipale;
import vue.VueConsole;

import javax.swing.*;
import java.util.Scanner;

/**
 * @author MOALI &amp; TALAMALEK 

 * Point d'entrée de l'application Taquin.
 *
 * <p>Au démarrage, demande à l'utilisateur la taille de la grille :
 * via une boîte de dialogue Swing en mode graphique,
 * ou via la console en mode texte.</p>
 *
 * <p>Usage optionnel en arguments :
 * <pre>
 *   java Main console   → mode ligne de commande
 * </pre>
 * </p>
 */
public class Main {

    public static void main(String[] args) {
        boolean modeConsole = args.length > 0 && args[0].equalsIgnoreCase("console");

        if (modeConsole) {
            // --- Mode console : saisie au clavier ---
            int[] taille = demanderTailleConsole();
            Grille modele = new Grille(taille[0], taille[1]);
            VueConsole vue = new VueConsole(modele);
            vue.demarrer();
        } else {
            // --- Mode graphique : boîte de dialogue Swing ---
            SwingUtilities.invokeLater(() -> {
                int[] taille = demanderTailleGraphique();
                if (taille == null) {
                    // L'utilisateur a annulé
                    System.exit(0);
                }
                Grille modele = new Grille(taille[0], taille[1]);
                new FenetrePrincipale(modele);
            });
        }
    }

    // Demande de taille — mode graphique

    /**
     * Affiche une boîte de dialogue pour choisir la taille de la grille.
     * Redemande tant que les valeurs saisies sont invalides.
     *
     * @return tableau {lignes, colonnes}, ou null si l'utilisateur annule
     */
    private static int[] demanderTailleGraphique() {
        while (true) {
            // Panneau de saisie avec deux spinners
            JSpinner spinnerLignes   = new JSpinner(new SpinnerNumberModel(4, 2, 10, 1));
            JSpinner spinnerColonnes = new JSpinner(new SpinnerNumberModel(4, 2, 10, 1));

            JPanel panneau = new JPanel();
            panneau.setLayout(new BoxLayout(panneau, BoxLayout.Y_AXIS));
            panneau.add(new JLabel("Nombre de lignes (2–10) :"));
            panneau.add(spinnerLignes);
            panneau.add(Box.createVerticalStrut(8));
            panneau.add(new JLabel("Nombre de colonnes (2–10) :"));
            panneau.add(spinnerColonnes);

            int choix = JOptionPane.showConfirmDialog(
                    null,
                    panneau,
                    "Taquin – Choisissez la taille de la grille",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (choix != JOptionPane.OK_OPTION) return null; // annulation

            int lignes   = (int) spinnerLignes.getValue();
            int colonnes = (int) spinnerColonnes.getValue();

            if (lignes >= 2 && colonnes >= 2) {
                return new int[]{lignes, colonnes};
            }
            // Ne devrait pas arriver grâce aux spinners, mais sécurité
            JOptionPane.showMessageDialog(null,
                    "La grille doit avoir au moins 2 lignes et 2 colonnes.",
                    "Valeur invalide", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Demande de taille — mode console

    /**
     * Demande la taille de la grille via la console.
     * Redemande tant que les valeurs sont invalides.
     *
     * @return tableau {lignes, colonnes}
     */
    private static int[] demanderTailleConsole() {
        Scanner sc = new Scanner(System.in);
        int lignes = 0, colonnes = 0;

        System.out.println("=== Taquin ===");
        while (lignes < 2) {
            System.out.print("Nombre de lignes (minimum 2) : ");
            try { lignes = Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { lignes = 0; }
            if (lignes < 2) System.out.println("Valeur invalide, réessayez.");
        }
        while (colonnes < 2) {
            System.out.print("Nombre de colonnes (minimum 2) : ");
            try { colonnes = Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { colonnes = 0; }
            if (colonnes < 2) System.out.println("Valeur invalide, réessayez.");
        }
        return new int[]{lignes, colonnes};
    }
}
