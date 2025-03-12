package puissance_quatre.dorsal;

import ca.ntro.app.backend.LocalBackendNtro;
import ca.ntro.app.tasks.backend.BackendTasks;
import static ca.ntro.app.tasks.backend.BackendTasks.*;

import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.dorsal.taches.ModifierTutoriel;
import puissance_quatre.maquettes.MaquetteEtapes;

public class DorsalPuissanceQuatre extends LocalBackendNtro {

    @Override
    public void createTasks(BackendTasks tasks) {

        tasks.taskGroup("Initialisation")
                .waitsFor(model(ModeleTutoriel.class))
                .contains(subtasks -> {

                    initialiserModeleTutoriel(subtasks);

                    ModifierTutoriel.creerTaches(tasks);

                });

    }

    private void initialiserModeleTutoriel(BackendTasks subtasks) {

        subtasks.task("initialiserModeleTutoriel")
                .waitsFor(model(ModeleTutoriel.class))
                .executes(inputs -> {

                    ModeleTutoriel tutoriel = inputs.get(model(ModeleTutoriel.class));

                    MaquetteEtapes.initialiserTutoriel(tutoriel);

                });

    }

}
