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

    private List<Etapes> nombreEtapes = new ArrayList<>();
}
