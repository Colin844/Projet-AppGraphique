package pong.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import pong.frontal.evenements.EvtAfficherPartie;

public class VueFileAttente extends ViewFx {

    @FXML
    private Button boutonDebuterPartie;

    @Override
    public void initialize() {

        Ntro.assertNotNull(boutonDebuterPartie);

        installerEvtAfficherPartie();
    }

    private void installerEvtAfficherPartie() {

        boutonDebuterPartie.setOnAction(evtFx -> {

            Ntro.newEvent(EvtAfficherPartie.class)
                    .trigger();

        });
    }

}
