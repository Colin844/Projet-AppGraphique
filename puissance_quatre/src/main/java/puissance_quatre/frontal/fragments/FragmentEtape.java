package puissance_quatre.frontal.fragments;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.scene.control.Label;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class FragmentEtape extends ViewFx {

    @FXML
    private Button boutonProchaineEtape;

    @FXML
    private Button boutonEtapePrecedente;

    @FXML
    private Label labelNomPremiereEtape;

    protected Button getBoutonOuvrirPartie() {
        return boutonProchaineEtape;
    }

    @Override
    public void initialize() {
        Ntro.assertNotNull(boutonProchaineEtape);
        Ntro.assertNotNull(boutonEtapePrecedente);
        Ntro.assertNotNull(labelNomPremiereEtape);

    }

    public void afficherEtape(String nomEtape) {
        labelNomPremiereEtape.setText(nomEtape);
    }

}
