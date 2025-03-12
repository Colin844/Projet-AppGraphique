package puissance_quatre.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.Ntro;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import puissance_quatre.frontal.SessionMonProjet;
import puissance_quatre.frontal.evenements.EvtAfficherAccueil;
import puissance_quatre.frontal.evenements.EvtAfficherMaPage;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueMaPage;
import puissance_quatre.frontal.vues.VueRacine;


public class Navigation {
	
	public static void creerTaches(FrontendTasks tasks) {

		tasks.taskGroup("Navigation")
		
		     .waitsFor("PremierAffichage")

		     .contains(subTasks -> {

			     afficherVueMaPage(subTasks);

			     afficherVueAcceuil(subTasks);

		     });
	}


	private static void afficherVueAcceuil(FrontendTasks subTasks) {

		subTasks.task("afficherVueAcceuil")

		     .waitsFor(created(VueRacine.class))
		
		     .waitsFor(created(VueAccueil.class))
		
		     .waitsFor(event(EvtAfficherAccueil.class))
		      
		     .executes(inputs -> {

		    	 SessionMonProjet session    = Ntro.session();
		    	 VueRacine        vueRacine  = inputs.get(created(VueRacine.class));
		    	 VueAccueil       vueAcceuil = inputs.get(created(VueAccueil.class));
		    	  
		    	 vueRacine.afficherSousVue(vueAcceuil);

		    	 session.memoriserVueCourante(VueAccueil.class);
		     });
	}

	private static void afficherVueMaPage(FrontendTasks subTasks) {

		subTasks.task("afficherVueMaPage")

		      .waitsFor(created(VueRacine.class))

		      .waitsFor(created(VueMaPage.class))
		
		      .waitsFor(event(EvtAfficherMaPage.class))
		      
		      .executes(inputs -> {
		    	  
		    	  SessionMonProjet session   = Ntro.session();
		    	  VueRacine        vueRacine = inputs.get(created(VueRacine.class));
		    	  VueMaPage        vueMaPage = inputs.get(created(VueMaPage.class));
		    	  
		    	  vueRacine.afficherSousVue(vueMaPage);
		    	  
		    	  session.memoriserVueCourante(VueMaPage.class);
		      });
	}
}