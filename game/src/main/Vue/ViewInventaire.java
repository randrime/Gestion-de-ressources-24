package main.Vue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JButton;

import main.GamePanel;
import main.Modele.JamFactory;
import main.Modele.Joueur;
import main.Modele.Machine;
import main.Modele.Ressource;
import main.Modele.TypeCase;

public interface ViewInventaire{

    public <T extends TypeCase> void draw(Graphics g, T objet , int cellSize, int startX, int startY) ;

    public static class InvMachine implements ViewInventaire {
        private Machine[][] machines ;
        private ViewMachine viewMachine ;

        public InvMachine(Joueur j, GamePanel gamePanel){
            // Dimension d = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
            // setSize(d);
            j.addInventaire(new JamFactory());
            this.machines = j.getInvMachines() ;
        }

        @Override
        public<T extends TypeCase> void draw(Graphics g, T machine, int cellSize, int startX, int startY) {
            return ;
        }


    }

    public static class InvRessource implements ViewInventaire{

        private Ressource[][] ressources ;
        
        public InvRessource(Joueur j){
            this.ressources = j.getInvRessources() ;
        }

        @Override
        public <T extends TypeCase> void draw(Graphics g, T objet, int cellSize, int startX, int startY) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'draw'");
        }



        
    }
    
} 