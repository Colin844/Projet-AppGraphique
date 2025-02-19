package puissance_quatre.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import puissance_quatre.frontal.evenements.EvtRetourAccueil;

public class VueTutoriel extends ViewFx {

    @FXML
    private Button boutonRetourAccueil;

    @Override
    public void initialize() {

        Ntro.assertNotNull(boutonRetourAccueil);

        installerEvtRetourAccueil();

    }

    private void installerEvtRetourAccueil() {

        boutonRetourAccueil.setOnAction(evtFx -> {

            Ntro.newEvent(EvtRetourAccueil.class)
                    .trigger();

        });
    }
}
