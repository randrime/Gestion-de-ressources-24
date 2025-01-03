package main.Modele;

public class FruitPicker extends Machine.Recolteuse{
    

    public FruitPicker(Joueur j){
        super(j) ;
    }


    public void setRessource(Ressource ressource) {
        // Logic to set the resource (e.g., adding it to inventory)
        // For example, you might want to store it in an array or list
        // Example implementation:
        System.out.println("Resource set: " + ressource.getNom());
        // Add your logic to manage the resource here
    }

}
