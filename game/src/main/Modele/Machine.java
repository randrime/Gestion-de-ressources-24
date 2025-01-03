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
    protected Ressource[][] invRessourceJoueur;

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

    public abstract static class Usine extends Machine {
        protected Recette recette ;

        public Usine(Joueur j){
            super(j);
            if (isHere(ConfigMachine.XL)) {
                this.stockage = new Ressource[10][10] ;
            } else {
                this.stockage = new Ressource[5][5] ;
            }
        }

        

    }

    public abstract static class Recolteuse extends Machine {
        
        public Recolteuse(Joueur j){
            super(j) ;
        }
        
    }
   
}
