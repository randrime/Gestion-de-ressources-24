package main ;

import javax.swing.*;
import java.awt.*;
import main.Modele.*;
import main.Vue.*;


public class Jeu extends JPanel implements Runnable {
    
    private Carte carte ;
    private Joueur joueur ;
    // private MenuPrincipal mp ;
    Thread gameThread ; //Pour animer (run) le jeu jusqu'à ce qu'on le stop 


    public static void main(String[] args) throws Exception {
        ViewJeu.afficheJeu();

    }


    // -------------------------------------------- RUN GAME ------------------------------------
     public void startGameThread(){
        this.gameThread = new Thread(this); //this = la classe actuelle 
        this.gameThread.start();
    }


    //Fonction pour créer la boucle de jeu 
    @Override
    public void run(){
         while(this.gameThread != null){
            //Mettre à jour les informations 
            update();
            //Dessiner l'écran avec les infos mis à jour
            repaint(); //appel de la fonction "paintComponent()"
        }
    }

    //Les fonctions auxiliaires 
     public void update(){

    }

    public void paintComponent(Graphics g){ //une méthode standart intégré dans Java pour dessiner des choses sur JPanel
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.fillRect(100, 100, WIDTH, HEIGHT);
    }
}


