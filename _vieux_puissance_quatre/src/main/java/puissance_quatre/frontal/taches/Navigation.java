package puissance_quatre.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.created;
import static ca.ntro.app.tasks.frontend.FrontendTasks.event;

import ca.ntro.app.Ntro;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import puissance_quatre.frontal.SessionPuissanceQuatre;
import puissance_quatre.frontal.evenements.EvtLancerTutoriel;
import puissance_quatre.frontal.evenements.EvtRetourAccueil;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueRacine;
import puissance_quatre.frontal.vues.VueTutoriel;

public class Navigation {

    public static void creerTaches(FrontendTasks tasks) {

        tasks.taskGroup("Navigation")

                .waitsFor("PremierAffichage")

                .contains(subTasks -> {

                    afficherVueTutoriel(subTasks);

                    afficherVueAccueil(subTasks);

                });
    }

    private static void afficherVueAccueil(FrontendTasks subTasks) {

        subTasks.task("afficherVueAccueil")

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VueAccueil.class))

                .waitsFor(event(EvtRetourAccueil.class))

                .executes(inputs -> {

                    SessionPuissanceQuatre session = Ntro.session();

                    VueRacine vueRacine = inputs.get(created(VueRacine.class));

                    VueAccueil vueAccueil = inputs.get(created(VueAccueil.class));

                    EvtRetourAccueil evtRetourAccueil = inputs.get(event(EvtRetourAccueil.class));

                    evtRetourAccueil.appliquerA(vueRacine, vueAccueil)
                            .appliquerA(session);

                });
    }

    private static void afficherVueTutoriel(FrontendTasks subTasks) {

        subTasks.task("afficherVueTutoriel")

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VueTutoriel.class))

                .waitsFor(event(EvtLancerTutoriel.class))

                .executes(inputs -> {

                    SessionPuissanceQuatre session = Ntro.session();

                    VueRacine vueRacine = inputs.get(created(VueRacine.class));

                    VueTutoriel vueTutoriel = inputs.get(created(VueTutoriel.class));

                    EvtLancerTutoriel evtLancerTutoriel = inputs.get(event(EvtLancerTutoriel.class));

                    evtLancerTutoriel.appliquerA(vueRacine, vueTutoriel)
                            .appliquerA(session);

                });
    }
}
