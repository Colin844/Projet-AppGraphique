package puissance_quatre.commun.messages;

import ca.ntro.app.messages.Message;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class MsgToutesEtapesCompletees extends Message<MsgToutesEtapesCompletees> {

    public void appliquerA(ModeleTutoriel tutoriel) {

        tutoriel.ajouterEtapeFinale();

    }
}