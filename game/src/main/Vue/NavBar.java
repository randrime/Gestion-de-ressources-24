package main.Vue;

import java.awt.*;
import javax.swing.*;

import main.GamePanel;
import main.Modele.Joueur;
import main.Vue.ViewInventaire.InvRessource;

public class NavBar extends Ecran {
    // Pour afficher les boutons
    private JPanel buttonPanel;
    private JButton inventaire;
    private JButton save;
    
    // Pour afficher l'inventaire (en cours)
    private JPanel inventairePanel ;
    private Joueur joueur ;
    private InvRessource invRessource ;

    // Pour l'action listenener de exitbouton
    private MenuPrincipal mp ;
    private GamePanel gamePanel ;

    public NavBar(MenuPrincipal menuPrincipal, GamePanel gamePanel) {
        super();
        // Initialisation des éléments graphiques de la NavBar
        setLayout(new BorderLayout());
        setBackground(new Color(165, 114, 91));

        // Pour l'action listenener de exitbouton
        this.mp = menuPrincipal ;
        this.gamePanel = gamePanel ;

        // Pour pouvoir ajouter des espaces à gauche et à droite des boutons
        // On met les boutons dans un JPanel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setOpaque(false);  // Rend le panel des boutons transparent

        // Initialisation des boutons
        inventaire = new JButton("Inventaire");
        save = new JButton("Sauvegarder");

        // Ajout des évènements


        // Définir une taille fixe pour tous les boutons
        Dimension buttonSize = new Dimension(150, 40);

        // Pour forcer les boutons de garder leur taille
        configureButton(inventaire, buttonSize);
        configureButton(save, buttonSize);
        configureButton(exitButton, buttonSize);

        // Ajout des boutons centrés sur le panel et espacés 
        buttonPanel.add(Box.createVerticalGlue());
        buttonPanel.add(inventaire);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(save);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(exitButton);
        buttonPanel.add(Box.createVerticalGlue());

        // Ajout du panel de boutons au centre avec des espaces horizontaux
        add(Box.createHorizontalStrut(20), BorderLayout.WEST);
        add(buttonPanel, BorderLayout.CENTER);
        add(Box.createHorizontalStrut(20), BorderLayout.EAST);
    }

    private void configureButton(JButton button, Dimension size) {
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setMinimumSize(size);
        button.setMargin(new Insets(10, 15, 10, 15));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Redonner le focus à GamePanel quand on clique sur un bouton
        button.setFocusable(false);
        button.addActionListener(e -> {
            if (SwingUtilities.getRoot(this) instanceof JFrame frame) {
                Component centerPanel = frame.getContentPane().getComponent(0);
                if (centerPanel instanceof GamePanel gamePanel) {
                    gamePanel.requestFocusInWindow();
                }
            }
        });
    }

    @Override
    protected String getText() {
        return "Retour";
    }

    @Override
    protected void exitAction() {
        gamePanel.setVisible(false);
        this.setVisible(false);
        mp.setVisible(true) ;
    }
}
