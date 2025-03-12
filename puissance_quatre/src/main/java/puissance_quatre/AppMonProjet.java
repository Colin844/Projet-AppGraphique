package puissance_quatre;

import ca.ntro.app.NtroAppFx;
import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.frontend.FrontendRegistrarFx;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import puissance_quatre.commun.messages.MsgAjouterValeurBidon;
import puissance_quatre.commun.modeles.ModeleMaPage;
import puissance_quatre.commun.valeurs.MaValeur;
import puissance_quatre.dorsal.DorsalMonProjet;
import puissance_quatre.frontal.FrontalMonProjet;


public class AppMonProjet implements NtroAppFx {

	public static void main(String[] args) {
		NtroAppFx.launch(args);
	}

	@Override
	public void registerFrontend(FrontendRegistrarFx registrar) {
		registrar.registerFrontend(FrontalMonProjet.class);
	}

	@Override
	public void registerMessages(MessageRegistrar registrar) {
		registrar.registerMessage(MsgAjouterValeurBidon.class);
	}

	@Override
	public void registerModels(ModelRegistrar registrar) {
		registrar.registerModel(ModeleMaPage.class);
		registrar.registerValue(MaValeur.class);
	}

	@Override
	public void registerBackend(BackendRegistrar registrar) {
		registrar.registerBackend(DorsalMonProjet.class);
	}

}
