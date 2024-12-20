package main.Modele ;

public abstract class Ressource{
    protected String nom ; 
    protected int prix ; 

    public Ressource(String nom, int prix){
        this.nom = nom ; 
        this.prix = prix ; 
    }

    // -------- GETTERS -------
    public String getNom() {return this.nom; }
    public int getPrix() {return this.prix; }

    // -------- MÉTHODES -------
    public abstract void recolter();



}