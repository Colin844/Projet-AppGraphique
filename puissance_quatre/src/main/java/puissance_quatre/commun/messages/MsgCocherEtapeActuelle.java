package puissance_quatre.commun.messages;

import ca.ntro.app.messages.Message;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class MsgCocherEtapeActuelle extends Message<MsgCocherEtapeActuelle> {

    public void appliquerA(ModeleTutoriel tutoriel) {

        tutoriel.cocherEtapeCourante();

        tutoriel.verifierEtapesCompletes();

    }
}
