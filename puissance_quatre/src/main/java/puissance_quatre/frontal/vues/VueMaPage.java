package puissance_quatre.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import puissance_quatre.commun.messages.MsgAjouterValeurBidon;
import puissance_quatre.frontal.evenements.EvtAfficherAccueil;
import puissance_quatre.maquettes.MaquetteValeurs;

public class VueMaPage extends ViewFx {

	@FXML
	private Button boutonRetourAccueil;

	@FXML
	private Button boutonAjouterValeur;

	@FXML
	private Label labelTexteMonModele;

	@Override
	public void initialize() {

		Ntro.assertNotNull(boutonRetourAccueil);
		Ntro.assertNotNull(boutonAjouterValeur);
		Ntro.assertNotNull(labelTexteMonModele);
		
		installerEvtAfficherAccueil();
		installerMsgAjouterValeur();
	}

	private void installerMsgAjouterValeur() {
		boutonAjouterValeur.setOnAction(evtFx -> {
			Ntro.newMessage(MsgAjouterValeurBidon.class)
			    .setValeur(MaquetteValeurs.valeurBidon())
		        .send();
		});

	}

	private void installerEvtAfficherAccueil() {
		boutonRetourAccueil.setOnAction(evtFx -> {

			Ntro.newEvent(EvtAfficherAccueil.class)
			    .trigger();

		});
	}

	public void afficherMonModeleEnModeTexte(String texteModele) {
		labelTexteMonModele.setText(texteModele);
	}


}
