package main;

import java.util.Random;

public class Carte {
    private int largeur ; 
    private int longueur ; 
    private Case[][] cases ; 
    private Point caseDepart ; 
    private Point caseMarche ; 

    public Carte(int largeur, int longueur){
        this.largeur = largeur ; 
        this.longueur = longueur ; 
        this.cases = new Case[largeur][longueur]; 
        creerCarte(); 
    }

    //Créer une carte avec toutes ses initialisations
    public void creerCarte(){
        
        //générer carte avec cases vides
        for (int i=0 ; i<largeur ; i++){
            for (int j=o ; j<longueur ; j++){
                this.cases[i][j] = new Case(); 
            }
        }
        
        //placer la case de départ 
        Random rand = new Random(); 
        this.caseDepart = new Point(rand.nextInt(largeur), rand.nextInt(longueur)); 
        this.cases[caseDepart.getX()][caseDepart.getY()] = new Case() ; 

        //placer la case de marché
        this.caseMarche = placerCaseMarche(); 

        //placer les cases de ressources
        placerCasesRessources();
    }

    // ---------- GETTERS ----------
    public Case[][] getCases(){
        return this.cases ; 
    }

    // ----------- METHODES AUXILIAIRES -----------
    public Point placerCaseMarche(){
        return new Point(0,0); 
    }

    public void placerCasesRessources(){}
}
