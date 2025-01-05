package main.Modele ;

public abstract class Ressource{
    private String nom ; 
    private int quantite ; 
    private int prix ; 
    private int quantiteMax ;

    public Ressource(String nom,int quantite, int prix){
        this.nom = nom ; 
        this.quantite = quantite ; 
        this.prix = prix ; 
        this.quantiteMax = 10 ;
    }
    
    // -------- GETTERS -------
    public String getNom() {return this.nom; }
    public int getPrix() {return this.prix; }
    public int getQuantite(){ return this.quantite; }

    // --------- SETTERS ----------
    public void setQuantite(int quantite){
        this.quantite = quantite ;
    }

    public int getQuantiteMax() {return this.quantiteMax ;}
 
}