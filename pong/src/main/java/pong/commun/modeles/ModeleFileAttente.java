package pong.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.WatchJson;
import ca.ntro.app.models.WriteObjectGraph;
import pong.commun.valeurs.Joueur;
import pong.commun.valeurs.RendezVous;

public class ModeleFileAttente implements Model, WatchJson, WriteObjectGraph {

    private long prochainIdRendezVous = 1;

    public ModeleFileAttente() {

    }

    private List<RendezVous> rendezVousDansOrdre = new ArrayList<>();

    public void ajouterRendezVous(Joueur premierJoueur) {

        String idRendezVous = genererIdRendezVous();

        RendezVous rendezVous = new RendezVous(idRendezVous, premierJoueur);

        rendezVousDansOrdre.add(rendezVous);
    }

    private String genererIdRendezVous() {
        String idRendezVous = String.valueOf(prochainIdRendezVous);
        prochainIdRendezVous++;

        return idRendezVous;
    }
}
