package main.Modele;

public class Fraise extends RessourceDeBase {
    
   public Fraise(String nom, int quantite, int prix) {
      super(nom, quantite, 10);
   }
     
   public Fraise(int quantite) {
      super("Fraise", quantite,5);
   }
    
   @Override
   public void recolter(){}

   @Override
   public Ressource getRessource() {
      return new Fraise("fraise",1,4) ;
   }
}