package puissance_quatre.frontal.vues;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.commun.valeurs.Etapes;
import puissance_quatre.frontal.SessionPuissanceQuatre;
import puissance_quatre.frontal.evenements.EvtRetourAccueil;

public class VueTutoriel extends ViewFx {

    @FXML
    private Button boutonRetourAccueil;

    @FXML
    private Button boutonProchaineEtape;

    @FXML
    private Label labelEtapeActuelle;

    @FXML
    private ListView<String> listeEtapes;

    @Override
    public void initialize() {

        Ntro.assertNotNull(boutonRetourAccueil);

        Ntro.assertNotNull(boutonProchaineEtape);

        Ntro.assertNotNull(labelEtapeActuelle);

        Ntro.assertNotNull(listeEtapes);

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

        ModeleTutoriel modeleTutoriel = session.getModeleTutoriel();

        boutonProchaineEtape.setOnAction(evtFx -> {

            session.envoyerMsgProchaineEtape();

            afficherEtapes(modeleTutoriel);

        });
    }

    private void afficherEtapes(ModeleTutoriel modeleTutoriel) {
        List<String> affichageEtapes = new ArrayList<>();

        for (Etapes etape : modeleTutoriel.getNombreEtapes()) {
            if (etape.equals(modeleTutoriel.getEtapeActuelle())) {
                affichageEtapes.add("* " + etape.getNom()); // Utilise getNom()
            } else {
                affichageEtapes.add(etape.getNom());
            }
        }

        listeEtapes.getItems().setAll(affichageEtapes);
    }

}
