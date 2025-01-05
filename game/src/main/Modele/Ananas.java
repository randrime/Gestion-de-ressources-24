package main.Modele;

public class Ananas extends RessourceDeBase {
    
   public Ananas(String nom,int quantite,int prix) {
      super(nom, quantite, 10);
   }

   public Ananas(int quantite) {
      super("Ananas", quantite,5);
   }
    
   @Override
   public void recolter(){}

   @Override
   public Ressource getRessource() {
      return new Ananas("ananas",1,3) ;
   }
}
