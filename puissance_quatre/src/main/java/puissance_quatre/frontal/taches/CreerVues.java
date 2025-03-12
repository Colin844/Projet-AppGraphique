package puissance_quatre.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueTutoriel;
import puissance_quatre.frontal.vues.VueRacine;

public class CreerVues {

	public static void creerTaches(FrontendTasks tasks) {

		tasks.taskGroup("CreerVues")

				.waitsFor("ViewLoaders")

				.contains(subTasks -> {

					creerVueRacine(subTasks);
					creerVueMaPage(subTasks);
					creerVueAccueil(subTasks);

				});
	}

	private static void creerVueAccueil(FrontendTasks subTasks) {

		subTasks.task(create(VueAccueil.class))

				.waitsFor(viewLoader(VueAccueil.class))

				.executesAndReturnsValue(inputs -> {

					ViewLoader<VueAccueil> viewLoader = inputs.get(viewLoader(VueAccueil.class));

					VueAccueil vueAcceuil = viewLoader.createView();

					return vueAcceuil;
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

	private static void creerVueMaPage(FrontendTasks subTasks) {

		subTasks.task(create(VueTutoriel.class))

				.waitsFor(viewLoader(VueTutoriel.class))

				.executesAndReturnsValue(inputs -> {

					ViewLoader<VueTutoriel> viewLoaderMaPage = inputs.get(viewLoader(VueTutoriel.class));

					VueTutoriel vueMaPage = viewLoaderMaPage.createView();

					return vueMaPage;
				});
	}
}
