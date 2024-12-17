package main;
import java.util.Random;

public class Carte {
    private int largeur ; 
    private int longueur ; 
    private Case[][] cases ; 
    private Point caseDepart ; 
    private Point caseMarche; 

    public Carte(int largeur, int longueur){
        this.largeur = largeur ; 
        this.longueur = longueur ; 
        this.cases = new Case[largeur][longueur]; 
        creerCarte();
    }

    //Créer d'une nouvelle Carte avec toutes les initialisations
    public void creerCarte(){

        //générer la carte avec des cases vides
        for (int i=0 ; i<largeur ; i++){
            for (int j=0 ; j<longueur ; j++){
                cases[i][j]= new Case(); 
            }
        }

        //La case de départ
        Random rand = new Random();
        this.caseDepart = new Point(rand.nextInt(largeur),rand.nextInt(longueur));
        this.cases[caseDepart.getX()][caseDepart.getY()]= new Case(); 
        
        //La case marché
        this.caseMarche = placerCaseMarche(); 

        //Les cases ressources
        placerCasesRessources(); 
    }
    
    // ------------ GETTERS -------------
    public Case[][] getCases(){
        return this.cases ; 
    }

    // ------------ MÉTHODES ------------
    
    public Point placerCaseMarche(){ 
        return new Point(0,0); 
    }

    public void placerCasesRessources(){}
}
