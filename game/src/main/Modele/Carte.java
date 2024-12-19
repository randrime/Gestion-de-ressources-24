package main.Modele ;
import java.util.Random;

public class Carte {
    private int largeur ; 
    private int longueur ; 
    private Case[][] cases ; 
    private Point positionDepart ; 
    private Point positionMarche ; 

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
            for (int j=0; j<longueur ; j++){
                this.cases[i][j] = new Case(1); 
            }
        }
        
        //placer la case de départ (toujours à la même position)
        this.positionDepart = new Point(largeur/2, longueur/2); 
        this.cases[positionDepart.getX()][positionDepart.getY()] = new Case(2) ; 

        //placer la case de marché
        Random rand = new Random(); 
        this.positionMarche = placerCaseMarche(); 

        //placer les cases de ressources
        placerCasesRessources();
    }

    // ---------- GETTERS ----------
    public Case[][] getCases(){
        return this.cases ; 
    }

    public int getLongueur(){ return this.longueur; }
    public int getLargeur(){ return this.largeur; } 

    // ----------- METHODES AUXILIAIRES -----------
    public Point placerCaseMarche(){
        return new Point(0,0); 
    }

    public void placerCasesRessources(){}
}
