package main.Vue;

import main.GamePanel;
import main.Vue.ViewInventaire.InvMachine;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.JButton;

public class MenuAction extends Ecran{
    private GamePanel gamePanel ;
    private JButton ajoutmachine ;
    private JButton deplacement ;

    private InvMachine invMachine ;
    private boolean afficherInvMachine ;

    public MenuAction(GamePanel gamePanel){
        this.gamePanel = gamePanel ;
        this.invMachine = new InvMachine(gamePanel) ;

        // pour pas que le menu s'afficje direct quand on démarre le jeu
        setVisible(false);

        //implémentation du bouton Ajouter une machine
        this.ajoutmachine = new JButton("Ajouter une machine") ;
        ajoutmachine.addActionListener(e -> {
            // on cache ces boutons
            ajoutmachine.setVisible(false);
            deplacement.setVisible(false);
            //on affiche l'inventaire
            afficherInvMachine = true;
            invMachine.draw(this) ;
            repaint();
        });
        add(ajoutmachine) ;

        //implémentation du bouton Se rendre ici (en cours)
        this.deplacement = new JButton("Se rendre ici") ;
        deplacement.addActionListener(e->{
            System.out.println("A venir");
        });
        add(deplacement) ;


        add(exitButton) ;

        // pour que le menu soit tjrs a la taille de gamepanel
        gamePanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                Dimension newSize = gamePanel.getSize();
                setSize(newSize); 
                positionnerBoutons();
            }
        });
    }

    @Override
    protected String getText() {
        return "Retour" ;
    }

    @Override
    protected void exitAction() {
        // cacher le panel
        setVisible(false);
        this.gamePanel.setIsCliked(false);
        
        // pour ne pas additionner les machines
        for (Component comp : getComponents()) {
            if (comp instanceof JButton && comp!= exitButton && comp!= ajoutmachine && comp!= deplacement) {
                // Supprimer les images
                remove(comp);
            }
        }
    
        // pour qu'il apparaisse quand on va recliquer sur une case
        ajoutmachine.setVisible(true);
        deplacement.setVisible(true);
        this.afficherInvMachine = false ;
    }

    @Override
    public void paintComponent(Graphics g){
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

            // pour afficher l'inventaire de machine
            if (afficherInvMachine) {
                String texte = "Cliquez sur une machine pour l'ajouter";
                Font nouvellePolice = new Font("Arial", Font.PLAIN, 30); 
                g.setFont(nouvellePolice);
                // Pour centrer le texte
                FontMetrics fontMetrics = g.getFontMetrics(); 
                g.setColor(Color.WHITE);
                g.drawString(texte, (getWidth() - fontMetrics.stringWidth(texte)) / 2, getHeight()-150);
            } else {
                repaint() ;
            }
        } else {
            setBackground(new Color(0,0,0,0));
        }

        // Positionner les boutons
        positionnerBoutons();
    }

    private void positionnerBoutons() {
        // Taille de la fenêtre
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // Taille des boutons
        int buttonWidth = 200;
        int buttonHeight = 50;

        // Positionner les deux boutons au centre
        ajoutmachine.setBounds(
                (panelWidth - buttonWidth) / 2 , // Centrer horizontalement
                (panelHeight - buttonHeight) / 2 - buttonHeight - 10, // Centrer verticalement (légèrement au-dessus du centre)
                buttonWidth, 
                buttonHeight
        );

        deplacement.setBounds(
                (panelWidth - buttonWidth) / 2 , // Centrer horizontalement
                (panelHeight - buttonHeight) / 2 + 10, // Juste en dessous du centre
                buttonWidth, 
                buttonHeight
        );

        // Positionner le bouton "Retour" en bas à droite
        exitButton.setBounds(
                panelWidth - buttonWidth - 20, // 20px de marge depuis le bord droit
                panelHeight - buttonHeight - 20, // 20px de marge depuis le bord bas
                buttonWidth, 
                buttonHeight
        );
    }

}
