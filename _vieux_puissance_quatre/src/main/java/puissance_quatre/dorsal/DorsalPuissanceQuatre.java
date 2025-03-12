package puissance_quatre.dorsal;

import ca.ntro.app.backend.LocalBackendNtro;
import ca.ntro.app.tasks.backend.BackendTasks;

import puissance_quatre.dorsal.taches.InitialiserTutoriel;
import puissance_quatre.dorsal.taches.ModifierTutoriel;

public class DorsalPuissanceQuatre extends LocalBackendNtro {

    @Override
    public void createTasks(BackendTasks tasks) {

        InitialiserTutoriel.creerTaches(tasks);
        ModifierTutoriel.creerTaches(tasks);

    }

}
