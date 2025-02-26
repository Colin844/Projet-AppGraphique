package puissance_quatre.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.session.Session;
import puissance_quatre.commun.messages.MsgProchaineEtape;
import puissance_quatre.frontal.evenements.EvtLancerTutoriel;
import puissance_quatre.frontal.evenements.EvtRetourAccueil;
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

            Ntro.newEvent(EvtRetourAccueil.class).trigger();

        } else {

            Ntro.newEvent(EvtLancerTutoriel.class).trigger();

        }
    }

    public void envoyerMsgProchaineEtape() {

        Ntro.newMessage(MsgProchaineEtape.class)
                .setPremierEtape(1 + Ntro.random().nextInt(5))
                .send();
    }
}
