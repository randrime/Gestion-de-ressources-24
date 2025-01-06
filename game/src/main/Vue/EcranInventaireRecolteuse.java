package main.Vue;

import java.awt.*;
import javax.swing.*;
import main.GamePanel;
import main.Modele.Joueur;
import main.Modele.Machine;
import main.Modele.Ressource;

public class EcranInventaireRecolteuse extends EcranInventaireMachine {
    private Machine.Recolteuse recolteuse ;
    private Ressource[] invRessRecolt ;

    public EcranInventaireRecolteuse(GamePanel gamePanel, Joueur joueur) {
        super(gamePanel, joueur); 
    }

    @Override
    public void initInventory(Machine machine) {
        this.recolteuse = (Machine.Recolteuse) machine ;
        this.invRessRecolt = recolteuse.getInventory() ;
        System.out.println("EcranRecol"+recolteuse);
        this.recolteuse.setEcranInventaire(this); // Associer cet écran à la récolteuse
        initialiserUI();
        updateInventoryDisplay(invRessRecolt) ;
    }
    

    @Override
    protected void initialiserUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(200, 220, 255)); // Couleur de fond claire pour une meilleure visibilité

        // Panneau de titre
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("Inventaire de la Récolteuse", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH); // Ajouter le panneau de titre en haut

        // Panneau d'inventaire
        JPanel inventoryPanel = new JPanel();
        inventoryPanel.setLayout(new GridLayout(0, 1)); // Disposition verticale pour les boutons de ressources
        inventoryPanel.setOpaque(false); // Fond transparent

        for (Ressource ressource : invRessRecolt) {
            if (ressource != null && ressource.getQuantite() > 0) {
                JButton ressourceButton = new JButton(ressource.getNom() + " (x" + ressource.getQuantite() + ")");
                ressourceButton.addActionListener(e -> {
                    // Transférer la ressource de la machine au joueur
                    joueur.addRessourceDeBase(ressource);
                    recolteuse.removeFromInventory(ressource);
                    updateInventoryDisplay(recolteuse.getInventory());
                });
                inventoryPanel.add(ressourceButton);
            }
        }    

        add(inventoryPanel, BorderLayout.CENTER); // Ajouter le panneau d'inventaire au centre

        // Bouton de sortie
        JButton exitButton = new JButton("Fermer");
        exitButton.addActionListener(e -> dispose()); // Fermer la fenêtre de dialogue
        add(exitButton, BorderLayout.SOUTH); // Ajouter le bouton de sortie en bas
        
        setSize(600, 400); // Définir une taille plus grande pour la fenêtre (largeur x hauteur)
        setLocationRelativeTo(gamePanel); // Centrer la fenêtre par rapport au panneau de jeu
        setVisible(true); // Afficher la fenêtre de dialogue
    }

    public void updateInventoryDisplay(Ressource[] inventory) {
        SwingUtilities.invokeLater(() -> {
            this.invRessRecolt = inventory; // Mettre à jour la référence locale
            initialiserUI();
            revalidate();
            repaint();
        });
    }
    

   
}
