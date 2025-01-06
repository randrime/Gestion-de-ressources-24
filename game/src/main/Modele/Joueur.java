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
    
    // Méthode pour ajouter une machine à l'inventaire des machines
    public void addMachine(Machine machine) {
        for (int i = 0; i < machines.length; i++) {
            if (machines[i] == null) {
                machines[i] = machine;
                System.out.println("Machine " + machine.getClass().getSimpleName() + " ajoutée à l'inventaire du joueur.");
                return;
            }
        }
        System.out.println("L'inventaire des machines est plein. Impossible d'ajouter une nouvelle machine.");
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
            if (inventaire[i]!=null && inventaire[i].equals(temp)) {
                inventaire[i].setQuantite(inventaire[i].getQuantite()-1);
                if (inventaire[i].getQuantite()<=0) {
                    inventaire[i] = null ;
                    return - 1 ;
                }
                return inventaire[i].getQuantite();
            }
        }
        return - 1;
    }

    public boolean addRessource(Ressource ressource) {
        RecetteRessource temp = (RecetteRessource) ressource ;
        // s'il y a la ressource dans l'inventaire
        if (isSameRessource(temp)) {
            for (int i = 0; i < inventaire.length; i++) {
                // si le stack n'est pas encore plein
                if (inventaire[i] != null 
                    && inventaire[i].getNom().toLowerCase().equals(temp.getNom().toLowerCase())
                    && inventaire[i].getQuantite()+1 <=inventaire[i].getQuantiteMax()) {
                    inventaire[i].setQuantite(inventaire[i].getQuantite()+1);
                    return true ;
                }
            }         
        }
        for (int i = 0; i < inventaire.length; i++) {
            if (inventaire[i]==null) {
                inventaire[i] = new RecetteRessource(temp.getNom(), 1, 10, temp.getIngredients()) ;
                return true ;
            }
        } 
        return false ;
    }


    public boolean addRessourceDeBase(Ressource ressource) {
        RessourceDeBase temp = (RessourceDeBase) ressource ;
        int newQuantite = 1 ;
        if (isSameRessource(temp)) {
            for (int i = 0; i < inventaire.length; i++) {
                if (inventaire[i] != null 
                && inventaire[i].getNom().toLowerCase().equals(temp.getNom().toLowerCase())
                && inventaire[i].getQuantite() + temp.getQuantite() <= temp.getQuantiteMax()) {

                    inventaire[i].setQuantite(inventaire[i].getQuantite()+ temp.getQuantite());
                    return true ;
                }
                else if (inventaire[i]!=null && inventaire[i].getQuantite() + temp.getQuantite() > temp.getQuantiteMax()) {
                    newQuantite = (inventaire[i].getQuantite()+temp.getQuantite())-inventaire[i].getQuantiteMax() ;
                    inventaire[i].setQuantite(inventaire[i].getQuantiteMax());
                } 
            }         
        }
        for (int i = 0; i < inventaire.length; i++) {
            if (inventaire[i]==null) {
                inventaire[i] = temp.getRessource() ;
                inventaire[i].setQuantite(newQuantite);
                return true ;
            }
        } 
        return false ;
    }

    public boolean isSameRessource(Ressource ressource){
        for (int i = 0; i < inventaire.length; i++) {
            if (inventaire[i]!=null && inventaire[i].getNom().toLowerCase().equals(ressource.getNom().toLowerCase())) {
                return true ;
            }
        }
        return false ;
    }

    public boolean isCraftingPossible(RecetteRessource recetteRessource) {
        String[] ingredients = recetteRessource.getIngredients();
    
        for (String ingredient : ingredients) {
            boolean found = false;
            for (Ressource ressource : inventaire) {
                if (ressource != null && ressource.getNom().equals(ingredient) && ressource.getQuantite() > 0) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false; 
            }
        }
    
        for (String ingredient : ingredients) {
            for (Ressource ressource : inventaire) {
                if (ressource != null && ressource.getNom().equals(ingredient)) {
                    ressource.setQuantite(ressource.getQuantite() - 1);
                    if (ressource.getQuantite() == 0) {
                        rmRessource(ressource);
                    }
                    break;
                }
            }
        }
    
        return true; 
    }

    public Ressource getRessourceNom(String nom) {
        for (Ressource ressource : inventaire) {
            if (ressource != null && ressource.getNom().equals(nom)) {
                return ressource;
            }
        }
        return null;
    }
    
    

}
