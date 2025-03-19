package puissance_quatre.commun.valeurs;

import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.models.ModelValue;
import puissance_quatre.frontal.fragments.FragmentEtape;

public class Etapes implements ModelValue {

    private String id;
    private String nom;
    private int numero;
    private int nombre;

    public Etapes() {

    }

    public Etapes(String nomEtape) {
        this.nom = nomEtape;
    }

    public void setId(int nombre) {
        this.nombre = nombre;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getNumero() {
        return numero;
    }

    public int getNombre() {
        return nombre;
    }

    public FragmentEtape creerFragment(ViewLoader<FragmentEtape> viewLoaderEtape) {
        return viewLoaderEtape.createView();
    }

    public void afficherSur(FragmentEtape fragment) {
        fragment.afficherEtape(nom);
    }

}
