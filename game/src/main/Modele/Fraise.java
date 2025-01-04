package main.Modele;

public class Fraise extends RessourceDeBase {
    
   public Fraise(String nom, int quantite, int prix) {
      super(nom, quantite, 10);
   }
    
   @Override
   public void recolter(){}

   public RessourceDeBase getRessourceDeBase() {
      return this ;
   }
}