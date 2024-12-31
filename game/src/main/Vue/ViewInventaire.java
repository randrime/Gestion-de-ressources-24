package main.Vue;

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JButton;

import main.GamePanel;
import main.Modele.*;

public interface ViewInventaire {

    public static class InvMachine implements ViewInventaire{
        private Machine[] machines ;
        private ViewMachine viewMachine ;
        private Joueur j ;
        private ViewCarte viewCarte ;

        public InvMachine(GamePanel gamePanel){
            this.j = gamePanel.getJoueur() ;
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            j.addInventaire(new JamFactory());
            
            this.viewCarte = gamePanel.getViewCarte() ;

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
                        j.rmMachine(temp) ;
                        menuAction.exitAction();
                        viewCarte.addMachine(temp);
                    });
                    image.setPreferredSize(new Dimension(150, 150));
                    image.setOpaque(false);            
                    image.setContentAreaFilled(false);      

                    menuAction.add(image);
                }
            }
        }

    }

    public static class InvRessource implements ViewInventaire{

        // private Ressource[][] ressources ;
        
        public InvRessource(Joueur j){
            // this.ressources = j.getInvRessources() ;
        }



        
    }
    
} 