package puissance_quatre.commun.modeles;

import java.util.ArrayList;
import java.util.List;
import ca.ntro.app.models.Model;
import ca.ntro.app.models.WatchJson;
import ca.ntro.app.models.WriteObjectGraph;
import puissance_quatre.commun.valeurs.Etapes;
import puissance_quatre.frontal.vues.VueTutoriel;
import puissance_quatre.maquettes.MaquetteEtapes;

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
        for (Etapes etape : listeEtape) {

            String nomBrut = etape.getNom();
            boolean etapeActive = false;

            if (etape == getEtapeActuelle()) {
                etapeActive = true;
                vue.afficherEtapeActuelle(etape);
            }

            vue.ajouterEtape(nomBrut, etapeActive);

        }

    }

    public void etapePrecedente() {
        if (this.indiceEtapeCourante != 0) {
            this.indiceEtapeCourante--;
        } else {
            this.indiceEtapeCourante = 4;
        }
    }
}
