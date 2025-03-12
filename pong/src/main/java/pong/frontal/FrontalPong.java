package pong.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.events.EventRegistrar;
import ca.ntro.app.frontend.FrontendFx;
import ca.ntro.app.frontend.ViewRegistrarFx;
import ca.ntro.app.session.SessionRegistrar;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import pong.frontal.evenements.EvtAfficherFileAttente;
import pong.frontal.evenements.EvtAfficherPartie;
import pong.frontal.evenements.EvtChangerLangue;
import pong.frontal.evenements.EvtChangerTaillePolice;
import pong.frontal.taches.AfficherFileAttente;
import pong.frontal.taches.CreerVues;
import pong.frontal.taches.Navigation;
import pong.frontal.taches.PremierAffichage;
import pong.frontal.vues.VueFileAttente;
import pong.frontal.vues.VuePartie;
import pong.frontal.vues.VueRacine;


public class FrontalPong implements FrontendFx {
	
	@Override
	public void createTasks(FrontendTasks tasks) {
		
		CreerVues.creerTaches(tasks);
		PremierAffichage.creerTaches(tasks);
		Navigation.creerTaches(tasks);
		AfficherFileAttente.creerTaches(tasks);
	}

	@Override
	public void registerEvents(EventRegistrar registrar) {
		registrar.registerEvent(EvtChangerLangue.class);
		registrar.registerEvent(EvtAfficherFileAttente.class);
		registrar.registerEvent(EvtAfficherPartie.class);
		registrar.registerEvent(EvtChangerTaillePolice.class);
	}

	@Override
	public void registerViews(ViewRegistrarFx registrar) {
		registrar.registerDefaultLocale(Ntro.buildLocale("fr"));
		registrar.registerTranslations(Ntro.buildLocale("fr"), "/traductions/fr.properties");
		registrar.registerTranslations(Ntro.buildLocale("en"), "/traductions/en.properties");
		

		//registrar.registerStylesheet("/style/dev.css");
		registrar.registerStylesheet("/style/prod.css");

		registrar.registerView(VueRacine.class, "/vues/racine.fxml");
		registrar.registerView(VueFileAttente.class, "/vues/file_attente.fxml");
		registrar.registerView(VuePartie.class, "/vues/partie.fxml");
	}


	@Override
	public void registerSessionClass(SessionRegistrar registrar) {
		registrar.registerSessionClass(SessionPong.class);
	}

}
