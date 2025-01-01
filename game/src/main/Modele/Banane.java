package main.Modele;

public class Banane extends Ressource {
    
     public Banane(String nom, int quantite, int prix) {
        super(nom, quantite, 10);
     }
    
    @Override
    public void recolter(){}
}
