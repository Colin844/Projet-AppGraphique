package puissance_quatre.commun.messages;

import ca.ntro.app.messages.Message;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class MsgProchaineEtape extends Message<MsgProchaineEtape> {

    private int indiceEtapeCourante;

    public MsgProchaineEtape setPremierEtape(int indiceEtapeCourante) {

        this.indiceEtapeCourante = indiceEtapeCourante;

        return this;
    }

    public void appliquerA(ModeleTutoriel tutoriel) {

        tutoriel.changerEtapeCourante(this.indiceEtapeCourante);

    }
}
