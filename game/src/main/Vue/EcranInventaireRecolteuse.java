package main.Vue;

import javax.swing.JButton;

import main.GamePanel;
import main.Modele.Joueur;
import main.Modele.Machine;
import main.Modele.Ressource;

public class EcranInventaireRecolteuse extends EcranInventaireMachine {
    public EcranInventaireRecolteuse(GamePanel gamePanel, Machine.Recolteuse recolteuse, Joueur joueur) {
        super(gamePanel, recolteuse, joueur);

        // Afficher l'inventaire de la récolteuse
        Ressource[] inventory = recolteuse.getInventory();
        for (Ressource ressource : inventory) {
            if (ressource != null) {
                // Créer un bouton pour chaque ressource
                JButton ressourceButton = new JButton(ressource.getNom());
                ressourceButton.addActionListener(e -> {
                    // Transférer la ressource de la machine au joueur
                    joueur.addRessource(ressource);
                    recolteuse.removeFromInventory(ressource);
                    updateInventoryDisplay();
                });
                add(ressourceButton);
            }
        }
    }

    private void updateInventoryDisplay() {
        removeAll();
        
        Ressource[] inventory = ((Machine.Recolteuse) machine).getInventory();
        for (Ressource ressource : inventory) {
            if (ressource != null) {
                JButton ressourceButton = new JButton(ressource.getNom() + " x" + ressource.getQuantite());
                ressourceButton.addActionListener(e -> {
                    joueur.addRessource(ressource);
                    ((Machine.Recolteuse) machine).removeFromInventory(ressource);
                    updateInventoryDisplay();
                });
                add(ressourceButton);
            }
        }
        
        revalidate();
        repaint();
    }
    
}
