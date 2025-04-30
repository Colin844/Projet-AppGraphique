package puissance_quatre.commun.messages;

import ca.ntro.app.messages.Message;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class MsgEtapeCochee extends Message<MsgProchaineEtape> {

    private int indiceEtape = 1;

    public MsgEtapeCochee setIndiceEtape(int indiceEtape) {
        this.indiceEtape = indiceEtape;
        return this;
    }

    public void appliquerA(ModeleTutoriel tutoriel) {

        tutoriel.cocherEtape(indiceEtape);

        tutoriel.verifierEtapesCompletes();

    }
}
