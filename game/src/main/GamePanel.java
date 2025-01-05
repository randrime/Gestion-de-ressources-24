package main;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.* ;
import main.Modele.*;
import main.Modele.Point;
import main.Vue.EcranInvRessourceCraft;
import main.Vue.EcranInventaireRecolteuse;
import main.Vue.EcranInventaireUsine;
import main.Vue.EcranMachineConfig;
import main.Vue.EcranMarche;
import main.Vue.MenuAction;
import main.Vue.ViewCarte;
import main.Vue.ViewJoueur; 

public class GamePanel extends JPanel implements Runnable {

    // Eléments qui permettent d'afficher les éléments du jeu
    private Carte carte ; 
    private int cellSize;
    private ViewCarte viewCarte;

    private Joueur joueur ;
    private ViewJoueur viewJoueur;

    private MenuAction menuAction ;
    private volatile boolean isClicked ;

    private EcranInvRessourceCraft invRessourceCraft ;
    private EcranInventaireRecolteuse ecranInventaireRecolteuse ;
    private EcranInventaireUsine ecranInventaireUsine ;

    // Pour avoir la position de là où la souris a cliqué 
    // (par défaut -1 = en dehors de la carte)
    private static int xCurrentCell = -1;
    private static int yCurrentCell = -1;

    // Pour démarrer la logique du jeu
    private Thread gameThread;  // gère la boucle de jeu principale
    private KeyHandler clavier; //Utilisation du clavier pour déplacement

    //Pour la logique de l'écran marché
    private EcranMarche ecranMarche ; 
    private boolean marcheOuvert ; 

    // Pour la récolte laborieuse et immédiate
    private boolean isAdd = false ;

    // ------------------------------------------ CONSTRUCTEUR POUR UNE NOUVELLE PARTIE ---------------------------------
    public GamePanel() {
        //Map de base + affichage
        carte = new Carte(17,29) ; 
        this.viewCarte = new ViewCarte(carte);
        initialisation();

    }
    
    //------------------------------------ CONSTRUCTEUR POUR UNE PARTIE SELON LA SAUVEGARDE ---------------------------------
    public GamePanel(Carte newcarte) {
        // Initialisation de la carte
        this.carte = newcarte;
        this.viewCarte = new ViewCarte(carte);
        initialisation();
    }

    //Méthode pour initialisation dans constructeur
    private void initialisation(){
          
        //Pour le colorier le gamePanel
        setBackground(new Color(137, 200, 250));
        this.setLayout(null);
        //position du joueur par défaut : au centre de la carte
        this.joueur = new Joueur("slay", carte.getLongueur() / 2, carte.getLargeur() / 2, 1, 0) ;
        this.viewJoueur = new ViewJoueur(joueur);
           
        // Initialisation du clavier
        this.clavier = new KeyHandler();
        this.addKeyListener(clavier);
        this.setFocusable(true);
        this.requestFocusInWindow();
  
        // Initialisation du menu d'action
        this.menuAction = new MenuAction(this);
        add(menuAction);
          
        // Initialisation de l'écran de caft et inventaire :
        this.invRessourceCraft = new EcranInvRessourceCraft(this) ;
        add(invRessourceCraft) ;

        this.ecranInventaireRecolteuse = new EcranInventaireRecolteuse(this, joueur) ;
        this.ecranInventaireUsine = new EcranInventaireUsine(this, joueur) ;
  
        // Initialiser l'écran du marché
        this.ecranMarche = new EcranMarche(this);
        this.marcheOuvert = false;
        this.add(ecranMarche);
        ecranMarche.setVisible(false);
          
        // Pour séléctionner une case
        this.addMouseListener(new MouseAdapter() {
            @Override
                public void mouseClicked(MouseEvent e) {
                    // pour avoir les valeurs de là où on a cliqué
                    if (!isClicked) {
                        xCurrentCell = e.getX();
                        yCurrentCell = e.getY();
        
                        isClicked = true ;
                    }
                }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        viewCarte.draw(g, cellSize, xCurrentCell, yCurrentCell, 0, 0, this);
        viewJoueur.draw(g, cellSize, 0, 0);
    }

    // ------------------------------ RUN GAME (implémentation des fonctions de l'interface Runnable) -----------------------------------------------

    public void startGameThread() { //mis à jour continue du jeu 
        gameThread = new Thread(this);
        gameThread.start();
    }

    //Fonction pour créer la boucle de jeu :
    @Override
    public void run() {
        while (gameThread != null) {
            this.cellSize = Math.min(getWidth() / viewCarte.getCarte().getLongueur(), getHeight() / viewCarte.getCarte().getLargeur());
            
            if (isClicked && xCurrentCell<cellSize*carte.getLongueur()&&yCurrentCell<cellSize*carte.getLargeur()) {
                int i = viewCarte.getICase();
                int j = viewCarte.getJCase();

                int joueurX = joueur.getJoueurX() ;
                int joueurY = joueur.getJoueurY() ;
                
                // Obtenez la position de la case du marché
                Point positionMarche = carte.getPositionMarche();
                int x = positionMarche.getX();
                int y  = positionMarche.getY();

                // Vérifiez si le joueur est adjacent à la case du marché
                boolean adjacentMarche = ( joueurX == x && joueurY == y+1 )
                                        ||((joueurX == x-1 || joueurX == x+1)
                                            && joueurY ==0);

                // Si la case est une ressource et que le joueur est à côté
                boolean adjacentRessource = isRessourceAdjacent(i, j) 
                                            && ((joueurX==j && (joueurY==i+1||joueurY==i-1))
                                            || (joueurY==i && (joueurX==j+1||joueurX==j-1)));

                if (carte.getCases()[i][j].getTypeCase() instanceof Machine && isAdjacentToMachine(j, i)) {
                    ouvrirInventaireMachine((Machine) carte.getCases()[i][j].getTypeCase(), i, j);
                    
                    isClicked = false;
                } else if (adjacentMarche && carte.getCases()[i][j].getTypeCase() instanceof CaseMarche) {
                    ouvrirEcranMarche();
                    isClicked = false;
                } else if (i != -1 && j != -1 && carte.getCases()[i][j].getTypeCase() == null && !invRessourceCraft.isVisible()) {
                    menuAction.setVisible(true);
                    this.setFocusable(false);
                    revalidate();
                    repaint();
                } else if (adjacentRessource&&!isAdd) {
                    TypeCase temp = carte.getCases()[i][j].getTypeCase();
                    RessourceDeBase ressource = (RessourceDeBase) temp.getRessource();

                    if (ressource instanceof Pasteque || ressource instanceof Ananas || ressource instanceof Banane ) {
                        recolteLaborieuse(ressource);
                    } else {
                        recolteImmediate(ressource) ;
                    }
                    
                } 
                else {
                    resetIsClicked();
                }
            }
            
            this.setFocusable(true);
            
            // Mise à jour des informations
            update();
            
            // Dessiner l'écran avec les informations mises à jour
            repaint(); // Appel de la fonction "paintComponent()"
            
            try {
                Thread.sleep(1000 / 60); // 60 FPS : 60 images par seconde
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Déplacement du joueur sur la carte selon la touche de clavier pressée 
    public void update() {
        int newX = joueur.getJoueurX();
        int newY = joueur.getJoueurY();
    
        if (clavier.upPressed && newY > 0) {
            newY--;
        }
        if (clavier.downPressed && newY < viewCarte.getCarte().getLargeur() - 1) {
            newY++;
        }
        if (clavier.leftPressed && newX > 0) {
            newX--;
        }
        if (clavier.rightPressed && newX < viewCarte.getCarte().getLongueur() - 1) {
            newX++;
        }
    
        // Vérifier si la nouvelle position est une case vide
        if (carte.getCases()[newY][newX].getTypeCase()==null || (newX == carte.getLongueur() / 2 && newY == carte.getLargeur() / 2)){
            joueur.setJoueurX(newX);
            joueur.setJoueurY(newY);
        }

        // Réinitialiser les états des touches
        clavier.upPressed = false;
        clavier.downPressed = false;
        clavier.leftPressed = false;
        clavier.rightPressed = false;
    }
    
    // ----------------------------------------- Méthode pour l'écran marché ----------------------
    
    private void ouvrirEcranMarche() {
        if (!marcheOuvert) {
            marcheOuvert = true;
            ecranMarche.setVisible(true);
            ecranMarche.setBounds(100, 100, 400, 300);
            this.add(ecranMarche);
            this.revalidate();
            this.repaint();
            ecranMarche.requestFocus();
    
            // Désactiver les contrôles clavier
            this.setFocusable(false);
        }
    }
    
    
    public void fermerEcranMarche() {
        marcheOuvert = false;
        ecranMarche.setVisible(false);
        isClicked=false ;
        this.setFocusable(true);
        this.requestFocus();
    }

    // ----------------------------------------------- MÉTHODES POUR ÉCRANS INVENTAIRES DES MACHINES -------------------------
    private boolean isAdjacentToMachine(int x, int y) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            int newX = joueur.getJoueurX() + dx[i];
            int newY = joueur.getJoueurY() + dy[i];
            if (newX == x && newY == y) {
                return true;
            }
        }
        return false;
    }
    
    private void ouvrirInventaireMachine(Machine machine, int iCase, int jCase) {
        if (machine instanceof Machine.Recolteuse) {
            ecranInventaireRecolteuse.initInventory(machine);
            ecranInventaireRecolteuse.setVisible(true);
        } else if (machine instanceof Machine.Usine) {
            ecranInventaireUsine.initInventory(machine);
            ecranInventaireUsine.setVisible(true);
        }
        isClicked = false;
    }
    
    public void arreterRecolte(Machine machine) { //méthode à appeler lorsqu'une machine est retirée ou le jeu est fermé
        if (machine instanceof Machine.Recolteuse) {
            ((Machine.Recolteuse) machine).getTimer().cancel();
        }
    }

    
    public Ressource[] getRessourceDispo(int iCase, int jCase){
        Ressource[] ans = new Ressource[8];
        int index = 0 ;

        int startI = Math.max(0, iCase - 1); 
        int endI = Math.min(carte.getLargeur() - 1, iCase + 1); 
        int startJ = Math.max(0, jCase - 1);
        int endJ = Math.min(carte.getLongueur() - 1, jCase + 1);
        for (int i = startI ; i <= endI; i++) {
            for (int j = startJ; j <= endJ; j++) {
                if (carte.getCases()[i][j].getTypeCase() instanceof RessourceDeBase) {
                    ans[index] = (Ressource) carte.getCases()[i][j].getTypeCase() ;
                    index ++ ;
                } 
            }
        }
        return ans ;
    }

    // ----------------------------------------- Méthode pour placer une machine ----------------------

    public boolean addMachinetoMap(Machine temp) {
        int iCase = viewCarte.getICase() ;
        int jCase = viewCarte.getJCase() ;
        if (carte.getCases()[iCase][jCase].getTypeCase() != null) {
            return false; 
        }

        // les bornes d'où on explore
        int startI = Math.max(0, iCase - 1); 
        int endI = Math.min(carte.getLargeur() - 1, iCase + 1); 
        int startJ = Math.max(0, jCase - 1);
        int endJ = Math.min(carte.getLongueur() - 1, jCase + 1);

        // Si c'est une machine récolteuse 
        if (temp instanceof Machine.Recolteuse && isRecolteuseAdjacent(startI,endI,startJ,endJ)) {
            // si c'est dropCollector et qu'il ya des pommes ou des bananes autour
            if (temp instanceof DropCollector && isPommeOrBanane(startI,endI,startJ,endJ)) {
                this.carte.getCases()[iCase][jCase].setTypeCase(temp) ;
                // Ouvrir l'écran de configuration de la machine
                new EcranMachineConfig(this, temp, getRessourceDispo(iCase, jCase)).setVisible(true);
                return true ;
            }
            if (temp instanceof FruitPicker && isFraisePastequeAnanas(startI,endI,startJ,endJ)) {
                this.carte.getCases()[iCase][jCase].setTypeCase(temp) ;
                // Ouvrir l'écran de configuration de la machine
                new EcranMachineConfig(this, temp, getRessourceDispo(iCase, jCase)).setVisible(true);
                return true ;
            }
            return false ;
        } 
        if (temp instanceof Machine.Usine ) {
            this.carte.getCases()[iCase][jCase].setTypeCase(temp) ;
            // Ouvrir l'écran de configuration de la machine
            new EcranMachineConfig(this, temp, getRessourceDispo(iCase, jCase)).setVisible(true);
            return true ;
        }
        return false ;
    }

    private boolean isFraisePastequeAnanas(int startI,int endI, int startJ, int endJ){
        for (int i = startI ; i <= endI; i++) {
            for (int j = startJ; j <= endJ; j++) {
                if (carte.getCases()[i][j].getTypeCase() instanceof Fraise || carte.getCases()[i][j].getTypeCase() instanceof Pasteque || carte.getCases()[i][j].getTypeCase() instanceof Ananas) {
                    return true ;
                } 
            }
        }
        return false ;
    }

    private boolean isPommeOrBanane(int startI,int endI, int startJ, int endJ){
        for (int i = startI ; i <= endI; i++) {
            for (int j = startJ; j <= endJ; j++) {
                if (carte.getCases()[i][j].getTypeCase() instanceof Pomme || carte.getCases()[i][j].getTypeCase() instanceof Banane) {
                    return true ;
                }
            }
        }
        return false ;
    }

    private boolean isRecolteuseAdjacent(int startI,int endI, int startJ, int endJ){
        for (int i = startI ; i <= endI; i++) {
            for (int j = startJ; j <= endJ; j++) {
                if (carte.getCases()[i][j].getTypeCase() instanceof Ressource) {
                    return true ;
                }
            }
        }
        return false ;
    }

    // ----------------------------------------- Méthode pour la récolte immédiate et laborieuse ----------------------
    
    private void resetIsClicked() {
        isClicked = false;
        xCurrentCell = -1;
        yCurrentCell = -1;
    }

    public boolean isRessourceAdjacent(int i, int j){
        if (carte.getCases()[i][j].getTypeCase() instanceof RessourceDeBase) {
            return true ;
        }
        return false ;
    }

    public void recolteLaborieuse(Ressource ressource){
        new Thread(() -> {
            try {
                SwingUtilities.invokeLater(() -> setFocusable(false));
                
                isAdd = joueur.addRessourceDeBase(ressource);
                invRessourceCraft.getInvRessource().updateInventory();
                
                Thread.sleep(2000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                resetIsClicked();
                isAdd = false ;
                SwingUtilities.invokeLater(() -> {
                    setFocusable(true);
                    requestFocusInWindow();
                });
                
            }
        }).start();
    }

    public void recolteImmediate(Ressource ressource){
        joueur.addRessourceDeBase(ressource);
        invRessourceCraft.getInvRessource().updateInventory();
        isAdd = false ;
        resetIsClicked();
    }
    
    // SETTERS ET GETTERS 

    public void setIsCliked(boolean b) { this.isClicked = b; }
    public boolean getIsClicked() { return this.isClicked ; }
    public Joueur getJoueur() { return this.joueur ;}
    public ViewCarte getViewCarte(){ return this.viewCarte ;}
    public Carte getCarte(){ return this.carte;  }
    public EcranInvRessourceCraft getEcranInvCraft() { return this.invRessourceCraft ;}
    public MenuAction getMenuAction() { return this.menuAction ;}
    public EcranInventaireRecolteuse getInvRecolteuse() { return this.ecranInventaireRecolteuse ;}

}
