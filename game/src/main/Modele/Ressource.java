package main.Modele ;

public abstract class Ressource extends TypeCase{
    private String nom ; 
    private int quantite ; 
    private int prix ; 

    public Ressource(String nom,int quantite, int prix){
        this.nom = nom ; 
        this.quantite = quantite ; 
        this.prix = prix ; 
    }
    
    // -------- GETTERS -------
    public String getNom() {return this.nom; }
    public int getPrix() {return this.prix; }
    public int getQuantite(){ return this.quantite; }

    // --------- SETTERS ----------
    public void setQuantite(int quantite){
        this.quantite = quantite ;
    }

    // -------- MÉTHODES -------
    public abstract void recolter();

}