package main.Vue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import main.GamePanel;
import main.Modele.Recette;
import main.Vue.ViewInventaire.InvRessource;

public class EcranInvRessourceCraft extends Ecran{
    private InvRessource invRessource ;
    private Recette recetteCraft = new Recette(this) ;
    private EcranRecette ecranRecette ;
    private GamePanel gamePanel ;

    public EcranInvRessourceCraft(GamePanel gamePanel){
        this.gamePanel = gamePanel ;
        this.invRessource = new InvRessource(gamePanel) ;
        this.ecranRecette = new EcranRecette(recetteCraft,gamePanel.getJoueur(), invRessource) ;

        this.setOpaque(false );
        setVisible(false);
        setLayout(null);
        
        add(invRessource) ;
        add(ecranRecette) ;
        add(exitButton) ;

        gamePanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updatePanelSizes();
            }
        });

        updatePanelSizes();
    }

    private void updatePanelSizes() {
        // pour que chaque panel prenne la moitié de l'écran (navbar exclus)
        Dimension dimension = gamePanel.getSize();
        setSize(dimension);

        int panelWidth = dimension.width / 2;
        int panelHeight = dimension.height;

        invRessource.setBounds(0, 0, panelWidth, panelHeight); 
        ecranRecette.setBounds(panelWidth, 0, panelWidth, panelHeight); 

        // Positionner le bouton de fermeture (par exemple, en haut à droite)
        int buttonWidth = 100;
        int buttonHeight = 30;
        exitButton.setBounds( gamePanel.getWidth() - buttonWidth - 50, gamePanel.getHeight() - buttonHeight - 50, buttonWidth, buttonHeight);

        revalidate();
        repaint();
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

    public InvRessource getInvRessource() {
       return this.invRessource ;
    }

}
