package main;

import main.Modele.Carte;
import main.Modele.Joueur;
import main.Modele.KeyHandler;
import main.Vue.MenuAction;
import main.Vue.ViewCarte;
import main.Vue.ViewJoueur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GamePanel extends JPanel implements Runnable {

    // Eléments qui permettent d'afficher les éléments du jeu
    private static Carte carte ; 
    private int cellSize;
    private ViewCarte viewCarte;

    private Joueur joueur ;
    private ViewJoueur viewJoueur;

    private MenuAction menuAction ;
    private boolean isClicked ;

    // Pour avoir la position de là où la souris a cliqué 
    // (par défaut -1 = en dehors de la carte)
    private static int xCurrentCell = -1;
    private static int yCurrentCell = -1;

    // Pour démarrer la logique du jeu
    private Thread gameThread;  // gère la boucle de jeu principale
    private KeyHandler clavier; //Utilisation du clavier pour déplacement

    public GamePanel() {
        // Pour le colorier le gamePanel
        setBackground(new Color(137, 200, 250));
        this.setLayout(null);

        //Map de base + affichage
        carte = new Carte(17,29) ; 
        this.viewCarte = new ViewCarte(carte);
        
        //position du joueur par défaut : au centre de la carte
        this.joueur = new Joueur("slay", carte.getLongueur() / 2, carte.getLargeur() / 2, 1, 0) ;
        this.viewJoueur = new ViewJoueur(joueur);
        this.clavier = new KeyHandler();
        this.addKeyListener(clavier);
        this.setFocusable(true);
        this.requestFocusInWindow();

        //pour afficher le menuAction 
        this.menuAction = new MenuAction(this) ;
        add(menuAction) ;
        this.isClicked = false ;

        //pour afficher l'inventaire du joueur (en cours : quand on clique sur une case libre)
        // this.invMachine = new InvMachine(joueur,this) ;
        // add(invMachine);
        
        // Pour séléctionner une case
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // seulement si une case n'a pas déjà été sélectionné
                if (!isClicked) {
                    // pour avoir les valeurs de là où on a cliqué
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
        //pour démarrer l'affichage en haut à gauche et pas au milieu de l'écran
        int startX = (getWidth() - (cellSize * viewCarte.getCarte().getLongueur())) / 2;
        int startY = (getHeight() - (cellSize * viewCarte.getCarte().getLargeur())) / 2;
        viewCarte.draw(g, cellSize, xCurrentCell, yCurrentCell, startX, startY, this);
        viewJoueur.draw(g, cellSize, startX, startY);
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
            // Pour afficher l'inventaire de machine
            if (isClicked) {
                int i = viewCarte.getICase() ;
                int j = viewCarte.getJCase() ;
                if (i!=-1&&j!=-1&&carte.getCases()[i][j].getTypeCase()==null) {
                    menuAction.setVisible(true);
                    this.setFocusable(false);
                    revalidate();
                    repaint();
                }
                isClicked = false ;
            }
            this.setFocusable(true);
            //mis à jour des infos
            update();
            //Dessiner l'écran avec les infos mis à jour
            repaint(); //appel de la fonction "paintComponent()"
            try {
                Thread.sleep(1000 / 60); // 60 FPS : 60 images par seconde
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Déplacement du joueur sur la carte selon la touche de clavier pressée 
    private void update() {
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
        if (carte.getCases()[newY][newX].getTypeCase()==null && carte.getCases()[newY][newX].getType() == 1 || (newX == carte.getLongueur() / 2 && newY == carte.getLargeur() / 2)){
            joueur.setJoueurX(newX);
            joueur.setJoueurY(newY);
        }
    
        // Réinitialiser les états des touches
        clavier.upPressed = false;
        clavier.downPressed = false;
        clavier.leftPressed = false;
        clavier.rightPressed = false;
    }
    

    
    public void setIsCliked(boolean b) {
        this.isClicked = b ;
    }

    public boolean getIsClicked() {
        return this.isClicked ;
    }

    public Joueur getJoueur() {
       return this.joueur ;
    }

    public ViewCarte getViewCarte(){
        return this.viewCarte ;
    }

}
