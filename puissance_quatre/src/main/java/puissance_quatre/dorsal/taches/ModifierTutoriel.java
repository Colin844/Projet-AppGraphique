package puissance_quatre.dorsal.taches;

import static ca.ntro.app.tasks.backend.BackendTasks.*;

import ca.ntro.app.tasks.backend.BackendTasks;
import puissance_quatre.commun.messages.MsgCocherEtapeActuelle;
import puissance_quatre.commun.messages.MsgEtapeCochee;
import puissance_quatre.commun.messages.MsgEtapePrecedente;
import puissance_quatre.commun.messages.MsgProchaineEtape;
import puissance_quatre.commun.messages.MsgTutorielTermine;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class ModifierTutoriel {

    public static void creerTaches(BackendTasks tasks) {

        tasks.taskGroup("ModifierTutoriel")

                .waitsFor(model(ModeleTutoriel.class))

                .contains(subtasks -> {

                    prochaineEtape(subtasks);

                    etapePrecedente(subtasks);

                    etapeCochee(subtasks);

                    tutorielTermine(subtasks);

                    etapeCompletee(subtasks);

                });
    }

    private static void prochaineEtape(BackendTasks subTasks) {

        subTasks.task("prochaineEtape")

                .waitsFor(model(ModeleTutoriel.class))

                .waitsFor(message(MsgProchaineEtape.class))

                .executes(inputs -> {

                    MsgProchaineEtape msgProchaineEtape = inputs.get(message(MsgProchaineEtape.class));

                    ModeleTutoriel modeleTutoriel = inputs.get(model(ModeleTutoriel.class));

                    msgProchaineEtape.appliquerA(modeleTutoriel);

                });
    }

    private static void etapePrecedente(BackendTasks subTasks) {

        subTasks.task("etapePrecedente")

                .waitsFor(model(ModeleTutoriel.class))

                .waitsFor(message(MsgEtapePrecedente.class))

                .executes(inputs -> {

                    MsgEtapePrecedente msgEtapePrecedente = inputs.get(message(MsgEtapePrecedente.class));

                    ModeleTutoriel modeleTutoriel = inputs.get(model(ModeleTutoriel.class));

                    msgEtapePrecedente.appliquerA(modeleTutoriel);

                });
    }

    private static void tutorielTermine(BackendTasks subTasks) {

        subTasks.task("tutorielTermine")

                .waitsFor(model(ModeleTutoriel.class))

                .waitsFor(message(MsgTutorielTermine.class))

                .executes(inputs -> {

                    MsgTutorielTermine MsgTutorielTermine = inputs.get(message(MsgTutorielTermine.class));

                    ModeleTutoriel modeleTutoriel = inputs.get(model(ModeleTutoriel.class));

                    MsgTutorielTermine.appliquerA(modeleTutoriel);

                });
    }

    private static void etapeCochee(BackendTasks subTasks) {

        subTasks.task("etapeCochee")

                .waitsFor(model(ModeleTutoriel.class))

                .waitsFor(message(MsgEtapeCochee.class))

                .executes(inputs -> {

                    MsgEtapeCochee msgEtapeCochee = inputs.get(message(MsgEtapeCochee.class));

                    ModeleTutoriel modeleTutoriel = inputs.get(model(ModeleTutoriel.class));

                    msgEtapeCochee.appliquerA(modeleTutoriel);

                });
    }

    private static void etapeCompletee(BackendTasks subTasks) {

        subTasks.task("etapeCompletee")

                .waitsFor(model(ModeleTutoriel.class))

                .waitsFor(message(MsgCocherEtapeActuelle.class))

                .executes(inputs -> {

                    MsgCocherEtapeActuelle msgCocherEtape = inputs.get(message(MsgCocherEtapeActuelle.class));

                    ModeleTutoriel modeleTutoriel = inputs.get(model(ModeleTutoriel.class));

                    msgCocherEtape.appliquerA(modeleTutoriel);

                });

    }
}
