package puissance_quatre.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.services.Window;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import puissance_quatre.frontal.SessionMonProjet;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueMaPage;
import puissance_quatre.frontal.vues.VueRacine;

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

	private static void installerVueRacine(FrontendTasks subTasks) {

		subTasks.task("installerVueRacine")
		
		      .waitsFor(window())
		      
		      .waitsFor(created(VueRacine.class))
		      
		      .executes(inputs -> {
		    	  
		    	  VueRacine vueRacine = inputs.get(created(VueRacine.class));
		    	  Window    window    = inputs.get(window());

		    	  window.installRootView(vueRacine);
		      });
	}


	private static void choisirPremiereVue(FrontendTasks subTasks) {

		subTasks.task("choisirPremiereVue")

		      .waitsFor(session(SessionMonProjet.class))

		      .waitsFor(created(VueRacine.class))
		
		      .waitsFor(created(VueMaPage.class))

		      .waitsFor(created(VueAccueil.class))

		      .executes(inputs -> {
		    	  
		    	  SessionMonProjet session   = inputs.get(session(SessionMonProjet.class));
		    	  VueRacine        vueRacine = inputs.get(created(VueRacine.class));
		    	  VueMaPage        vueMaPage = inputs.get(created(VueMaPage.class));
		    	  
		    	  session.envoyerEvtPourAfficherVueCourante();

		      });
	}


	private static void afficherFenetre(FrontendTasks subTasks) {
		subTasks.task("afficherFenetre")

		     .waitsFor(window())

		     .executes(inputs -> {

		    	 Window window = (Window) inputs.get(window());

                 window.resize(1200, 800);
                 
                 window.setTitle("MonProjet");

		    	 window.show();

		     });
	}
}
