package main.Vue;

import main.GamePanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JButton;

public class MenuAction extends Ecran{
    private GamePanel gamePanel ;
    private JButton ajoutmachine ;
    private JButton deplacement ;

    public MenuAction(GamePanel gamePanel, Dimension dimension){
        this.gamePanel = gamePanel ;
        setSize(dimension);
        setVisible(false);
        this.ajoutmachine = new JButton("Ajouter une machine") ;
        ajoutmachine.addActionListener(e -> System.out.println("A implémenter"));
        add(ajoutmachine) ;
        this.deplacement = new JButton("Se rendre ici") ;
        add(deplacement) ;
        add(exitButton) ;
    }

    @Override
    protected String getText() {
        return "Retour" ;
    }

    @Override
    protected void exitAction() {
        setVisible(false);
        this.gamePanel.setIsCliked(false);
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        if (gamePanel.getIsClicked()) {
            super.paintComponent(g);
            if (gamePanel.getIsClicked()) {
                // juste en changeant le background ça m'affichait un écran noir quand je 
                // changeait la taille de la fenêtre donc :
                Graphics2D g2d = (Graphics2D) g.create();
                
                // pour mettre la couleur transparente sur tout l'écran
                g2d.setColor(new Color(0, 0, 0, 100));
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // pour mettre le panel transparent
                setOpaque(false);
            } else {
                setBackground(new Color(0,0,0,0));
            }
        } else {
            setBackground(new Color(0,0,0,0));
        }
    }
}
