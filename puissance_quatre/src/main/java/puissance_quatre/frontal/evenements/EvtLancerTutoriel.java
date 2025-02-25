package puissance_quatre.frontal.evenements;

import ca.ntro.app.events.Event;
import puissance_quatre.frontal.SessionPuissanceQuatre;
import puissance_quatre.frontal.vues.VueRacine;
import puissance_quatre.frontal.vues.VueTutoriel;

public class EvtLancerTutoriel extends Event {

    public EvtLancerTutoriel appliquerA(VueRacine vueRacine, VueTutoriel vueTutoriel) {

        vueRacine.afficherSousVue(vueTutoriel);

        return this;
    }

    public EvtLancerTutoriel appliquerA(SessionPuissanceQuatre session) {

        session.memoriserVueCourante(VueTutoriel.class);

        return this;
    }
}