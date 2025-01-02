package main.Modele; 

public class Joueur {
    private String pseudo ; 
    private int joueurX;
    private int joueurY;
    private Ressource[][] inventaire ; 
    private Machine[] machines ;
    private int argent ; 

    public Joueur (String pseudo, int x, int y, int speed, int argent){
        this.pseudo = pseudo ; 
        this.joueurX = x;
        this.joueurY = y;
        this.argent = argent ; 
        this.inventaire = new Ressource[50][50];
        this.machines = new Machine[15] ;
        
    }

    // Ajout d'une machine à l'inventaire
    public <T extends Machine> void addInventaire(T machine){
        for (int i = 0; i < machines.length; i++) {
            if (machines[i]==null) {
                machines[i] = machine;
                return ;
            }
        }
    }

    // Ajout d'une ressource à l'inventaire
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

    //--------- GETTERS ----------
    public String getPseudo() {return this.pseudo; }
    public int getJoueurX() {return this.joueurX ;}
    public int getJoueurY() {return this.joueurY ;}
    public int getArgent(){return this.argent; }
    public Ressource[][] getInvRessources() {return this.inventaire ;}
    public Machine[] getInvMachines(){ return this.machines ; }
    

    //-------- SETTERS --------------
    public void setArgent (int argent){this.argent = argent; }
    public void setJoueurX(int x) {this.joueurX = x;}
    public void setJoueurY(int y) {this.joueurY = y;}

    public void rmMachine(Machine temp) {
        for (int i = 0; i < machines.length; i++) {
            if (machines[i]==temp) {
                machines[i]=null ;
                return ;
            }
        }
    }

}
