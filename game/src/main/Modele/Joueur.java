package main.Modele; 

public class Joueur {
    private String pseudo ; 
    private int joueurX;
    private int joueurY;
    private Ressource[] inventaire ; 
    private Machine[] machines ;
    private int argent ; 

    public Joueur (String pseudo, int x, int y, int speed, int argent){
        this.pseudo = pseudo ; 
        this.joueurX = x;
        this.joueurY = y;
        this.argent = argent ; 
        this.inventaire = new Ressource[50];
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
            if (inventaire[i]==null) {
                inventaire[i] = ressource;
                return ;
            }
        }
    }

    //--------- GETTERS ----------
    public String getPseudo() {return this.pseudo; }
    public int getJoueurX() {return this.joueurX ;}
    public int getJoueurY() {return this.joueurY ;}
    public int getArgent(){return this.argent; }
    public Ressource[] getInvRessources() {return this.inventaire ;}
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

    public int rmRessource(Ressource temp) {
        for (int i = 0; i < inventaire.length; i++) {
            if (inventaire[i].equals(temp)) {
                inventaire[i].setQuantite(inventaire[i].getQuantite()-1);
                if (inventaire[i].getQuantite()==0) {
                    inventaire[i] = null ;
                }
                return inventaire[i].getQuantite();
            }
        }
        return - 1;
    }

    public void addRessource(Ressource ressource) {
        if (isRessource(ressource)) {
            for (int i = 0; i < inventaire.length; i++) {
                if (inventaire[i].equals(ressource)) {
                    inventaire[i].setQuantite(inventaire[i].getQuantite()+1);
                    return ;
                }
            }         
        }
        for (int i = 0; i < inventaire.length; i++) {
            if (inventaire[i]==null) {
                inventaire[i] = ressource ;
                return ;
            }
        } 
    }

    public boolean isRessource(Ressource ressource){
        for (int i = 0; i < inventaire.length; i++) {
            if (inventaire[i]!=null && inventaire[i].equals(ressource)) {
                return true ;
            }
        }
        return false ;
    }

}
