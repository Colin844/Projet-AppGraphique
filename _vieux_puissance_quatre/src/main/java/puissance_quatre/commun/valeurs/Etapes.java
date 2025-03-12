package puissance_quatre.commun.valeurs;

import ca.ntro.app.models.ModelValue;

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

}
