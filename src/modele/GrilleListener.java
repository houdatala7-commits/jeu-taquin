package modele;

/**
 * @author MOALI &amp; TALAMALEK 

 * Interface observateur (pattern Observer) utilisée dans le MVC.
 * Toute vue qui souhaite être notifiée des changements du modèle
 * doit implémenter cette interface et s'enregistrer auprès de {@link Grille}.
 */
public interface GrilleListener {

    /**
     * Appelé par le modèle ({@link Grille}) après chaque modification d'état :
     * déplacement de pièce, mélange, ou remise à l'état initial.
     */
    void grilleModifiee();

    /**
     * Appelé par le modèle lorsque la partie est gagnée,
     * c'est-à-dire quand toutes les pièces sont à leur position gagnante.
     */
    void partieGagnee();
}
