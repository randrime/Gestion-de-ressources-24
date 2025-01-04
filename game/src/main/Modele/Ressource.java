package main.Modele ;

public abstract class Ressource{
    private String nom ; 
    private int quantite ; 
    private int prix ; 
    private int maxquantite ;

    public Ressource(String nom,int quantite, int prix){
        this.nom = nom ; 
        this.quantite = quantite ; 
        this.prix = prix ; 
        this.maxquantite = 10 ;
    }

    // -------- GETTERS -------
    public String getNom() {return this.nom; }
    public int getPrix() {return this.prix; }
    public int getQuantite(){ return this.quantite; }
    public int getMaxQuantite(){ return this.maxquantite ;}

    // --------- SETTERS ----------
    public void setQuantite(int quantite){
        this.quantite = quantite ;
    }

}