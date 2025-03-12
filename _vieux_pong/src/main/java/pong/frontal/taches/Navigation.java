package pong.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.Ntro;
import ca.ntro.app.session.Session;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import pong.frontal.SessionPong;
import pong.frontal.evenements.EvtAfficherFileAttente;
import pong.frontal.evenements.EvtAfficherPartie;
import pong.frontal.vues.VueFileAttente;
import pong.frontal.vues.VuePartie;
import pong.frontal.vues.VueRacine;

public class Navigation {

    public static void creerTaches(FrontendTasks tasks) {

        tasks.taskGroup("Navigation")

                .waitsFor("PremierAffichage")

                .contains(subTasks -> {

                    afficherVueFileAttente(subTasks);

                    afficherVuePartie(subTasks);

                });
    }

    private static void afficherVuePartie(FrontendTasks subTasks) {

        subTasks.task("afficherVuePartie")

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VuePartie.class))

                .waitsFor(event(EvtAfficherPartie.class))

                .executes(inputs -> {

                    SessionPong session = Ntro.session();

                    VueRacine vueRacine = inputs.get(created(VueRacine.class));
                    VuePartie vuePartie = inputs.get(created(VuePartie.class));
                    EvtAfficherPartie evtAfficherPartie = inputs.get(event(EvtAfficherPartie.class));

                    evtAfficherPartie.appliquerA(session)
                            .appliquerA(vueRacine, vuePartie);

                });
    }

    private static void afficherVueFileAttente(FrontendTasks subTasks) {

        subTasks.task("afficherVueFileAttente")

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VueFileAttente.class))

                .waitsFor(event(EvtAfficherFileAttente.class))

                .executes(inputs -> {

                    SessionPong session = Ntro.session();

                    VueRacine vueRacine = inputs.get(created(VueRacine.class));
                    VueFileAttente vueFileAttente = inputs.get(created(VueFileAttente.class));
                    EvtAfficherFileAttente evtAfficherFileAttente = inputs.get(event(EvtAfficherFileAttente.class));

                    evtAfficherFileAttente.appliquerA(session)
                            .appliquerA(vueRacine, vueFileAttente);

                });
    }

}