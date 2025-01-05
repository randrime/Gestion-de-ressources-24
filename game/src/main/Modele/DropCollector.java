package main.Modele;

public class DropCollector extends Machine.Recolteuse {
    private static final int CAPACITE_MAX = 50; // Capacité maximale de l'inventaire
    private Ressource[] inventaire;
    private int quantiteActuelle;

    public DropCollector(Joueur joueur) {
        super(joueur);
        this.inventaire = new Ressource[CAPACITE_MAX];
        this.quantiteActuelle = 0;
    }

    @Override
    public boolean isInventoryFull() {
        // Vérifie si la quantité actuelle dans l'inventaire a atteint la capacité maximale
        return quantiteActuelle >= CAPACITE_MAX;
    }

    @Override
    public void addToInventory(Ressource ressource) {
        if (!isInventoryFull()) {
            // Cherche une place libre dans l'inventaire ou une ressource du même type
            for (int i = 0; i < CAPACITE_MAX; i++) {
                if (inventaire[i] == null) {
                    // Place libre trouvée, on ajoute la nouvelle ressource
                    inventaire[i] = ressource;
                    quantiteActuelle++;
                    break;
                } else if (inventaire[i].getNom().equals(ressource.getNom())) {
                    // Ressource du même type trouvée, on augmente sa quantité
                    inventaire[i].setQuantite(inventaire[i].getQuantite() + ressource.getQuantite());
                    break;
                }
            }
        }
    }
}
