package puissance_quatre.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import static ca.ntro.app.tasks.frontend.FrontendTasks.*;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.frontal.vues.VueTutoriel;

public class AfficherTutoriel {

    public static void creerTaches(FrontendTasks tasks) {

        tasks.taskGroup("AfficherTutoriel")

                .waitsFor("afficherVueTutoriel")

                .contains(subTasks -> {

                    afficherTutoriel(subTasks);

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

}
