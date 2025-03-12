package puissance_quatre.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.events.EventRegistrar;
import ca.ntro.app.frontend.FrontendFx;
import ca.ntro.app.frontend.ViewRegistrarFx;
import ca.ntro.app.session.SessionRegistrar;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import puissance_quatre.frontal.evenements.EvtAfficherAccueil;
import puissance_quatre.frontal.evenements.EvtAfficherMaPage;
import puissance_quatre.frontal.taches.AfficherMaPage;
import puissance_quatre.frontal.taches.CreerVues;
import puissance_quatre.frontal.taches.Navigation;
import puissance_quatre.frontal.taches.PremierAffichage;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueMaPage;
import puissance_quatre.frontal.vues.VueRacine;

public class FrontalMonProjet implements FrontendFx {
    
    @Override
    public void createTasks(FrontendTasks tasks) {

    	CreerVues.creerTaches(tasks);
    	PremierAffichage.creerTaches(tasks);
    	Navigation.creerTaches(tasks);
    	AfficherMaPage.creerTaches(tasks);

    }

    @Override
    public void registerEvents(EventRegistrar registrar) {
    	registrar.registerEvent(EvtAfficherAccueil.class);
    	registrar.registerEvent(EvtAfficherMaPage.class);
    }

    @Override
    public void registerViews(ViewRegistrarFx registrar) {
		registrar.registerDefaultLocale(Ntro.buildLocale("fr"));
		registrar.registerTranslations(Ntro.buildLocale("fr"), "/traductions/fr.properties");
		registrar.registerTranslations(Ntro.buildLocale("en"), "/traductions/en.properties");

		registrar.registerView(VueRacine.class, "/vues/racine.fxml");
		registrar.registerView(VueMaPage.class, "/vues/ma_page.fxml");
		registrar.registerView(VueAccueil.class, "/vues/accueil.fxml");

		//registrar.registerStylesheet("/style/dev.css");
		registrar.registerStylesheet("/style/prod.css");
    }


	@Override
	public void registerSessionClass(SessionRegistrar registrar) {
		registrar.registerSessionClass(SessionMonProjet.class);
		
	}

}
