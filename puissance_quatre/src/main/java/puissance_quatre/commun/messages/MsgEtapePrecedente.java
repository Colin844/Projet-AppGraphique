package puissance_quatre.commun.messages;

import ca.ntro.app.messages.Message;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class MsgEtapePrecedente extends Message<MsgEtapePrecedente> {

    public void appliquerA(ModeleTutoriel tutoriel) {

        tutoriel.etapePrecedente();

    }

}