package pong.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import pong.frontal.SessionPong;

public class VueFileAttente extends ViewFx {

	@FXML
	private Button boutonSInscrire;

	@FXML
	private VBox conteneurRendezVous;

	@Override
	public void initialize() {

		Ntro.assertNotNull(boutonSInscrire);

		Ntro.assertNotNull(conteneurRendezVous);

		initialiserBoutonSInscrire();
	}

	private void initialiserBoutonSInscrire() {

		SessionPong session = Ntro.session();

		boutonSInscrire.setOnAction(evtFx -> {

			session.envoyerMsgAjouterRendezVous();

		});
	}

	public void afficherRendezVousEnTexte(String texteRendezVous) {
		// rien
	}
}
