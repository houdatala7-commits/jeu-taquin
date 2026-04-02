package vue;

import controleur.ControleurClavier;
import modele.Grille;
import modele.GrilleListener;

import javax.swing.*;
import java.awt.*;

/**
 * @author MOALI &amp; TALAMALEK 

 * Fenêtre principale de l'application Taquin.
 *
 * <p>Assemble les différentes vues (grille graphique, compteur de coups,
 * boutons) et les attache au modèle. S'enregistre elle-même comme
 * {@link GrilleListener} pour afficher le message de victoire.</p>
 */
public class FenetrePrincipale extends JFrame implements GrilleListener {

    /** Le modèle du jeu, source de vérité pour l'état de la grille. */
    private final Grille modele;
    /** Étiquette affichant le nombre de coups joués en bas de la fenêtre. */
    private final JLabel labelCoups;
    /** Vue graphique de la grille (panneau central). */
    private final VueGrilleGraphique vueGrille;

    /**
     * Construit et affiche la fenêtre principale.
     *
     * @param modele le modèle du jeu
     */
    public FenetrePrincipale(Grille modele) {
        super("Puzzle à glissières – Taquin");
        this.modele = modele;
        modele.ajouterListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(new Color(20, 20, 30));
        setLayout(new BorderLayout(8, 8));

        // --- Vue grille ---
        vueGrille = new VueGrilleGraphique(modele);
        add(vueGrille, BorderLayout.CENTER);

        // --- Barre du bas : compteur de coups ---
        labelCoups = new JLabel("Nombre de coups : 0", SwingConstants.CENTER);
        labelCoups.setForeground(Color.WHITE);
        labelCoups.setFont(new Font("SansSerif", Font.PLAIN, 14));
        labelCoups.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        add(labelCoups, BorderLayout.SOUTH);

        // --- Barre du haut : boutons ---
        add(creerPanneauBoutons(), BorderLayout.NORTH);

        // --- Contrôleur clavier (touches Z Q S D) ---
        ControleurClavier ctrlClav = new ControleurClavier(modele);
        addKeyListener(ctrlClav);
        setFocusable(true);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Panneau de boutons

    /** Crée le panneau contenant les boutons "Nouvelle partie" et "Réinitialiser". */
    private JPanel creerPanneauBoutons() {
        JPanel panneau = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        panneau.setBackground(new Color(20, 20, 30));

        JButton btnNouvelle = creerBouton("Nouvelle partie");
        btnNouvelle.addActionListener(e -> {
            modele.nouvellePartie();
            requestFocus();
        });

        JButton btnReinit = creerBouton("Réinitialiser");
        btnReinit.setToolTipText("Remet le puzzle en configuration gagnante (sans mélange)");
        btnReinit.addActionListener(e -> {
            modele.reinitialiser();
            requestFocus();
        });

        panneau.add(btnNouvelle);
        panneau.add(btnReinit);
        return panneau;
    }

    /** Fabrique un bouton avec le style de l'application. */
    private JButton creerBouton(String texte) {
        JButton btn = new JButton(texte);
        btn.setBackground(new Color(60, 100, 200));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(40, 70, 160), 1),
                BorderFactory.createEmptyBorder(6, 14, 6, 14)));
        return btn;
    }

    // Implémentation de GrilleListener

    @Override
    public void grilleModifiee() {
        labelCoups.setText("Nombre de coups : " + modele.getNbCoups());
    }

    @Override
    public void partieGagnee() {
        // Petit délai pour que la dernière case s'affiche avant la boîte de dialogue
        SwingUtilities.invokeLater(() ->
            JOptionPane.showMessageDialog(
                this,
                "Félicitations ! Puzzle résolu en " + modele.getNbCoups() + " coups !",
                "Victoire !",
                JOptionPane.INFORMATION_MESSAGE
            )
        );
    }
}
