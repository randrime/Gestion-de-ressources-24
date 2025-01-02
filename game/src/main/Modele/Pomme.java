package main.Modele;

public class Pomme extends Ressource {
    
     public Pomme(String nom, int quantite, int prix) {
        super(nom, quantite, 10);
     }
    
    @Override
    public void recolter(){}
}