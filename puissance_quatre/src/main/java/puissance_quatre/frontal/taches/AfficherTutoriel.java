package puissance_quatre.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.frontend.Tick;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.frontal.donnees.DonneesVueTutoriel;
import puissance_quatre.frontal.vues.VueTutoriel;
import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class AfficherTutoriel {

    public static void creerTaches(FrontendTasks tasks) {

        creerDonneesVueTutoriel(tasks);

        tasks.taskGroup("AfficherTutoriel")

                .waitsFor(created(DonneesVueTutoriel.class))

                .waitsFor("afficherVueTutoriel")

                .contains(subTasks -> {

                    afficherTutoriel(subTasks);

                    prochaineImageTutoriel(subTasks);

                });

    }

    private static void afficherTutoriel(FrontendTasks subTasks) {

        subTasks.task("afficherTutoriel")

                .waitsFor(created(VueTutoriel.class))
                .waitsFor(modified(ModeleTutoriel.class))

                .executes(inputs -> {
                    ModeleTutoriel modele = inputs.get(modified(ModeleTutoriel.class)).currentValue();
                    VueTutoriel vue = inputs.get(created(VueTutoriel.class));

                    modele.afficherSur(vue);

                });
    }

    private static void creerDonneesVueTutoriel(FrontendTasks tasks) {

        tasks.task(create(DonneesVueTutoriel.class))

                .executesAndReturnsValue(inputs -> {

                    return new DonneesVueTutoriel();

                });
    }

    private static void prochaineImageTutoriel(FrontendTasks tasks) {

        tasks.task("prochaineImageTutoriel")

                .waitsFor("afficherVueTutoriel")

                .waitsFor(created(DonneesVueTutoriel.class))

                .waitsFor(created(VueTutoriel.class))

                .waitsFor(clock().nextTick())

                .executes(inputs -> {

                    DonneesVueTutoriel donneesVueTutoriel = inputs.get(created(DonneesVueTutoriel.class));

                    VueTutoriel vueTutoriel = inputs.get(created(VueTutoriel.class));

                    Tick tick = inputs.get(clock().nextTick());

                    donneesVueTutoriel.reagirTempsQuiPasse(tick.elapsedTime());

                    donneesVueTutoriel.afficherSur(vueTutoriel);

                });
    }

}
