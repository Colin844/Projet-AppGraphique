package puissance_quatre.frontal.fragments;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class FragmentEtape extends ViewFx {

    @FXML
    private Button boutonProchaineEtape;

    @FXML
    private Button boutonEtapePrecedente;

    @FXML
    private Label labelNomPremiereEtape;

    @FXML
    private ImageView monImageView;

    protected Button getBoutonOuvrirPartie() {
        return boutonProchaineEtape;
    }

    @Override
    public void initialize() {
        Ntro.assertNotNull(monImageView);

    }

    public void afficherEtape(String nomBrutEtape) {

        String nomTraduit = this.resources().getString(nomBrutEtape);

        labelNomPremiereEtape.setText(nomTraduit);

        monImageView.setImage(new Image("/images/" + nomBrutEtape + ".PNG"));

        /*
         * String nomVariableTraduction = nomEtape.toLowerCase().replace("é",
         * "e").replace(" ", "");
         * 
         * Ntro.logger().info("nomVariableTraduction = " + nomVariableTraduction);
         * String nomTraduit = this.resources().getString(nomVariableTraduction);
         * 
         * labelNomPremiereEtape.setText(nomTraduit);
         * 
         * String nomImage = nomEtape.toLowerCase().replace(" ", "");
         * 
         * // monImageView.setImage(lesImagesParNom.get(nomEtape));
         * monImageView.setImage(new Image("/images/" + nomImage + ".PNG"));
         * 
         */
    }

}
