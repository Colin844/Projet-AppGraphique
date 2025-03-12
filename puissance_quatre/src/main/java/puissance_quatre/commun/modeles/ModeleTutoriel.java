package puissance_quatre.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.models.Model;
import puissance_quatre.commun.valeurs.Etapes;
import puissance_quatre.frontal.vues.VueTutoriel;

public class ModeleTutoriel implements Model {

	private boolean estCeVrai = false;
	private List<Etapes> maListe = new ArrayList<>();

	public boolean getEstCeVrai() {
		return estCeVrai;
	}

	public void setEstCeVrai(boolean estCeVrai) {
		this.estCeVrai = estCeVrai;
	}

	public List<Etapes> getMaListe() {
		return maListe;
	}

	public void setMaListe(List<Etapes> maListe) {
		this.maListe = maListe;
	}

	public String toString() {

		StringBuilder builder = new StringBuilder();
		int numeroValeur = 1;

		builder.append("Est-ce que c'est vrai?: ");
		if (estCeVrai) {
			builder.append("OUI!!!");
		} else {
			builder.append("non :(");
		}

		builder.append("\n\n");
		builder.append("Et voici les valeurs:\n\n");

		for (Etapes valeur : maListe) {

			builder.append(numeroValeur);
			builder.append(". ");
			builder.append(valeur.toString());
			builder.append("\n");

			numeroValeur++;
		}

		return builder.toString();
	}

	public void afficherSur(VueTutoriel vueMaPage) {
		vueMaPage.afficherMonModeleEnModeTexte(this.toString());
	}

	public void ajouterValeur(Etapes valeur) {
		maListe.add(valeur);
	}

	public void viderValeurs() {
		maListe.clear();
	}

}
