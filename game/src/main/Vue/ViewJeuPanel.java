package main.Vue;

import main.Modele.Carte;

import javax.swing.*;
import java.awt.*;

public class ViewJeuPanel extends JPanel implements Runnable {
    private Carte carte;
    private Thread gameThread; // gère la boucle de jeu principale
    private KeyHandler clavier; //Utilisation du clavier pour déplacement
    //position du joueur par défaut : au centre de la carte
    private int joueurX ; 
    private int joueurY ; 
    private int cellSize;
    private int joueurSpeed = 1; // Vitesse du joueur : déplacement case par case

    public ViewJeuPanel(Carte carte) {
        this.carte = carte;
        this.joueurX = carte.getLongueur()/2; 
        this.joueurY = carte.getLargeur()/2; 
        this.clavier = new KeyHandler(); 
        this.addKeyListener(clavier);
        this.setFocusable(true);
        this.setLayout(null);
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
        drawCarte(g); //dessiner la carte 
        drawPlayer(g); //dessiner le joueur
    }
    
    //------------------------------------------------ LES FONCTIONS AUXILIAIRES -------------------------------------------------------------
    //DESSINER LA CARTE : 

    private void drawCarte(Graphics g) {
        
        //taille du gameFrame
        int width = getWidth();
        int height = getHeight();
        
        // taille du tableau 2D Carte
        int rows = carte.getLargeur();
        int cols = carte.getLongueur();

        //taille de la cellule en fonction de la taille de l'écran (le ratio)
        cellSize = Math.min(width / cols, height / rows); 

        //pour démarrer l'affichage en haut à gauche et pas au milieu de l'écran
        int startX = (width - (cellSize * cols)) / 2;
        int startY = (height - (cellSize * rows)) / 2;

        //pour chaque case du tableau, on affiche un carré de couleur de taille cellSize
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int x = startX + j * cellSize;
                int y = startY + i * cellSize;

                if (carte.getCases()[i][j].getType() == 1) {
                    g.setColor(new Color(119, 221, 119));
                } else {
                    g.setColor(new Color(210, 180, 140));
                }
                g.fillRect(x, y, cellSize, cellSize);
                g.setColor(new Color(200, 238, 144));
                g.drawRect(x, y, cellSize, cellSize);
            }
        }
    }

    //DESSINER LE JOUEUR :

    private void drawPlayer(Graphics g) {
        //taille du gameFrame
        int width = getWidth();
        int height = getHeight();
        
        // taille du tableau 2D Carte
        int rows = carte.getLargeur();
        int cols = carte.getLongueur();

        //taille de la cellule en fonction de la taille de l'écran (le ratio)
        cellSize = Math.min(width / cols, height / rows); 

        //pour démarrer l'affichage en haut à gauche et pas au milieu de l'écran
        int startX = (width - (cellSize * cols)) / 2;
        int startY = (height - (cellSize * rows)) / 2;

        g.setColor(Color.BLACK);
        g.fillRect(startX + joueurX * cellSize, startY + joueurY * cellSize, cellSize, cellSize);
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
