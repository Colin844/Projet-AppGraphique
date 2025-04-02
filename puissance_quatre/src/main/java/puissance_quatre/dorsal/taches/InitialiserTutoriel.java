package puissance_quatre.dorsal.taches;

import ca.ntro.app.tasks.backend.BackendTasks;
import static ca.ntro.app.tasks.backend.BackendTasks.*;

import puissance_quatre.commun.messages.MsgInitialiserTutoriel;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.maquettes.MaquetteEtapes;

public class InitialiserTutoriel {

    public static void creerTaches(BackendTasks tasks) {
        tasks.taskGroup("Initialisation")
                .waitsFor(model(ModeleTutoriel.class))
                .contains(subtasks -> {

                    initialiserModeleTutoriel(subtasks);

                });
    }

    private static void initialiserModeleTutoriel(BackendTasks subtasks) {

        subtasks.task("initialiserModeleTutoriel")
                .waitsFor(model(ModeleTutoriel.class))
                .waitsFor(message(MsgInitialiserTutoriel.class))

                .executes(inputs -> {

                    ModeleTutoriel tutoriel = inputs.get(model(ModeleTutoriel.class));

                    MaquetteEtapes.initialiserTutoriel(tutoriel);

                });

    }
}