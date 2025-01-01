package main.Modele;

public class Pasteque extends Ressource {
    
     public Pasteque(String nom, int quantite, int prix) {
        super(nom, quantite, 10);
     }
    
    @Override
    public void recolter(){}
}
