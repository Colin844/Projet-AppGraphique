package puissance_quatre.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import puissance_quatre.frontal.SessionPuissanceQuatre;
import puissance_quatre.frontal.evenements.EvtRetourAccueil;

public class VueTutoriel extends ViewFx {

    @FXML
    private Button boutonRetourAccueil;

    @FXML
    private Button boutonProchaineEtape;

    @Override
    public void initialize() {

        Ntro.assertNotNull(boutonRetourAccueil);

        Ntro.assertNotNull(boutonProchaineEtape);

        installerEvtRetourAccueil();

        initialiserBoutonProchaineEtape();

    }

    private void installerEvtRetourAccueil() {

        boutonRetourAccueil.setOnAction(evtFx -> {

            Ntro.newEvent(EvtRetourAccueil.class)
                    .trigger();

        });
    }

    private void initialiserBoutonProchaineEtape() {

        SessionPuissanceQuatre session = Ntro.session();

        boutonProchaineEtape.setOnAction(evtFx -> {

            session.envoyerMsgProchaineEtape();

        });
    }
}
