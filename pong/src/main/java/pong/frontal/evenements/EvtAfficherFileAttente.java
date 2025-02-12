package pong.frontal.evenements;

import ca.ntro.app.events.Event;
import pong.frontal.vues.VueFileAttente;
import pong.frontal.vues.VuePartie;
import pong.frontal.vues.VueRacine;

public class EvtAfficherFileAttente extends Event {

    public EvtAfficherFileAttente appliquerA(VueRacine vueRacine, VueFileAttente vueFileAttente) {

        vueRacine.afficherSousVue(vueFileAttente);

        return this;

    }
}
