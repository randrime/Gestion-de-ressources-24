package main.Modele;

public class Banane extends RessourceDeBase {
    
   public Banane(String nom, int quantite, int prix) {
      super(nom, quantite, 10);
   }
    
   @Override
   public void recolter(){}
   
   public RessourceDeBase getRessourceDeBase() {
      return this ;
   }
}
