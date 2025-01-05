package main.Modele;

public class Pomme extends RessourceDeBase {
    
   public Pomme(String nom, int quantite, int prix) {
      super(nom, quantite, 10);
   }
    
   @Override
   public void recolter(){}

   @Override
   public Ressource getRessource() {
      return new Pomme("pomme",1,2);
   }

}