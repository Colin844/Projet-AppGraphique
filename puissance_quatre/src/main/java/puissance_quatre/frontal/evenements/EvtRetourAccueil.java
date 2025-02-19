package puissance_quatre.frontal.evenements;

import ca.ntro.app.events.Event;
import puissance_quatre.frontal.vues.VueAccueil;
import puissance_quatre.frontal.vues.VueRacine;

public class EvtRetourAccueil extends Event {

    public EvtRetourAccueil appliquerA(VueRacine vueRacine, VueAccueil vueAccueil) {

        vueRacine.afficherSousVue(vueAccueil);

        return this;
    }
}
