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
        initialiserUI();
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

        // Bouton de sortie
        JButton exitButton = new JButton("Fermer");
        exitButton.addActionListener(e -> dispose()); // Fermer la fenêtre de dialogue
        add(exitButton, BorderLayout.SOUTH); // Ajouter le bouton de sortie en bas
        

        // Créer un Timer pour mettre à jour l'affichage périodiquement
        // Timer updateTimer = new Timer(1000, e -> updateInventoryDisplay());
        // updateTimer.start();

        
        

        

        // Ressource[] inventory = ((Machine.Recolteuse) machine).getInventory();
        // for (Ressource ressource : inventory) {
        //     if (ressource != null) {
        //         JButton ressourceButton = new JButton(ressource.getNom() + " (x" + ressource.getQuantite() + ")");
        //         ressourceButton.addActionListener(e -> {
        //             // Transférer la ressource de la machine au joueur
        //             // joueur.addRessource(ressource);
        //             // ((Machine.Recolteuse) machine).removeFromInventory(ressource);
        //             // updateInventoryDisplay(); // Mettre à jour l'affichage de l'inventaire
        //         });
        //         inventoryPanel.add(ressourceButton); // Ajouter le bouton au panneau d'inventaire
        //     }
        // }

        // add(inventoryPanel, BorderLayout.CENTER); // Ajouter le panneau d'inventaire au centre

        

        // setSize(600, 400); // Définir une taille plus grande pour la fenêtre (largeur x hauteur)
        // setLocationRelativeTo(gamePanel); // Centrer la fenêtre par rapport au panneau de jeu
        // setVisible(true); // Afficher la fenêtre de dialogue
    }

    private void updateInventoryDisplay() {
        removeAll(); // Effacer les composants précédents
        initialiserUI(); // Réinitialiser l'interface utilisateur pour rafraîchir l'affichage
        revalidate(); // Rafraîchir la disposition
        repaint(); // Redessiner le panneau
    }


   
}
