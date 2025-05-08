package puissance_quatre.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import ca.ntro.app.frontend.ViewLoader;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.Pane;
import puissance_quatre.commun.messages.MsgCocherEtapeActuelle;
import puissance_quatre.commun.messages.MsgEtapeCochee;
import puissance_quatre.commun.messages.MsgEtapePrecedente;
import puissance_quatre.commun.messages.MsgProchaineEtape;
import puissance_quatre.commun.messages.MsgToutesEtapesCompletees;
import puissance_quatre.commun.monde2d.MondePuissanceQuatre2d;
import puissance_quatre.commun.valeurs.Etapes;
import puissance_quatre.frontal.controles.CanvasTutoriel;
import puissance_quatre.frontal.evenements.EvtRetourAccueil;
import puissance_quatre.frontal.fragments.FragmentEtape;

public class VueTutoriel extends ViewFx {

    private ViewLoader<FragmentEtape> viewLoaderEtape;

    public ViewLoader<FragmentEtape> getViewLoaderEtape() {
        return viewLoaderEtape;
    }

    public void setViewLoaderEtape(ViewLoader<FragmentEtape> viewLoaderEtape) {
        this.viewLoaderEtape = viewLoaderEtape;
    }

    @FXML
    private Button boutonRetourAccueil;

    @FXML
    private Button boutonProchaineEtape;

    @FXML
    private Button boutonEtapePrecedente;

    @FXML
    private Button boutonEtapeCompletee;

    @FXML
    private Label labelEtapeActuelle;

    @FXML
    private ListView<CheckBox> listeEtapes;

    @FXML
    private Pane conteneurEtape;

    @FXML
    private CanvasTutoriel canvasTutoriel;

    @FXML
    private Label titreTutoriel;

    @Override
    public void initialize() {

        Ntro.assertNotNull(boutonRetourAccueil);

        Ntro.assertNotNull(boutonProchaineEtape);

        Ntro.assertNotNull(labelEtapeActuelle);

        Ntro.assertNotNull(listeEtapes);

        Ntro.assertNotNull(conteneurEtape);

        Ntro.assertNotNull(boutonEtapePrecedente);

        Ntro.assertNotNull(boutonEtapeCompletee);

        Ntro.assertNotNull(canvasTutoriel);

        installerEvtRetourAccueil();

        initialiserBoutonProchaineEtape();

        initialiserBoutonEtapePrecedente();

        initialiserBoutonEtapeCompletee();

    }

    private void installerEvtRetourAccueil() {

        boutonRetourAccueil.setOnAction(evtFx -> {

            Ntro.newEvent(EvtRetourAccueil.class)
                    .trigger();

        });
    }

    private void initialiserBoutonProchaineEtape() {

        boutonProchaineEtape.setOnAction(evtFx -> {

            Ntro.newMessage(MsgProchaineEtape.class)
                    .send();

        });
    }

    private void initialiserBoutonEtapePrecedente() {

        boutonEtapePrecedente.setOnAction(evtFx -> {

            Ntro.newMessage(MsgEtapePrecedente.class)
                    .send();

        });
    }

    private void initialiserBoutonEtapeCompletee() {

        boutonEtapeCompletee.setOnAction(evtFx -> {

            Ntro.newMessage(MsgCocherEtapeActuelle.class)
                    .send();

        });
    }

    public void viderListeEtapes() {
        listeEtapes.getItems().clear();
    }

    public void ajouterEtape(String nomBrutEtape, Etapes etape, boolean etapeActive, int indiceEtape) {
        String nomTraduit = this.resources().getString(nomBrutEtape);

        if (etapeActive) {
            nomTraduit = "* " + nomTraduit;
        }

        CheckBox checkBox = new CheckBox(nomTraduit);
        checkBox.setSelected(etape.getEstComplete());

        checkBox.setOnAction(e -> {
            boolean complete = checkBox.isSelected();
            etape.setEstComplete(complete);

            Ntro.newMessage(MsgEtapeCochee.class)
                    .setIndiceEtape(indiceEtape)
                    .send();

            if (complete) {
                afficherEtapeActuelle(etape);
            }

            boolean toutesCochees = listeEtapes.getItems().stream()
                    .allMatch(check -> check.isSelected());

            if (toutesCochees) {
                Ntro.newMessage(MsgToutesEtapesCompletees.class)
                        .send();
            }
        });

        listeEtapes.getItems().add(checkBox);
    }

    public void afficherEtapeActuelle(Etapes etapeActuelle) {

        FragmentEtape fragment = etapeActuelle.creerFragment(viewLoaderEtape);

        etapeActuelle.afficherSur(fragment);

        conteneurEtape.getChildren().clear();
        conteneurEtape.getChildren().add(fragment.rootNode());
    }

    public void viderCanvas() {
        canvasTutoriel.vider();
    }

    public void afficherImagesParSeconde(String fps) {
        canvasTutoriel.afficherFps(fps);
    }

    public void afficherPuissanceQuatre2d(MondePuissanceQuatre2d mondePuissanceQuatre2d) {
        mondePuissanceQuatre2d.drawOn(canvasTutoriel);
    }

}
