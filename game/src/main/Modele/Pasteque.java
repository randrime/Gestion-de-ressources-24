package main.Modele;

public class Pasteque extends RessourceDeBase {
    
   public Pasteque(String nom, int quantite, int prix) {
      super(nom, quantite, 10);
   }

   public Pasteque(int quantite) {
      super("Pasteque", quantite,5);
   }
    
   @Override
   public void recolter(){}

   @Override
   public Ressource getRessource() {
      return new Pasteque("pasteque",1,4) ;
   }
}
