package main.Modele ;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import main.Modele.TypeCase.CaseDepart;

public class Carte {
    private int largeur ; 
    private int longueur ; 
    private Case[][] cases ; 
    private Point positionDepart ; 
    private Point positionMarche ; 
    private List<RessourceDeBase> ressourcesDeBase;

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
        ressourcesDeBase.add(new Fraise("fraise",3,4));
        ressourcesDeBase.add(new Pomme("pomme",3,2));
        ressourcesDeBase.add(new Ananas("ananas",3,3));
        ressourcesDeBase.add(new Banane("banane",3,6));
        ressourcesDeBase.add(new Pasteque("pasteque",3,4));
    }

    //Créer une carte avec toutes ses initialisations
    public void creerCarte() {
        // Générer carte avec cases vides
        for (int i = 0; i < largeur; i++) {
            for (int j = 0; j < longueur; j++) {
                this.cases[i][j] = new Case(null); 
            }
        }
    
        // Placer la case de départ (toujours à la même position)
        this.positionDepart = new Point(longueur / 2, largeur / 2); 
        this.cases[positionDepart.getY()][positionDepart.getX()].setTypeCase(new TypeCase.CaseDepart());; 
    
        // Placer la case de marché
        this.positionMarche = placerCaseMarche(); 
    
        // Placer les cases de ressources
        placerCasesRessources();

        // Méthode qui assure qu'on puisse accéder à chaque case de ressources et la case du marché 
        atteindreCase(); 
    }

    // ---------- GETTERS ----------
    public Case[][] getCases(){return this.cases ; }
    public int getLongueur(){ return this.longueur; }
    public int getLargeur(){ return this.largeur; } 
    public Point getPositionDepart(){ return this.positionDepart; }
    public Point getPositionMarche() { return this.positionMarche; }

    // ----------- METHODES AUXILIAIRES -----------
    public Point placerCaseMarche(){
        int x =  positionDepart.getX() ; // aligné à la case de départ 
        int y = 0 ; 
        cases[y][x].setTypeCase(new CaseMarche());
        positionMarche = new Point(x, y); 
        return positionMarche ;
    }

    public void placerCasesRessources(){
        Random rand = new Random();
        int x ; 
        int y ; 

        for (RessourceDeBase ressource : ressourcesDeBase){
            for (int i=0 ; i<3 ; i++){ // 3 exemplaires de chaque ressource de base 
                boolean placee = false ; 
                while(!placee){
                    // placer de manière aléatoire 
                    x = rand.nextInt(longueur); 
                    y = rand.nextInt(largeur); 

                    //vérifier si la case est vide
                    if(cases[y][x].getTypeCase() == null){
                        cases[y][x].setTypeCase(ressource); 
                        placee = true ; 
                    }
                }
            }
        }
    }

    public void atteindreCase() {
        boolean[][] visitee = new boolean[largeur][longueur];
        LinkedList<Point> liste = new LinkedList<>();
        
        // Commencer par la case de départ
        liste.add(positionDepart);
        visitee[positionDepart.getX()][positionDepart.getY()] = true;
        
        //les directions possibles
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        while (!liste.isEmpty()) {
            Point actuel = liste.poll(); //on récupère la case actuelle
            
            for (int[] dir : directions) {
                int newX = actuel.getX() + dir[0];
                int newY = actuel.getY() + dir[1];
                
                if (newX >= 0 && newX < largeur && newY >= 0 && newY < longueur && !visitee[newX][newY]) { // si la case n'est pas encore visitée et dans les limites de la carte
                    if (cases[newX][newY].getTypeCase() == null) { //si la case est vide
                        visitee[newX][newY] = true;
                        liste.add(new Point(newX, newY));
                    } else {
                        // S'assurer qu'il y a au moins une case vide adjacente aux cases ressources et marché pour qu'elles soient toujours accessibles
                        for (int[] adjDir : directions) {
                            int adjX = newX + adjDir[0];
                            int adjY = newY + adjDir[1];
                            if (adjX >= 0 && adjX < largeur && adjY >= 0 && adjY < longueur && !visitee[adjX][adjY] 
                                && !(cases[adjX][adjY].getTypeCase() instanceof CaseMarche && !(cases[adjX][adjY].getTypeCase() instanceof CaseDepart) )) {
                                cases[adjX][adjY].setTypeCase(null); // case vide
                                visitee[adjX][adjY] = true;
                                liste.add(new Point(adjX, adjY));
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    //-----------------GETTERS-------------
    public List<RessourceDeBase> getRessourcesDeBase(){return this.ressourcesDeBase;}
    
}