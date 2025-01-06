package main.Modele;

public class Banane extends RessourceDeBase {
    
   public Banane(String nom, int quantite, int prix) {
      super(nom, quantite, 10);
   }

   public Banane(int quantite) {
      super("Banane", quantite, 5);
   }
    
   @Override
   public void recolter(){}
   
   @Override
   public Ressource getRessource() {
      return new Banane("banane",1,6) ;
   }
}
