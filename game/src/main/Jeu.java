package main ;

import javax.swing.*;
import java.awt.*;
import main.Modele.*;
import main.Vue.*;


public class Jeu extends JPanel implements Runnable {

    private Thread gameThread;
    private KeyHandler clavier;
    private ViewCarte vcarte;
    //position par défaut du joueur
    private int joueurX ; 
    private int joueurY ; 
    private int joueurSpeed ; 


    public Jeu(ViewCarte vcarte) {
        this.vcarte = vcarte;
        this.clavier = new KeyHandler();
        this.addKeyListener(clavier);
        this.setFocusable(true);
        this.joueurX = 0 ;
        this.joueurY = 52 ; 
        this.joueurSpeed = 1 ; 
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while (gameThread != null) {
            //mis à jour des infos
            update();
            //dessiner l'écran selon les infos mis à jour
            repaint();
            try {
                Thread.sleep(1000 / 60); // 60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void update() {
        if (clavier.upPressed) {
            joueurY -= joueurSpeed;
        }
        if (clavier.downPressed) {
            joueurY += joueurSpeed;
        }
        if (clavier.leftPressed) {
            joueurX -= joueurSpeed;
        }
        if (clavier.rightPressed) {
            joueurX += joueurSpeed;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        vcarte.paintComponent(g); // Dessine la carte
        
    }
    
    


}