package main.Modele ;

public class Joueur {
    private String pseudo ; 
    private Point position ; 
    private Ressource[][] inventaire ; 

    public Joueur (String pseudo, Point position){
        this.pseudo = pseudo ; 
        this.position = position ; //la position initiale du joueur
        this.inventaire = new Ressource[50][50]; 
    }
}
