package puissance_quatre.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import puissance_quatre.frontal.vues.VueTutoriel;
import puissance_quatre.frontal.fragments.FragmentEtape;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueRacine;

public class CreerVues {
    public static void creerTaches(FrontendTasks tasks) {

        tasks.taskGroup("CreerVues")

                .waitsFor("ViewLoaders")

                .contains(subTasks -> {

                    creerVueRacine(subTasks);

                    creerVueTutoriel(subTasks);

                    creerVueAccueil(subTasks);

                });
    }

    private static void creerVueRacine(FrontendTasks subTasks) {

        subTasks.task(create(VueRacine.class))

                .waitsFor(viewLoader(VueRacine.class))

                .executesAndReturnsValue(inputs -> {

                    ViewLoader<VueRacine> viewLoader = inputs.get(viewLoader(VueRacine.class));

                    VueRacine vueRacine = viewLoader.createView();

                    return vueRacine;
                });
    }

    private static void creerVueTutoriel(FrontendTasks subTasks) {

        subTasks.task(create(VueTutoriel.class))

                .waitsFor(viewLoader(VueTutoriel.class))

                .waitsFor(viewLoader(FragmentEtape.class))

                .executesAndReturnsValue(inputs -> {

                    ViewLoader<VueTutoriel> viewLoader = inputs.get(viewLoader(VueTutoriel.class));

                    ViewLoader<FragmentEtape> viewLoaderEtape = inputs.get(viewLoader(FragmentEtape.class));

                    VueTutoriel vueTutoriel = viewLoader.createView();

                    vueTutoriel.setViewLoaderEtape(viewLoaderEtape);

                    return vueTutoriel;
                });

    }

    private static void creerVueAccueil(FrontendTasks subTasks) {

        subTasks.task(create(VueAccueil.class))

                .waitsFor(viewLoader(VueAccueil.class))

                .executesAndReturnsValue(inputs -> {

                    ViewLoader<VueAccueil> viewLoader = inputs.get(viewLoader(VueAccueil.class));

                    VueAccueil vueAccueil = viewLoader.createView();

                    return vueAccueil;
                });
    }
}