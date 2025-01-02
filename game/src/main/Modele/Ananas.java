package main.Modele;

public class Ananas extends Ressource {
    
     public Ananas(String nom,int quantite,int prix) {
        super(nom, quantite, 10);
     }
    
    @Override
    public void recolter(){}
}
