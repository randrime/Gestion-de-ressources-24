package main.Modele; 

public class Joueur {
    private String pseudo ; 
    private Point position ; 
    private Ressource[][] inventaire ; 
    private int argent ; 

    public Joueur (String pseudo, Point position, int argent){
        this.pseudo = pseudo ; 
        this.position = position ; //la position initiale du joueur
        this.argent = argent ; 
        this.inventaire = new Ressource[50][50]; 
        
    }

    //--------- GETTERS ----------
    public String getPseudo() {return this.pseudo; }
    public Point getPosition() {return this.position; }
    public int getArgent(){return this.argent; }

}
