package puissance_quatre.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.Ntro;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import puissance_quatre.frontal.SessionPuissanceQuatre;
import puissance_quatre.frontal.evenements.EvtAfficherAccueil;
import puissance_quatre.frontal.evenements.EvtAfficherTutoriel;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueTutoriel;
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

					SessionPuissanceQuatre session = Ntro.session();
					VueRacine vueRacine = inputs.get(created(VueRacine.class));
					VueAccueil vueAcceuil = inputs.get(created(VueAccueil.class));

					vueRacine.afficherSousVue(vueAcceuil);

					session.memoriserVueCourante(VueAccueil.class);
				});
	}

	private static void afficherVueMaPage(FrontendTasks subTasks) {

		subTasks.task("afficherVueMaPage")

				.waitsFor(created(VueRacine.class))

				.waitsFor(created(VueTutoriel.class))

				.waitsFor(event(EvtAfficherTutoriel.class))

				.executes(inputs -> {

					SessionPuissanceQuatre session = Ntro.session();
					VueRacine vueRacine = inputs.get(created(VueRacine.class));
					VueTutoriel vueMaPage = inputs.get(created(VueTutoriel.class));

					vueRacine.afficherSousVue(vueMaPage);

					session.memoriserVueCourante(VueTutoriel.class);
				});
	}
}