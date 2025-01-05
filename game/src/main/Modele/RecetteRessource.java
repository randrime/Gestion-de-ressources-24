package main.Modele;

public class RecetteRessource extends Ressource{
    private String[] ingredients ;

    public RecetteRessource(String nom, int quantite, int prix, String[] ingredients){
        super(nom, quantite, prix) ;
        this.ingredients = ingredients ;
    }

    public String[] getIngredients() {
        return ingredients;
    }
    
}
