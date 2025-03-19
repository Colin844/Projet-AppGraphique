package puissance_quatre.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import puissance_quatre.frontal.evenements.EvtLancerTutoriel;

public class VueAccueil extends ViewFx {

    @FXML
    private Button boutonLancerTutoriel;

    @Override
    public void initialize() {

        Ntro.assertNotNull(boutonLancerTutoriel);

        installerEvtLancerTutoriel();

    }

    public void installerEvtLancerTutoriel() {

        boutonLancerTutoriel.setOnAction(evtFx -> {

            Ntro.newEvent(EvtLancerTutoriel.class)
                    .trigger();

        });
    }
}
