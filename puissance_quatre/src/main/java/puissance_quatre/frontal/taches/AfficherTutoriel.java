package puissance_quatre.frontal.taches;

import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.frontal.vues.VueTutoriel;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.modified.Modified;
import ca.ntro.app.tasks.frontend.FrontendTasks;

public class AfficherTutoriel {

	public static void creerTaches(FrontendTasks tasks) {

		tasks.taskGroup("AfficherMaPage")

				.waitsFor("afficherVueMaPage")

				.contains(subTasks -> {

					afficherMaPage(subTasks);

				});
	}

	private static void afficherMaPage(FrontendTasks subTasks) {

		subTasks.task("afficherMaPage")

				.waitsFor(created(VueTutoriel.class))

				.waitsFor(modified(ModeleTutoriel.class))

				.executes(inputs -> {

					VueTutoriel vueMaPage = inputs.get(created(VueTutoriel.class));
					Modified<ModeleTutoriel> maPage = inputs.get(modified(ModeleTutoriel.class));

					maPage.currentValue().afficherSur(vueMaPage);

				});
	}
}