package puissance_quatre.maquettes;

import ca.ntro.app.Ntro;
import puissance_quatre.commun.valeurs.Etapes;

public class MaquetteEtapes {

	public static Etapes valeurBidon() {
		Etapes valeur = new Etapes();

		valeur.setUnChiffre(Ntro.random().nextInt(20));
		valeur.setUneChaine(Ntro.random().nextId(4));

		return valeur;
	}

}
