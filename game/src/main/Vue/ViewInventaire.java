package main.Vue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.util.Timer;

import javax.swing.JButton;

import main.GamePanel;
import main.Modele.*;

public interface ViewInventaire {

    public static class InvMachine implements ViewInventaire{
        private Machine[] machines ;
        private ViewMachine viewMachine ;
        private Joueur j ;
        private GamePanel gamePanel ;

        public InvMachine(GamePanel gamePanel){
            this.gamePanel = gamePanel ;
            this.j = gamePanel.getJoueur() ;
            j.addInventaire(new JamFactory(j));
            j.addInventaire(new CocktailMaker(j));
            j.addInventaire(new DropCollector(j));
            j.addInventaire(new FruitMixer(j));
            j.addInventaire(new FruitPicker(j));
            this.machines = j.getInvMachines() ;
            this.viewMachine = new ViewMachine() ;
        }

        public void draw(MenuAction menuAction) {
            for (int i = 0; i < machines.length; i++) {
                if (machines[i]!=null) {
                    Machine temp = machines[i] ;
                    JButton image = new JButton(){
                        @Override
                        protected void paintComponent(Graphics g){
                            super.paintComponent(g);
                            viewMachine.draw(g, temp, this);
                        }
                    } ;
                    // TODO : TOOLTIP SWING
                    image.setToolTipText("les infos de la machine");
                    image.addActionListener(e->{
                        if (gamePanel.addMachinetoMap(temp)) {
                            j.rmMachine(temp) ;
                            menuAction.exitAction();
                        } else {
                            Graphics g = menuAction.getGraphics() ;
                            String texte = "Impossible d'ajouter la machine ici";
                            Font nouvellePolice = new Font("Arial", Font.PLAIN, 30); 
                            g.setFont(nouvellePolice);
                            // Pour centrer le texte
                            FontMetrics fontMetrics = g.getFontMetrics(); 
                            g.setColor(Color.WHITE);
                            g.drawString(texte, (menuAction.getWidth() - fontMetrics.stringWidth(texte)) / 2, menuAction.getHeight()-250);
                        }   
                    });
                    image.setPreferredSize(new Dimension(150, 150));
                    image.setOpaque(false);            
                    image.setContentAreaFilled(false);      

                    menuAction.add(image);
                }
            }
        }

    }

    public static class InvRessource extends Ecran implements ViewInventaire{

        private Ressource[][] ressources ;
        private ViewRessource viewRessource ;
        private Joueur joueur ;
        private GamePanel gamePanel ;
        
        public InvRessource(GamePanel gamePanel){
            this.gamePanel = gamePanel ;
            this.joueur = gamePanel.getJoueur() ;
            this.ressources = joueur.getInvRessources() ;
            this.viewRessource = new ViewRessource() ;
        }


        public void draw(NavBar navBar){

        }



        
    }
    
} 