package puissance_quatre.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.events.EventRegistrar;
import ca.ntro.app.frontend.FrontendFx;
import ca.ntro.app.frontend.ViewRegistrarFx;
import ca.ntro.app.session.SessionRegistrar;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import puissance_quatre.frontal.taches.CreerVues;
import puissance_quatre.frontal.taches.PremierAffichage;
import puissance_quatre.frontal.vues.VueTutoriel;
import puissance_quatre.frontal.vues.VueRacine;

public class FrontalPuissanceQuatre implements FrontendFx {

    @Override
    public void registerEvents(EventRegistrar registrar) {

    }

    @Override
    public void registerViews(ViewRegistrarFx registrar) {

        registrar.registerView(VueRacine.class, "/vues/racine.fxml");

        registrar.registerView(VueTutoriel.class, "/vues/tutoriel.fxml");

        // registrar.registerStylesheet("/style/dev.css");
        registrar.registerStylesheet("/style/prod.css");

        registrar.registerDefaultLocale(Ntro.buildLocale("fr"));
        registrar.registerTranslations(Ntro.buildLocale("fr"), "traductions/fr.properties");
        registrar.registerTranslations(Ntro.buildLocale("en"), "traductions/en.properties");
    }

    @Override
    public void registerSessionClass(SessionRegistrar registrar) {

    }

    @Override
    public void createTasks(FrontendTasks tasks) {

        CreerVues.creerTaches(tasks);
        PremierAffichage.creerTaches(tasks);
    }

}
