package main ;

import javax.swing.*;
import java.awt.*;
import main.Modele.*;
import main.Vue.*;


public class Jeu extends JPanel implements Runnable {

    private Thread gameThread;
    private KeyHandler clavier;
    private ViewCarte vcarte;
    private ViewJoueur vjoueur ; 
    private int joueurX;
    private int joueurY;  
    private int joueurSpeed = 1; 


    public Jeu(ViewCarte vcarte, ViewJoueur vjoueur) {
        this.vcarte = vcarte;
        this.vjoueur = vjoueur;
        this.clavier = new KeyHandler();
        this.addKeyListener(clavier);
        this.setFocusable(true);
        this.joueurX = 0 ; 
        this.joueurY = 52 ; 
        vjoueur.setPosition(joueurX, joueurY);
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
        if (clavier.upPressed && joueurY > 0) {
            vjoueur.setPosition(joueurX, joueurY-joueurSpeed); 
        }
        if (clavier.downPressed  && joueurY < vcarte.getCarte().getLargeur() - 1) {
            vjoueur.setPosition(joueurX, joueurY+joueurSpeed); 
        }
        if (clavier.leftPressed && joueurX > 0) {
            vjoueur.setPosition(joueurX-joueurSpeed, joueurY); 
        }
        if (clavier.rightPressed && joueurX < vcarte.getCarte().getLongueur() - 1) {
            vjoueur.setPosition(joueurX+joueurSpeed, joueurY); 
        }
    }
    
}