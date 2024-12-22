package main.Modele;

public class Legume extends Ressource{
    private String type ; 

    public Legume(String nom, int prix, String type){
        super(nom,prix);
        this.type = type ; 
    }

    // ------------- GETTERS -------------
    public String getType(){return this.type; }


    // ------------ MÉTHODES --------------
    @Override
    public void recolter() {
    }
    
}
