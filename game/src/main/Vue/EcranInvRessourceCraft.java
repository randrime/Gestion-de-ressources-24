package main.Vue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import main.GamePanel;
import main.Vue.ViewInventaire.InvRessource;

public class EcranInvRessourceCraft extends Ecran{
    private InvRessource invRessource ;
    private EcranRecette ecranRecette ;
    private GamePanel gamePanel ;

    public EcranInvRessourceCraft(GamePanel gamePanel){
        this.gamePanel = gamePanel ;
        this.invRessource = new InvRessource(gamePanel) ;
        this.ecranRecette = new EcranRecette() ;

        this.setOpaque(false );
        setVisible(false);

        add(invRessource) ;
        add(exitButton) ;

        gamePanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                Dimension newSize = gamePanel.getSize();
                setSize(newSize); 
            }
        });


    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        if (!gamePanel.getIsClicked()) {
            g.setColor(new Color(0, 0, 0, 100));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
        
    }



    @Override
    protected String getText() {
       return "Fermer" ;
    }

    @Override
    protected void exitAction() {
        this.setVisible(false);
    }

}
