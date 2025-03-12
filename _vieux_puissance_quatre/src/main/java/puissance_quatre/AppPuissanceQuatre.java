package puissance_quatre;

import ca.ntro.app.NtroAppFx;
import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.frontend.FrontendRegistrarFx;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import puissance_quatre.commun.messages.MsgProchaineEtape;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.commun.valeurs.Etapes;
import puissance_quatre.dorsal.DorsalPuissanceQuatre;
import puissance_quatre.frontal.FrontalPuissanceQuatre;

public class AppPuissanceQuatre implements NtroAppFx {

    public static void main(String[] args) {
        NtroAppFx.launch(args);
    }

    @Override
    public void registerFrontend(FrontendRegistrarFx registrar) {

        registrar.registerFrontend(FrontalPuissanceQuatre.class);

    }

    @Override
    public void registerModels(ModelRegistrar registrar) {

        registrar.registerModel(ModeleTutoriel.class);

        registrar.registerValue(Etapes.class);

    }

    @Override
    public void registerMessages(MessageRegistrar registrar) {

        registrar.registerMessage(MsgProchaineEtape.class);

    }

    @Override
    public void registerBackend(BackendRegistrar registrar) {

        registrar.registerBackend(DorsalPuissanceQuatre.class);

    }
}
