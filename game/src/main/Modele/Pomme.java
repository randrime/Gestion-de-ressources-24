package main.Modele;

public class Pomme extends RessourceDeBase {
    
   public Pomme(String nom, int quantite, int prix) {
      super(nom, quantite, 10);
   }

   public Pomme(int quantite) {
      super("Pomme", quantite, 5);
   }
    
   @Override
   public void recolter(){}

   @Override
   public Ressource getRessource() {
      return new Pomme("pomme",1,2);
   }

}