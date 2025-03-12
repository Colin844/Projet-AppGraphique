package pong.commun.valeurs;

import ca.ntro.app.models.ModelValue;

public class RendezVous implements ModelValue {
	
	private String idRendezVous;
	private Joueur premierJoueur;

	public RendezVous() {
	}

	public RendezVous(String idRendezVous, Joueur premierJoueur) {
		this.idRendezVous = idRendezVous;
		this.premierJoueur = premierJoueur;
	}
	
	protected Joueur premierJoueur() {
		return premierJoueur;
	}

	@Override
	public String toString() {
		return premierJoueur.nomComplet();
	}

}
