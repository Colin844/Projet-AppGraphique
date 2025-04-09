package puissance_quatre.maquettes;

import java.util.List;

import ca.ntro.app.models.ModelValue;
import puissance_quatre.commun.NomEtape;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class MaquetteEtapes implements ModelValue {

    public static void initialiserTutoriel(ModeleTutoriel tutoriel) {

        tutoriel.viderEtapes();

        List<String> etapes = List.of(NomEtape.UN.toString(),
                NomEtape.DEUX.toString(),
                NomEtape.TROIS.toString(),
                NomEtape.QUATRE.toString(),
                NomEtape.CINQ.toString(),
                NomEtape.SIX.toString(),
                NomEtape.SEPT.toString(),
                NomEtape.HUIT.toString(),
                NomEtape.NEUF.toString());

        for (String nomEtape : etapes) {

            tutoriel.creerEtape(nomEtape);

        }
    }
}
