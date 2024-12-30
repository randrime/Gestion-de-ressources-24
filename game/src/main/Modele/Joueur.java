package main.Modele; 

public class Joueur {
    private String pseudo ; 
    private int joueurX;
    private int joueurY;
    private int joueurSpeed; 
    private Ressource[][] inventaire ; 
    private Machine[][] machines ;
    private int argent ; 

    public Joueur (String pseudo, int x, int y, int speed, int argent){
        this.pseudo = pseudo ; 
        this.joueurX = x;
        this.joueurY = y;
        this.joueurSpeed = speed; // Vitesse du joueur : déplacement case par case
        this.argent = argent ; 
        this.inventaire = new Ressource[50][50];
        this.machines = new Machine[2][5] ;
        
    }

    public <T extends Machine> void addInventaire(T machine){
        for (int i = 0; i < machines.length; i++) {
            for (int j = 0; j < machines[i].length; j++) {
                if (machines[i][j]==null) {
                    machines[i][j] = machine;
                    return ;
                }
            }
        }
    }

    public <T extends Ressource> void addInventaire(T ressource){
        for (int i = 0; i < inventaire.length; i++) {
            for (int j = 0; j < inventaire[i].length; j++) {
                if (inventaire[i][j]==null) {
                    inventaire[i][j] = ressource;
                    return ;
                }
            }
        }
    }

    public void moveUp() {
        joueurY -= joueurSpeed ;
    }

    public void moveDown() {
        joueurY += joueurSpeed;
    }

    public void moveLeft() {
        joueurX -= joueurSpeed ;
    }

    public void moveRight() {
        joueurX += joueurSpeed ;
    }

    //--------- GETTERS ----------
    public String getPseudo() {return this.pseudo; }
    public int getJoueurX() {return this.joueurX ;}
    public int getJoueurY() {return this.joueurY ;}
    public int getJoueurSpeed() {return this.joueurSpeed ; }
    public int getArgent(){return this.argent; }
    public Ressource[][] getInvRessources() {return this.inventaire ;}
    public Machine[][] getInvMachines(){ return this.machines ; }

    public void setJoueurX(int x) {this.joueurX=x;}
    public void setJoueurY(int y) {this.joueurY=y;}

}
