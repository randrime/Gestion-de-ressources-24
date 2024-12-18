package main.Modele ;

public class Ressource{
    private String nom ; 
    private int prix ; 

    public Ressource(String nom, int prix){
        this.nom = nom ; 
        this.prix = prix ; 
    }

    // -------- GETTERS -----
    public String getNom() {return this.nom; }
    public int getPrix() {return this.prix; }
}