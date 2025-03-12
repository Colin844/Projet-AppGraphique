package puissance_quatre.dorsal.taches;

import static ca.ntro.app.tasks.backend.BackendTasks.*;

import ca.ntro.app.tasks.backend.BackendTasks;
import puissance_quatre.commun.messages.MsgAjouterValeurBidon;
import puissance_quatre.commun.modeles.ModeleMaPage;

public class ModifierMonModele {

	public static void creerTaches(BackendTasks tasks) {
		
		tasks.taskGroup("ModifierMonModele")

		     .waitsFor(model(ModeleMaPage.class))
		
		     .contains(subTasks -> {
		    	 
		    	 ajouterValeurBidon(subTasks);
		    	 
		     });
	}

	private static void ajouterValeurBidon(BackendTasks subTasks) {
		subTasks.task("ajouterValeurBidon")

		        .waitsFor(model(ModeleMaPage.class))

		        .waitsFor(message(MsgAjouterValeurBidon.class))
		        
		        .executes(inputs -> {
		        	
		        	ModeleMaPage          modeleMaPage          = inputs.get(model(ModeleMaPage.class));
		        	MsgAjouterValeurBidon msgAjouterValeurBidon = inputs.get(message(MsgAjouterValeurBidon.class));
		        	
		        	msgAjouterValeurBidon.ajouterA(modeleMaPage);

		        });
	}

}
