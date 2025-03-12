package puissance_quatre.frontal.taches;


import puissance_quatre.commun.modeles.ModeleMaPage;
import puissance_quatre.frontal.vues.VueMaPage;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.modified.Modified;
import ca.ntro.app.tasks.frontend.FrontendTasks;


public class AfficherMaPage {
	
	public static void creerTaches(FrontendTasks tasks) {

		tasks.taskGroup("AfficherMaPage")
		
		     .waitsFor("afficherVueMaPage")

		     .contains(subTasks -> {
		    	 
		    	 afficherMaPage(subTasks);

		     });
	}

	private static void afficherMaPage(FrontendTasks subTasks) {

		subTasks.task("afficherMaPage")

			 .waitsFor(created(VueMaPage.class))
		
			 .waitsFor(modified(ModeleMaPage.class))

		     .executes(inputs -> {
		    	 
		    	 VueMaPage              vueMaPage = inputs.get(created(VueMaPage.class));
		    	 Modified<ModeleMaPage> maPage    = inputs.get(modified(ModeleMaPage.class));
		    	 
		    	 maPage.currentValue().afficherSur(vueMaPage);

		     });
	}
}