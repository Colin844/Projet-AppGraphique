package puissance_quatre.commun;

import ca.ntro.app.common.ServerRegistrar;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import puissance_quatre.commun.messages.MsgEtapePrecedente;
import puissance_quatre.commun.messages.MsgProchaineEtape;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.commun.valeurs.Etapes;

public class Declarations {

    public static void declarerMessages(MessageRegistrar registrar) {

        registrar.registerMessage(MsgProchaineEtape.class);

        registrar.registerMessage(MsgEtapePrecedente.class);

    }

    public static void declarerModeles(ModelRegistrar registrar) {

        registrar.registerModel(ModeleTutoriel.class);

        registrar.registerValue(Etapes.class);

    }

    public static void declarerServeur(ServerRegistrar registrar) {

        registrar.registerName("localhost");

        registrar.registerPort(8002);

    }

}
