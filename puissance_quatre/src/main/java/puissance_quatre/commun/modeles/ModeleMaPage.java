package puissance_quatre.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.models.Model;
import puissance_quatre.commun.valeurs.MaValeur;
import puissance_quatre.frontal.vues.VueMaPage;

public class ModeleMaPage implements Model {
	
	private boolean estCeVrai = false;
	private List<MaValeur> maListe = new ArrayList<>();

	public boolean getEstCeVrai() {
		return estCeVrai;
	}

	public void setEstCeVrai(boolean estCeVrai) {
		this.estCeVrai = estCeVrai;
	}

	public List<MaValeur> getMaListe() {
		return maListe;
	}

	public void setMaListe(List<MaValeur> maListe) {
		this.maListe = maListe;
	}
	
	public String toString() {

		StringBuilder builder = new StringBuilder();
		int numeroValeur = 1;
		
		builder.append("Est-ce que c'est vrai?: ");
		if(estCeVrai) {
			builder.append("OUI!!!");
		}else {
			builder.append("non :(");
		}

		builder.append("\n\n");
		builder.append("Et voici les valeurs:\n\n");

		for(MaValeur valeur : maListe) {

			builder.append(numeroValeur);
			builder.append(". ");
			builder.append(valeur.toString());
			builder.append("\n");

			numeroValeur++;
		}

		return builder.toString();
	}

	public void afficherSur(VueMaPage vueMaPage) {
		vueMaPage.afficherMonModeleEnModeTexte(this.toString());
	}

	public void ajouterValeur(MaValeur valeur) {
		maListe.add(valeur);
	}

	public void viderValeurs() {
		maListe.clear();
	}

}
