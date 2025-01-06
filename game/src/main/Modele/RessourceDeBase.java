package main.Modele;

public abstract class RessourceDeBase extends Ressource implements TypeCase{

    public RessourceDeBase(String nom, int quantite, int prix){
        super(nom, quantite, prix) ;
    }

    @Override
    public Ressource getRessource() {
        return this; 
    }

}
