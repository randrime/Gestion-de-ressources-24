package main.Modele;

public class RessourceDeBase extends Ressource implements TypeCase{

    public RessourceDeBase(String nom, int quantite, int prix){
        super(nom, quantite, prix) ;
    }

    @Override
    public void recolter() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recolter'");
    }

}
