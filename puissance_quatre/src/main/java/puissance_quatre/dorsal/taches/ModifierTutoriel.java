package puissance_quatre.dorsal.taches;

import static ca.ntro.app.tasks.backend.BackendTasks.*;

import ca.ntro.app.tasks.backend.BackendTasks;
import puissance_quatre.commun.messages.MsgProchaineEtape;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class ModifierTutoriel {

	public static void creerTaches(BackendTasks tasks) {

		tasks.taskGroup("ModifierMonModele")

				.waitsFor(model(ModeleTutoriel.class))

				.contains(subTasks -> {

					ajouterValeurBidon(subTasks);

				});
	}

	private static void ajouterValeurBidon(BackendTasks subTasks) {
		subTasks.task("ajouterValeurBidon")

				.waitsFor(model(ModeleTutoriel.class))

				.waitsFor(message(MsgProchaineEtape.class))

				.executes(inputs -> {

					ModeleTutoriel modeleMaPage = inputs.get(model(ModeleTutoriel.class));
					MsgProchaineEtape msgAjouterValeurBidon = inputs.get(message(MsgProchaineEtape.class));

					msgAjouterValeurBidon.ajouterA(modeleMaPage);

				});
	}

}
