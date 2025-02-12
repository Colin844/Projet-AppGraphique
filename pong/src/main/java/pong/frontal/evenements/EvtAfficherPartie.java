package pong.frontal.evenements;

import ca.ntro.app.events.Event;
import pong.frontal.vues.VuePartie;
import pong.frontal.vues.VueRacine;

public class EvtAfficherPartie extends Event {

    public EvtAfficherPartie appliquerA(VueRacine vueRacine, VuePartie vuePartie) {

        vueRacine.afficherSousVue(vuePartie);

        return this;

    }
}
