package main.Modele;

public class Fraise extends Ressource {
    
     public Fraise(String nom, int quantite, int prix) {
        super(nom, quantite, 10);
     }
    
    @Override
    public void recolter(){}
}