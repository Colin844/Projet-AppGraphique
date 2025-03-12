package puissance_quatre.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.session.Session;
import puissance_quatre.frontal.evenements.EvtAfficherAccueil;
import puissance_quatre.frontal.evenements.EvtAfficherTutoriel;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueTutoriel;

public class SessionPuissanceQuatre extends Session<SessionPuissanceQuatre> {

	private Class<?> vueCourante = VueTutoriel.class;

	public SessionPuissanceQuatre() {
		super();
	}

	public SessionPuissanceQuatre memoriserVueCourante(Class<?> vueCourante) {

		this.vueCourante = vueCourante;

		return this;
	}

	public void envoyerEvtPourAfficherVueCourante() {

		if (vueCourante.equals(VueAccueil.class)) {

			Ntro.newEvent(EvtAfficherAccueil.class)
					.trigger();

		} else {

			Ntro.newEvent(EvtAfficherTutoriel.class)
					.trigger();
		}
	}

}
