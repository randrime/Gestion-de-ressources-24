package main.Modele;

import javax.swing.SwingUtilities;

public class FruitPicker extends Machine.Recolteuse {
    private static final int CAPACITE_MAX = 15; // Capacité maximale de l'inventaire
    private Ressource[] inventaire;
    private int quantiteActuelle;

    public FruitPicker(Joueur joueur) {
        super(joueur);
        this.inventaire = new Ressource[CAPACITE_MAX];
        this.quantiteActuelle = 0;
    }

    @Override
    public boolean isInventoryFull() {
        // Vérifie si la quantité actuelle dans l'inventaire a atteint la capacité maximale
        return quantiteActuelle >= CAPACITE_MAX;
    }

    // @Override
    // public void addToInventory(Ressource ressource) {
    //     if (!isInventoryFull()) {
    //     for (int i = 0; i < inventory.length; i++) {
    //         if (inventory[i] == null) {
    //             inventory[i] = ressource;
    //             return;
    //         } else if (inventory[i].getNom().toLowerCase().equals(ressource.getNom().toLowerCase())) {
    //             inventory[i].setQuantite(inventory[i].getQuantite() + 1);
    //             return;
    //         }
    //     }
    //     if (ecranInventaire != null) {
    //         SwingUtilities.invokeLater(() -> ecranInventaire.updateInventoryDisplay(inventory));
    //     }
    // }
    // }
}