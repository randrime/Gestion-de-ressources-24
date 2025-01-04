package main.Modele;

public class RecetteRessource extends Ressource{
    private String[] ingredient ;

    public RecetteRessource(String nom, int quantite, int prix, String[] ingredients){
        super(nom, quantite, prix) ;
        this.ingredient = ingredients ;
    }

    public String[] getIngredients() {
        return ingredient;
    }
    
}
