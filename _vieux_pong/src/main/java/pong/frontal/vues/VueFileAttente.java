package pong.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import pong.frontal.SessionPong;
import pong.frontal.evenements.EvtAfficherPartie;

public class VueFileAttente extends ViewFx {

    @FXML
    private Button boutonSInscrire;

    @FXML
    private Button boutonDebuterPartie;

    @FXML
    private javafx.scene.control.Label labelRendezVous;

    @Override
    public void initialize() {

        Ntro.assertNotNull(boutonSInscrire);
        Ntro.assertNotNull(boutonDebuterPartie);
        Ntro.assertNotNull(labelRendezVous);

        labelRendezVous.setText("TEST\n\nTEST\n\nTEST\n\nTEST");

        installerEvtAfficherPartie();

        initialiserBoutonSInscrire();
    }

    private void installerEvtAfficherPartie() {

        boutonDebuterPartie.setOnAction(evtFx -> {

            Ntro.newEvent(EvtAfficherPartie.class)
                    .trigger();

        });
    }

    private void initialiserBoutonSInscrire() {

        SessionPong session = Ntro.session();

        boutonSInscrire.setOnAction(evtFx -> {

            session.envoyerMsgAjouterRendezVous();
        });
    }

}
