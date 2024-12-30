package main.Modele;

public class CaseRessource extends Case {
    private Ressource ressource; 

    public CaseRessource(Ressource ressource){
        super(3); 
        this.ressource = ressource ; 
    }

    public Ressource getRessource(){ return this.ressource; }
}
