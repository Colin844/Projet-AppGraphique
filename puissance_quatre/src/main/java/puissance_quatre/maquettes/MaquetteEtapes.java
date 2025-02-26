package puissance_quatre.maquettes;

import java.util.List;

import ca.ntro.app.models.ModelValue;
import puissance_quatre.commun.modeles.ModeleTutoriel;

public class MaquetteEtapes implements ModelValue {

    public static void initialiserTutoriel(ModeleTutoriel tutoriel) {

        tutoriel.viderEtapes();

        List<String> etapes = List.of("Étape 1,",
                "Étape 2",
                "Étape 3",
                "Étape 4",
                "Étape 5");

        for (String nomEtape : etapes) {

            tutoriel.creerEtape(nomEtape);

        }
    }
}
