package main.Modele;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.SwingUtilities;
import main.Vue.EcranInventaireRecolteuse;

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
    protected Ressource[] invRessourceJoueur;
    protected Ressource[] inventory;
    private EcranInventaireRecolteuse vue;


    public Machine(Joueur j){
        this.invRessourceJoueur = j.getInvRessources() ;
        setConfig() ;
        if (isHere(ConfigMachine.XL)) {
            this.inventory = new Ressource[20] ;
        } else {
            this.inventory = new Ressource[10] ;
        }
    }

    public void setVue(EcranInventaireRecolteuse vue) {
        this.vue = vue;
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
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] == null) {
                inventory[i] = ressource;
                if (vue != null) {
                    SwingUtilities.invokeLater(() -> vue.updateInventoryDisplay(inventory));
                }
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
                this.inventory = new Ressource[50] ;
            } else {
                this.inventory = new Ressource[25] ;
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
        private Ressource ressourceARecolter ; 
        private Timer timer ; 
        public EcranInventaireRecolteuse ecranInventaire; // Ajout d'une référence à l'écran d'inventaire
        
        public Recolteuse(Joueur j){
            super(j) ;
        }

        // Méthode pour définir l'écran d'inventaire associé
        public void setEcranInventaire(EcranInventaireRecolteuse ecran) {
            this.ecranInventaire = ecran;
        }

        public void demarrerRecolte() {
            timer = new Timer();
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    recolter();
                }
            }, 0, 15000); // Récolte toutes les secondes
        }
    
        private void recolter() {
            if (ressourceARecolter != null && !isInventoryFull()) {
                Ressource nouvelleRessource = creerNouvelleRessource();
                if (nouvelleRessource != null) {
                    addToInventory(nouvelleRessource);
                    // Mise à jour de l'affichage de l'inventaire après chaque récolte
                    if (ecranInventaire != null) {
                        SwingUtilities.invokeLater(() -> ecranInventaire.updateInventoryDisplay(getInventory()));
                    }
                }
            }
        }

        private Ressource creerNouvelleRessource() {
            if (ressourceARecolter instanceof Pomme) {
                return new Pomme(1); // Crée une nouvelle Pomme avec quantité 1
            } else if (ressourceARecolter instanceof Banane) {
                return new Banane(1); // Crée une nouvelle Banane avec quantité 1
            } else if (ressourceARecolter instanceof Fraise) {
                return new Fraise(1); // Crée une nouvelle Fraise avec quantité 1
            } else if (ressourceARecolter instanceof Pasteque) {
                return new Pasteque(1); // Crée une nouvelle Pastèque avec quantité 1
            }else if (ressourceARecolter instanceof Ananas) {
                return new Ananas(1); // Crée une nouvelle Ananas avec quantité 1
            }else {
                return null; 
            }
        }
        
        public abstract boolean isInventoryFull(); 

        // SETTERS ET GETTERS
        public Timer getTimer(){
            return this.timer; 
        }

        public void setRessourceARecolter(Ressource ressource) {
            this.ressourceARecolter = ressource;
        }
        
    }
   
}
