package main.Vue;

import java.awt.*;
import javax.swing.*;
import main.GamePanel;
import main.Modele.Joueur;
import main.Modele.Machine;
import main.Modele.Ressource;

public class EcranInventaireUsine extends EcranInventaireMachine {
    private Machine usine ;
    private Ressource[] invUsine ;

    public EcranInventaireUsine(GamePanel gamePanel, Joueur joueur) {
        super(gamePanel, joueur);
    }

    @Override
    public void initInventory(Machine machine){
        this.usine= (Machine.Recolteuse) machine ;
        this.invUsine = usine.getInventory() ;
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

        // Récupérer les ressources produites par l'usine
        // Ressource[] inventory = ((Machine.Usine) machine).getInventory();
        // for (Ressource ressource : inventory) {
        //     if (ressource != null) {
        //         JButton ressourceButton = new JButton(ressource.getNom() + " (x" + ressource.getQuantite() + ")");
        //         ressourceButton.addActionListener(e -> {
        //             // Transférer la ressource de l'usine au joueur
        //             joueur.addRessource(ressource);
        //             ((Machine.Usine) machine).removeFromInventory(ressource);
        //             updateInventoryDisplay(); // Mettre à jour l'affichage de l'inventaire
        //         });
        //         inventoryPanel.add(ressourceButton); // Ajouter le bouton au panneau d'inventaire
        //     }
        // }

        // add(inventoryPanel, BorderLayout.CENTER); // Ajouter le panneau d'inventaire au centre

        // Bouton de sortie
        JButton exitButton = new JButton("Fermer");
        exitButton.addActionListener(e -> dispose()); // Fermer la fenêtre de dialogue
        add(exitButton, BorderLayout.SOUTH); // Ajouter le bouton de sortie en bas

        setSize(600, 400); // Définir une taille plus grande pour la fenêtre
        setLocationRelativeTo(gamePanel); // Centrer la fenêtre par rapport au panneau de jeu
        setVisible(true); // Afficher la fenêtre de dialogue
    }

    private void updateInventoryDisplay() {
        removeAll(); // Effacer les composants précédents
        initialiserUI(); // Réinitialiser l'interface utilisateur pour rafraîchir l'affichage
        revalidate(); // Rafraîchir la disposition
        repaint(); // Redessiner le panneau
    }

}
