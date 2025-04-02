package puissance_quatre.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.Ntro;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import ca.ntro.ntro_app_fx_abstr.models.ModelSelectionsReader;
import puissance_quatre.frontal.vues.VueTutoriel;
import puissance_quatre.commun.messages.MsgInitialiserTutoriel;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.frontal.SessionPuissanceQuatre;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueRacine;
import ca.ntro.app.services.Window;

public class PremierAffichage {

    public static void creerTaches(FrontendTasks tasks) {

        tasks.taskGroup("PremierAffichage")

                .waitsFor("CreerVues")

                .contains(subTasks -> {

                    installerVueRacine(subTasks);

                    afficherFenetre(subTasks);

                    choisirPremiereVue(subTasks);

                });
    }

    private static void afficherFenetre(FrontendTasks subTasks) {

        subTasks.task("afficherFenetre")

                .waitsFor(window())

                .executes(inputs -> {

                    Window window = inputs.get(window());

                    window.setTitle("Puissance Quatre");

                    window.show();
                });
    }

    private static void installerVueRacine(FrontendTasks subTasks) {

        subTasks.task("installerVueRacine")

                .waitsFor(window())

                .waitsFor(created(VueRacine.class))

                .executes(inputs -> {

                    VueRacine vueRacine = inputs.get(created(VueRacine.class));
                    Window window = inputs.get(window());

                    window.installRootView(vueRacine);
                });

    }

    private static void choisirPremiereVue(FrontendTasks subTasks) {

        subTasks.task("choisirPremiereVue")

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VueTutoriel.class))

                .waitsFor(created(VueAccueil.class))

                .waitsFor(session(SessionPuissanceQuatre.class))

                .executes(inputs -> {

                    SessionPuissanceQuatre session = inputs.get(session(SessionPuissanceQuatre.class));

                    String idSession = session.sessionId();

                    Ntro.logger().info("session: " + idSession);

                    session.setModelSelection(ModeleTutoriel.class, idSession);

                    Ntro.newMessage(MsgInitialiserTutoriel.class).send();

                    session.envoyerEvtPourAfficherVueCourante();

                });
    }
}