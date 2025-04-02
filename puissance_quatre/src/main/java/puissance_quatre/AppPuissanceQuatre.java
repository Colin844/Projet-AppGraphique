package puissance_quatre;

import ca.ntro.app.NtroAppFx;
import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.frontend.FrontendRegistrarFx;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import puissance_quatre.commun.Declarations;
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

        Declarations.declarerModeles(registrar);

    }

    @Override
    public void registerMessages(MessageRegistrar registrar) {

        Declarations.declarerMessages(registrar);

    }

    @Override
    public void registerBackend(BackendRegistrar registrar) {

        registrar.registerBackend(DorsalPuissanceQuatre.class);

    }
}
