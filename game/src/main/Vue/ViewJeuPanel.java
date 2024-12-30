package main.Vue;

import main.Modele.Carte;
import main.Modele.CaseMarche;
import main.Modele.CaseRessource;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ViewJeuPanel extends JPanel implements Runnable {
    private Carte carte;
    private Thread gameThread; // gère la boucle de jeu principale
    private KeyHandler clavier; //Utilisation du clavier pour déplacement
    //position du joueur par défaut : au centre de la carte
    private int joueurX ; 
    private int joueurY ; 
    private int cellSize;
    private int joueurSpeed = 1; // Vitesse du joueur : déplacement case par case
    // Pour avoir la position de là où la souris a cliqué 
    // (par défaut -1 = en dehors de la carte)
    private static int xCurrentCell = -1 ;
    private static int yCurrentCell = -1 ;
    //Affichage ressource : 
    private ViewRessource viewRessource;


    public ViewJeuPanel(Carte carte) {
        this.carte = carte;
        this.joueurX = carte.getLongueur()/2; 
        this.joueurY = carte.getLargeur()/2; 
        this.clavier = new KeyHandler(); 
        this.addKeyListener(clavier);
        this.setFocusable(true);
        this.setLayout(null);
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e){
                // pour avoir les valeurs de là où on a cliqué
                xCurrentCell = e.getX();
                yCurrentCell = e.getY();
            }
        });
        this.cellSize = Math.min(getWidth() / carte.getLongueur(), getHeight() / carte.getLargeur()); 
        this.viewRessource = new ViewRessource(cellSize);
    }

    public void setPlayerPosition(int x, int y) {
        this.joueurX = x;
        this.joueurY = y;
        repaint(); //redessiner à chaque changement de position
    }

    public void setCellSize(int size) {
        this.cellSize = size;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //dessiner la carte 
        drawCarte(g); 
        int startX = (getWidth() - (cellSize * carte.getLongueur())) / 2;
        int startY = (getHeight() - (cellSize * carte.getLargeur())) / 2;
        //dessiner les ressources
        viewRessource.drawRessources(g, carte, startX, startY);
        //dessiner le joueur
        drawPlayer(g); 
    }
    
    //------------------------------------------------ LES FONCTIONS AUXILIAIRES -------------------------------------------------------------
    //DESSINER LA CARTE : 

    private void drawCarte(Graphics g) {

        //pour démarrer l'affichage en haut à gauche et pas au milieu de l'écran
        int startX = (getWidth() - (cellSize * carte.getLongueur())) / 2;
        int startY = (getHeight() - (cellSize * carte.getLargeur())) / 2;

        //pour chaque case du tableau, on affiche un carré de couleur de taille cellSize
        for (int i = 0; i < carte.getLargeur() ; i++) {
            for (int j = 0; j < carte.getLongueur() ; j++) {
                int x = startX + j * cellSize;
                int y = startY + i * cellSize;
                
                //DESSINER LE MARCHÉ
                if (carte.getCases()[i][j] instanceof CaseMarche) {
                    g.setColor(Color.BLUE); // Couleur spécifique pour le marché
                }else if(carte.getCases()[i][j] instanceof CaseRessource){
                    CaseRessource caseRessource = (CaseRessource) carte.getCases()[i][j];
                    String nomRessource = caseRessource.getRessource().getNom();
                    g.setColor(viewRessource.getColorForResource(nomRessource)); // Colorer la case selon la ressource
                }else if (carte.getCases()[i][j].getType() == 1) {
                    g.setColor(new Color(119, 221, 119));
                } else {
                    g.setColor(new Color(210, 180, 140));
                }

                g.fillRect(x, y, cellSize, cellSize);
                g.setColor(new Color(200, 238, 144));
                g.drawRect(x, y, cellSize, cellSize);
                // à chaque case on vérifie si c'est celle qu'on a séléctionné
                drawSelect(g, x, y);         
            }
        }  
    }


    //DESSINER LE JOUEUR :

    private void drawPlayer(Graphics g) {
        //pour démarrer l'affichage en haut à gauche et pas au milieu de l'écran
        int startX = (getWidth() - (cellSize * carte.getLongueur())) / 2;
        int startY = (getHeight() - (cellSize * carte.getLargeur())) / 2;

        g.setColor(Color.BLACK);
        g.fillRect(startX + joueurX * cellSize, startY + joueurY * cellSize, cellSize, cellSize);
    }


    //DESSINER LA CASE SELECTIONNEE :

    private void drawSelect(Graphics g, int x, int y){
        // Si on est hors de la map
        if (xCurrentCell==-1||yCurrentCell==-1) {
            return ;
        }
        // Pour pouvoir faire mes traits de la séléction plus épais 
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(2));
        // si on est dans la cellule qu'on a select
        if (xCurrentCell>x&&xCurrentCell<x+cellSize&&yCurrentCell>y&&yCurrentCell<y+cellSize) {
            g.setColor(Color.RED);
            g.drawRect(x, y, cellSize, cellSize);
        }

        // Parce que dans la fonction drawCarte(g) le drawRect repasse par dessus le trait rouge créé précédemment

        // (théoriquement on pourrait laisser les deux prochains if vide pour dire qu'on fait rien
        // lorsqu'on est dans ces cellules mais vu que je veux des traits + épais quand on select)

        // on regarde la cellule à droite de celle actuelle
        if (xCurrentCell+cellSize>x&&xCurrentCell+cellSize<x+cellSize&&yCurrentCell>y&&yCurrentCell<y+cellSize) {
            // on colorie la ligne gauche 
            g.setColor(Color.RED);
            g.drawLine(x, y, x , y+cellSize);
        }
        // on regarde la cellule en bas de celle actuelle
        if (yCurrentCell+cellSize>y&&yCurrentCell+cellSize<y+cellSize&&xCurrentCell>x&&xCurrentCell<x+cellSize) {
            // on colorie la ligne haute 
            g.setColor(Color.RED);
            g.drawLine(x, y, x+cellSize , y);
        }
        g2d.setStroke(new BasicStroke(1)) ;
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
            this.cellSize = Math.min(getWidth() / carte.getLongueur() , getHeight() / carte.getLargeur() ); 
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

    //Déplacement du joueur sur la carte selon la touche de clavier pressée 
    private void update() {
        if (clavier.upPressed && joueurY > 0) { //deuxième condition pour ne pas sortir au delà des limites de la carte 
            joueurY -= joueurSpeed;
            clavier.upPressed = false ; 

        }
        if (clavier.downPressed && joueurY < carte.getLargeur()-1) {
            joueurY += joueurSpeed;
            clavier.downPressed = false ; 
        }
        if (clavier.leftPressed && joueurX > 0) {
            joueurX -= joueurSpeed;
            clavier.leftPressed = false ; 
        }
        if (clavier.rightPressed && joueurX < carte.getLongueur()-1) {
            joueurX += joueurSpeed;
            clavier.rightPressed = false ; 
        }
    }

    // ----- GETTERS ------
    public Carte getCarte() { return this.carte; }
    public int getCellSize() { return this.cellSize; }
}
