package puissance_quatre.dorsal;

import ca.ntro.app.backend.RemoteBackendNtro;
import ca.ntro.app.common.ServerRegistrar;
import puissance_quatre.commun.Declarations;

public class DorsalPuissanceQuatreDistant extends RemoteBackendNtro {

    @Override
    public void registerServer(ServerRegistrar registrar) {

        Declarations.declarerServeur(registrar);

    }
}
