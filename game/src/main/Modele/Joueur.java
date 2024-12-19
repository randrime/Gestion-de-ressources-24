<<<<<<< HEAD

=======
package main.Modele ;
>>>>>>> 5804ef524581e32dacb967d033ae42a3776681dd

public class Joueur {
    private String pseudo ; 
    private Point position ; 
    private Ressource[][] inventaire ; 
<<<<<<< HEAD
    private int argent ; 
=======
>>>>>>> 5804ef524581e32dacb967d033ae42a3776681dd

    public Joueur (String pseudo, Point position){
        this.pseudo = pseudo ; 
        this.position = position ; //la position initiale du joueur
        this.inventaire = new Ressource[50][50]; 
    }
<<<<<<< HEAD

    //--------- GETTERS ----------
    public String getPseudo() {return this.pseudo; }
    public Point getPosition() {return this.position; }
    public int getArgent(){return this.argent; }

=======
>>>>>>> 5804ef524581e32dacb967d033ae42a3776681dd
}
