package puissance_quatre.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.Ntro;
import ca.ntro.app.models.Model;
import ca.ntro.app.models.WatchJson;
import ca.ntro.app.models.WriteObjectGraph;
import javafx.scene.control.CheckBox;
import puissance_quatre.commun.messages.MsgEtapePrecedente;
import puissance_quatre.commun.messages.MsgTutorielTermine;
import puissance_quatre.commun.valeurs.Etapes;
import puissance_quatre.frontal.vues.VueTutoriel;

public class ModeleTutoriel implements Model, WatchJson, WriteObjectGraph {

    private long prochaineEtape = 1;

    public ModeleTutoriel() {

    }

    private List<Etapes> listeEtape = new ArrayList<>();
    private int indiceEtapeCourante = 0;

    public void creerEtape(String nomEtape) {
        listeEtape.add(new Etapes(nomEtape));

    }

    public void prochaineEtape() {

        if (this.indiceEtapeCourante < this.listeEtape.size() - 1) {
            this.indiceEtapeCourante++;
        } else {
            this.indiceEtapeCourante = 0;
        }

    }

    public void viderEtapes() {
        this.listeEtape.clear();
    }

    public List<Etapes> getListeEtape() {
        return listeEtape;
    }

    public Etapes getEtapeActuelle() {
        return listeEtape.get(indiceEtapeCourante);
    }

    public void afficherSur(VueTutoriel vue) {
        vue.viderListeEtapes();

        for (int i = 0; i < listeEtape.size(); i++) {
            Etapes etape = listeEtape.get(i);
            String nomBrut = etape.getNom();
            boolean etapeActive = (etape == getEtapeActuelle());

            if (etapeActive) {
                vue.afficherEtapeActuelle(etape);
            }

            vue.ajouterEtape(nomBrut, etape, etapeActive, i);

        }

    }

    public void etapePrecedente() {
        if (this.indiceEtapeCourante != 0) {
            this.indiceEtapeCourante--;
        } else {
            this.indiceEtapeCourante = 8;
        }
    }

    public void cocherEtape(int indiceEtape) {
        this.listeEtape.get(indiceEtape).setEstComplete(true);

    }

    public void cocherEtapeCourante() {
        cocherEtape(indiceEtapeCourante);
    }

    public void enregistrerEtapeComplete(Etapes etape) {
        etape.setEstComplete(true);
    }

    public void ajouterEtapeFinale() {
        Etapes etapeFinale = new Etapes("etape_finale");
        etapeFinale.setEstComplete(true);
        listeEtape.add(etapeFinale);
        indiceEtapeCourante = listeEtape.size() - 1;
    }

    public void verifierEtapesCompletes() {
        boolean toutesEtapesCompletes = true;

        for (Etapes etape : listeEtape) {
            if (!etape.getEstComplete()) {
                toutesEtapesCompletes = false;
                break;
            }
        }

        if (toutesEtapesCompletes) {
            Ntro.newMessage(MsgTutorielTermine.class)
                    .send();
        }
    }

}
