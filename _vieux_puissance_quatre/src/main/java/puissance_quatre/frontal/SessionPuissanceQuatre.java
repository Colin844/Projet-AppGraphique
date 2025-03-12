package puissance_quatre.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.session.Session;
import puissance_quatre.commun.messages.MsgProchaineEtape;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.frontal.evenements.EvtLancerTutoriel;
import puissance_quatre.frontal.evenements.EvtRetourAccueil;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueTutoriel;
import puissance_quatre.maquettes.MaquetteEtapes;

public class SessionPuissanceQuatre extends Session<SessionPuissanceQuatre> {

    private Class<?> vueCourante = VueTutoriel.class;

    private ModeleTutoriel modeleTutoriel;

    public SessionPuissanceQuatre() {
        super();
        modeleTutoriel = new ModeleTutoriel();
        MaquetteEtapes.initialiserTutoriel(modeleTutoriel);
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

    public ModeleTutoriel getModeleTutoriel() {
        return modeleTutoriel;
    }

}
