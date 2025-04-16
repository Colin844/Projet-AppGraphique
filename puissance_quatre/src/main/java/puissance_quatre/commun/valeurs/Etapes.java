package puissance_quatre.commun.valeurs;

import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.models.ModelValue;
import puissance_quatre.frontal.fragments.FragmentEtape;

public class Etapes implements ModelValue {

    private String id;
    private String nom;
    private String valeur;
    private String nomImage;
    private boolean estComplete = false;

    public Etapes() {

    }

    public Etapes(String nomEtape) {
        this.nom = nomEtape;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }

    public void setEstComplete(boolean estComplete) {
        this.estComplete = estComplete;
    }

    public boolean getEstComplete() {
        return estComplete;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getValeur() {
        return valeur;
    }

    public String getNomImage() {
        return nomImage;
    }

    public void setNomImage(String nomImage) {
        this.nomImage = nomImage;
    }

    public FragmentEtape creerFragment(ViewLoader<FragmentEtape> viewLoaderEtape) {
        return viewLoaderEtape.createView();
    }

    public void afficherSur(FragmentEtape fragment) {
        fragment.afficherEtape(nom);
    }
}
