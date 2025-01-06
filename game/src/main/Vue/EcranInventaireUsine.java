package main.Vue;

import java.awt.*;
import javax.swing.*;
import main.GamePanel;
import main.Modele.Joueur;
import main.Modele.Machine;
import main.Modele.Ressource;

public class EcranInventaireUsine extends EcranInventaireMachine {
    private Machine.Usine usine ;
    private Ressource[] invUsine ;

    public EcranInventaireUsine(GamePanel gamePanel, Joueur joueur) {
        super(gamePanel, joueur);
    }

    @Override
    public void initInventory(Machine machine){
        this.usine = (Machine.Usine) machine ;
        this.invUsine = usine.getInventory() ;
        this.usine.setEcranInventaire(this) ;
        initialiserUI();
    }

    @Override
    protected void initialiserUI() {
        setLayout(new BorderLayout());
        setBackground(new Color(200, 220, 255)); // Couleur de fond claire

        // Titre
        JLabel titleLabel = new JLabel("Inventaire de l'Usine", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH); // Ajouter le titre en haut

        // Panneau d'inventaire
        JPanel inventoryPanel = new JPanel();
        inventoryPanel.setLayout(new GridLayout(0, 1)); // Disposition verticale

        for (Ressource ressource : invUsine) {
            if (ressource != null && ressource.getQuantite() > 0) {
                JButton ressourceButton = new JButton(ressource.getNom() + " (x" + ressource.getQuantite() + ")");
                ressourceButton.addActionListener(e -> {
                    // Transférer la ressource de la machine au joueur
                    joueur.addRessource(ressource);
                    usine.removeFromInventory(ressource);
                    updateInventoryDisplay(usine.getInventory());
                });
                inventoryPanel.add(ressourceButton);
            }
        }    

        add(inventoryPanel, BorderLayout.CENTER);

        // Bouton de sortie
        JButton exitButton = new JButton("Fermer");
        exitButton.addActionListener(e -> dispose()); // Fermer la fenêtre de dialogue
        add(exitButton, BorderLayout.SOUTH); // Ajouter le bouton de sortie en bas

        setSize(600, 400); // Définir une taille plus grande pour la fenêtre
        setLocationRelativeTo(gamePanel); // Centrer la fenêtre par rapport au panneau de jeu
        // setVisible(true); // Afficher la fenêtre de dialogue
    }

    private void updateInventoryDisplay(Ressource[] inventory) {
        SwingUtilities.invokeLater(() -> {
            this.invUsine = inventory; // Mettre à jour la référence locale
            initialiserUI();
            revalidate();
            repaint();
        });
    }

}
