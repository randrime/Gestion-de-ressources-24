package main.Modele;

import java.util.Random;

public abstract class Machine implements TypeCase {

    protected enum ConfigMachine{
        XL("XL"),
        Rapide("Rapide"),
        Polyvalente("Polyvalente"),
        Fragile("Fragile") ;

        private String config ;

        ConfigMachine(String config){
            this.config = config ;
        }

        public String getConfig(){
            return this.config ;
        }
        
    }

    protected ConfigMachine[] configuration;
    protected Ressource[][] stockage;
    protected Ressource[] invRessourceJoueur;
    protected Ressource[] inventory;


    public Machine(Joueur j){
        this.invRessourceJoueur = j.getInvRessources() ;
        setConfig() ;
    }

    public void setConfig(){
        Random random = new Random();
        int nbr = random.nextInt(3);
        this.configuration = new ConfigMachine[nbr] ;

        for (int i = 0; i < configuration.length; i++) {
            configuration[i] = getRandomConfig() ;
        }
    }

    public static ConfigMachine getRandomConfig() {
        ConfigMachine[] config = ConfigMachine.values(); 
        int randomIndex = new Random().nextInt(config.length);
        return config[randomIndex]; 
    }

    public boolean isHere(ConfigMachine configMachine){
        for (int i = 0; i < configuration.length; i++) {
            if (configMachine.equals(configuration[i])) {
                return true ;
            }
        }

        return false ;
    }

    public void addToInventory(Ressource ressource) {
        if (inventory == null) {
            // Initialize the inventory if it's null
            inventory = new Ressource[10]; // You can adjust the size as needed
        }
        
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] == null) {
                inventory[i] = ressource;
                return;
            }
        }
        
        // Si l'inventaire est plein
        System.out.println("Inventaire plein . Impossible d'ajouter d'autres ressources");
    }

    public Ressource[] getInventory() {
        return inventory;
    }


    public void removeFromInventory(Ressource ressource) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].equals(ressource)) {
                inventory[i] = null;
                // Réorganiser l'inventaire pour éviter les trous
                for (int j = i; j < inventory.length - 1; j++) {
                    inventory[j] = inventory[j + 1];
                }
                inventory[inventory.length - 1] = null;
                break;
            }
        }
    }


    public abstract static class Usine extends Machine {
        protected RecetteRessource recette ;

        public Usine(Joueur j){
            super(j);
            if (isHere(ConfigMachine.XL)) {
                this.stockage = new Ressource[10][10] ;
            } else {
                this.stockage = new Ressource[5][5] ;
            }
        }

        // Setters et Getters
        public void setRecette(RecetteRessource recette) {
            this.recette = recette;
        }

        public RecetteRessource getRecette() {
            return this.recette;
        }

    }
    

        

    

    public abstract static class Recolteuse extends Machine {
        
        public Recolteuse(Joueur j){
            super(j) ;
        }
        
    }
   
}
