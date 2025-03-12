package puissance_quatre.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import puissance_quatre.frontal.evenements.EvtAfficherMaPage;

public class VueAccueil extends ViewFx {
	

	@FXML
	private Button boutonAfficherMaPage;

	@Override
	public void initialize() {

		Ntro.assertNotNull(boutonAfficherMaPage);
		
		installerEvtAfficherMaPage();
	}

	private void installerEvtAfficherMaPage() {
		
		EvtAfficherMaPage evtNtro = Ntro.newEvent(EvtAfficherMaPage.class);

		boutonAfficherMaPage.setOnAction(evtFx -> {
			
			evtNtro.trigger();
		});
	}
}
