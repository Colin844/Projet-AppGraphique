public class MsgAjouterRendezVous extends Message<MsgAjouterRendezVous> {
    
    private Joueur premierJoueur;

    public MsgAjouterRendezVous setPremierJoueur(Joueur premierJoueur) {
    this.premierJoueur = premierJoueur;

    return this;
}

public void ajouterA(ModeleFileAttente fileAttente) {

    fileAttente.ajouterRendezVous(premierJoueur);
    
}
}
