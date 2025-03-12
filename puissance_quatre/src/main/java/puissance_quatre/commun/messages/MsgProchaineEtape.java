package puissance_quatre.commun.messages;

import ca.ntro.app.messages.Message;
import puissance_quatre.commun.modeles.ModeleTutoriel;
import puissance_quatre.commun.valeurs.Etapes;

public class MsgProchaineEtape extends Message<MsgProchaineEtape> {

	private Etapes valeur;

	public Etapes getValeur() {
		return valeur;
	}

	public MsgProchaineEtape setValeur(Etapes valeur) {

		this.valeur = valeur;

		return this;
	}

	public void ajouterA(ModeleTutoriel modeleTutoriel) {
		modeleTutoriel.ajouterValeur(valeur);
	}

}
