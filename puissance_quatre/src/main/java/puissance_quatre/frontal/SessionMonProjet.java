package puissance_quatre.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.session.Session;
import puissance_quatre.frontal.evenements.EvtAfficherAccueil;
import puissance_quatre.frontal.evenements.EvtAfficherMaPage;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueMaPage;

public class SessionMonProjet extends Session<SessionMonProjet> {
	
	private Class<?> vueCourante = VueMaPage.class;
	
	public SessionMonProjet() {
		super();
	}

	public SessionMonProjet memoriserVueCourante(Class<?> vueCourante) {

		this.vueCourante = vueCourante;

		return this;
	}
	
	public void envoyerEvtPourAfficherVueCourante() {

	  if(vueCourante.equals(VueAccueil.class)) {
		  
		  Ntro.newEvent(EvtAfficherAccueil.class)
			  .trigger();

	  }else {

		  Ntro.newEvent(EvtAfficherMaPage.class)
			  .trigger();
	  }
	}

}
