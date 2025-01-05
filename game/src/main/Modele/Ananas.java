package main.Modele;

public class Ananas extends RessourceDeBase {
    
   public Ananas(String nom,int quantite,int prix) {
      super(nom, quantite, 10);
   }
    
   @Override
   public void recolter(){}

   @Override
   public Ressource getRessource() {
      return new Ananas("ananas",1,3) ;
   }
}
