package main.Modele;

public class Pasteque extends RessourceDeBase {
    
   public Pasteque(String nom, int quantite, int prix) {
      super(nom, quantite, 10);
   }
    
   @Override
   public void recolter(){}

   public RessourceDeBase getRessourceDeBase() {
      return this ;
   }
}
