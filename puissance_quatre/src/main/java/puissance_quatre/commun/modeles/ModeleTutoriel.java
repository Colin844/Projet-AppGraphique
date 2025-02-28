package puissance_quatre.commun.modeles;

import java.util.ArrayList;
import java.util.List;
import ca.ntro.app.models.Model;
import ca.ntro.app.models.WatchJson;
import ca.ntro.app.models.WriteObjectGraph;
import puissance_quatre.commun.valeurs.Etapes;

public class ModeleTutoriel implements Model, WatchJson, WriteObjectGraph {

    private long prochaineEtape = 1;

    public ModeleTutoriel() {

    }

    private List<Etapes> listeEtape = new ArrayList<>();

    private Etapes etapeActuelle;

    public void creerEtape(String nomEtape) {
        listeEtape.add(new Etapes(nomEtape));

    }

    public void changerEtapeCourante(int indiceEtapeCourante) {

        if (indiceEtapeCourante >= 0 && indiceEtapeCourante < listeEtape.size()) {
            this.etapeActuelle = listeEtape.get(indiceEtapeCourante);
        } else {
            System.out.println("Indice d'étape invalide : " + indiceEtapeCourante);
        }

    }

    public void viderEtapes() {
        this.listeEtape.clear();
    }

    public List<Etapes> getListeEtape() {
        return listeEtape;
    }

    public Etapes getEtapeActuelle() {
        return etapeActuelle;
    }
}
