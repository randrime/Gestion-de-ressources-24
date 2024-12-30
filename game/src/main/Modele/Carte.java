package main.Modele ;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Carte {
    private int largeur ; 
    private int longueur ; 
    private Case[][] cases ; 
    private Point positionDepart ; 
    private Point positionMarche ; 
    private List<Ressource> ressourcesDeBase;

    public Carte(int largeur, int longueur){
        this.largeur = largeur ; 
        this.longueur = longueur ; 
        this.cases = new Case[largeur][longueur]; 
        this.ressourcesDeBase = new ArrayList<>();
        //Initialiser les ressources de Base
        initialiserRessources(); 
        //Dessiner la carte 
        creerCarte(); 
    }
     
    // Méthode d'initialisation
    private void initialiserRessources() {
        ressourcesDeBase.add(new Fraise("fraise", 5));
        ressourcesDeBase.add(new Pomme("pomme", 3));
        ressourcesDeBase.add(new Ananas("ananas", 7));
        ressourcesDeBase.add(new Banane("banane", 4));
        ressourcesDeBase.add(new Pasteque("pasteque", 6));
    }

    //Créer une carte avec toutes ses initialisations
    public void creerCarte() {
        // Générer carte avec cases vides
        for (int i = 0; i < largeur; i++) {
            for (int j = 0; j < longueur; j++) {
                this.cases[i][j] = new Case(1); 
            }
        }
    
        // Placer la case de départ (toujours à la même position)
        this.positionDepart = new Point(largeur / 2, longueur / 2); 
        this.cases[positionDepart.getX()][positionDepart.getY()] = new Case(2); 
    
        // Placer la case de marché
        this.positionMarche = placerCaseMarche(); 
    
        // Placer les cases de ressources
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
        Random rand = new Random(); 
        int x ; 
        int y ; 
        boolean placee = false ; 

        while(!placee){
            if(rand.nextBoolean()){
                // Placer sur le bord vertical
                x = rand.nextBoolean() ? 0 : largeur - 1;
                y = rand.nextInt(longueur);
            }else{
                // Placer sur le bord horizontal
                 x = rand.nextInt(largeur);
                 y = rand.nextBoolean() ? 0 : longueur - 1;
            }
            // Vérifier si la case est vide
            if (cases[x][y].getType() == 1) {
            cases[x][y] = new CaseMarche();
            positionMarche = new Point(x, y);
            placee = true;
            }
        }
        return positionMarche ;
    }

    public void placerCasesRessources(){
        Random rand = new Random();
        int x ; 
        int y ; 

        for (Ressource ressource : ressourcesDeBase){
            for (int i=0 ; i<3 ; i++){ // 3exemplaires de chaque ressource de base 
                boolean placee = false ; 
                while(!placee){
                    // placer de manière aléatoire 
                    x = rand.nextInt(largeur); 
                    y = rand.nextInt(longueur); 

                    //vérifier si la case est vide
                    if(cases[x][y].getType() == 1){
                        cases[x][y] = new CaseRessource(ressource); 
                        placee = true ; 
                    }
                }
            }
        }
    }
}
