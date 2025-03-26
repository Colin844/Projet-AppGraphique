package puissance_quatre.frontal.donnees;

import ca.ntro.app.frontend.ViewData;
import ca.ntro.core.NtroCore;
import puissance_quatre.commun.monde2d.MondePuissanceQuatre2d;
import puissance_quatre.frontal.vues.VueTutoriel;

public class DonneesVueTutoriel implements ViewData {

    private static long CALCULER_FPS_A_CHAQUE_X_MILLISECONDES = 200;

    private long horodatageDernierCalculFps = NtroCore.time().nowMilliseconds();
    private long imagesAfficheesDepuisDernierCalculFps = 0;

    private MondePuissanceQuatre2d mondePuissanceQuatre2d = new MondePuissanceQuatre2d();
    private String fpsCourant = "0";

    public void afficherSur(VueTutoriel vueTutoriel) {

        calculerFpsSiNecessaire();

        vueTutoriel.viderCanvas();
        vueTutoriel.afficherImagesParSeconde("FPS " + fpsCourant);
        vueTutoriel.afficherPuissanceQuatre2d(mondePuissanceQuatre2d);

        imagesAfficheesDepuisDernierCalculFps++;
    }

    private void calculerFpsSiNecessaire() {
        long horodatageMaintenant = NtroCore.time().nowMilliseconds();
        long millisecondesEcoulees = horodatageMaintenant - horodatageDernierCalculFps;

        if (millisecondesEcoulees > CALCULER_FPS_A_CHAQUE_X_MILLISECONDES) {
            calculerFpsMaintenant(millisecondesEcoulees);

            imagesAfficheesDepuisDernierCalculFps = 0;
            horodatageDernierCalculFps = horodatageMaintenant;
        }
    }

    private void calculerFpsMaintenant(long millisecondesEcoulees) {
        double secondesEcoulees = millisecondesEcoulees / 1E3;
        double fps = imagesAfficheesDepuisDernierCalculFps / secondesEcoulees;
        fpsCourant = String.valueOf(Math.round(fps));
    }

    public void reagirTempsQuiPasse(double elapsedTime) {
        mondePuissanceQuatre2d.onTimePasses(elapsedTime);
    }
}
