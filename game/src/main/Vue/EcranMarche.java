package main.Vue;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.List;
import java.util.Map;

import main.Modele.*;
import main.GamePanel;

public class EcranMarche extends Ecran {
    private GamePanel gamePanel;
    private JLabel argentLabel; //pour afficher l'argent
    private JPanel ventePanel; //pour la section Vente
    private JPanel achatPanel; //pour la section Achat

    public EcranMarche(GamePanel gamePanel) {
        this.gamePanel = gamePanel; 
        setLayout(new BorderLayout()); 
        setPreferredSize(new Dimension(1000, 600)); // Taille de l'écran

        // Panneau pour afficher l'argent
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)); // à gauche
        argentLabel = new JLabel("Argent: " + gamePanel.getJoueur().getArgent() + " euros", SwingConstants.LEFT);
        infoPanel.add(argentLabel); // Ajouter le label d'argent au panneau d'information
        add(infoPanel, BorderLayout.NORTH);//en haut 

        // Panneau principal pour les sections Vente et Achat
        JPanel mainPanel = new JPanel(new GridLayout(1, 2)); //pour afficher les deux sections côte à côte
        
        // Panneau pour la section Vente
        ventePanel = new JPanel(new GridLayout(0, 1)); // pour les ressources à vendre
        updateVenteSection(); // Mis à jour la section Vente
        JScrollPane venteScrollPane = new JScrollPane(ventePanel);
        mainPanel.add(venteScrollPane); //pour permettre le défilement

        // Panneau pour la section Achat
        achatPanel = new JPanel(new GridLayout(0, 1)); //pour les ressources à acheter
        updateAchatSection(); // Mis à jour la section Achat
        JScrollPane achatScrollPane = new JScrollPane(achatPanel);
        mainPanel.add(achatScrollPane); // pour permettre le défilement

        add(mainPanel, BorderLayout.CENTER); // Ajouter le panneau principal au centre

        // Bouton pour fermer l'écran
        add(exitButton,BorderLayout.SOUTH) ;
        // JButton fermer = new JButton("Fermer"); 
        // fermer.addActionListener(e -> gamePanel.fermerEcranMarche()); 
        // add(fermer, BorderLayout.SOUTH); // Ajouter le bouton de fermeture en bas
    }

    private void updateVenteSection() {
        ventePanel.removeAll(); // Vider le panneau avant de le mettre à jour
        Ressource[][] inventaire = gamePanel.getJoueur().getInvRessources(); // Récupérer l'inventaire des ressources
    
        for (int i = 0; i < inventaire.length; i++) {
            for (int j = 0; j < inventaire[i].length; j++) {
                Ressource ressource = inventaire[i][j];
                if (ressource != null) {
                    JPanel ressourcePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                    JLabel ressourceLabel = new JLabel(ressource.getNom() + " - Quantité: " + ressource.getQuantite() + " - Prix: " + ressource.getPrix() + " euros");
                    JButton vendreButton = new JButton("Vendre");
    
                    vendreButton.addActionListener(e -> {
                        int quantiteASoldre = Integer.parseInt(JOptionPane.showInputDialog("Combien voulez-vous vendre de " + ressource.getNom() + "?"));
                        if (quantiteASoldre > 0 && quantiteASoldre <= ressource.getQuantite()) {
                            int totalPrix = quantiteASoldre * ressource.getPrix();
                            gamePanel.getJoueur().setArgent(gamePanel.getJoueur().getArgent() + totalPrix);
                            ressource.setQuantite(ressource.getQuantite() - quantiteASoldre);
                            updateArgent(); 
                            updateVenteSection(); 
                        } else {
                            JOptionPane.showMessageDialog(this, "Quantité invalide!", "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
                    });
    
                    ressourcePanel.add(ressourceLabel);
                    ressourcePanel.add(vendreButton);
                    ventePanel.add(ressourcePanel); 
                }
            }
        }
        ventePanel.revalidate(); 
        ventePanel.repaint(); 
    }
    
    private void updateAchatSection() {
        achatPanel.removeAll(); // Vider le panneau avant de le mettre à jour
    
        // Récupérer les ressources de base depuis la carte
        List<Ressource> ressourcesDisponibles = gamePanel.getCarte().getRessourcesDeBase();
    
        // Créer une map pour regrouper les ressources par nom
        Map<String, Ressource> ressourcesRegroupees = new HashMap<>();
    
        Random rand = new Random();
    
        for (Ressource ressource : ressourcesDisponibles) {
            // Générer une quantité aléatoire entre 1 et 10 (ou toute autre plage que vous souhaitez)
            int quantiteAleatoire = rand.nextInt(10) + 1; // Quantité entre 1 et 10
    
            // Vérifier si la ressource est déjà dans la map
            if (ressourcesRegroupees.containsKey(ressource.getNom())) {
                // Si elle existe, ajouter à la quantité
                Ressource existante = ressourcesRegroupees.get(ressource.getNom());
                existante.setQuantite(existante.getQuantite() + quantiteAleatoire);
            } else {
                // Sinon, ajouter la nouvelle ressource avec la quantité aléatoire
                ressourcesRegroupees.put(ressource.getNom(), new Fraise(ressource.getNom(), quantiteAleatoire, ressource.getPrix()));
                // Remplacez "Fraise" par le type approprié selon votre logique.
            }
        }
    
        // Afficher les ressources regroupées
        for (Ressource ressource : ressourcesRegroupees.values()) {
            JPanel achatPanelItem = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JLabel achatLabel = new JLabel(ressource.getNom() + " - Quantité: " + ressource.getQuantite() + " - Prix: " + ressource.getPrix() + " euros");
            JButton acheterButton = new JButton("Acheter");
    
            acheterButton.addActionListener(e -> {
                if (gamePanel.getJoueur().getArgent() >= ressource.getPrix()) {
                    gamePanel.getJoueur().setArgent(gamePanel.getJoueur().getArgent() - ressource.getPrix());
                    gamePanel.getJoueur().addInventaire(ressource); 
                    updateArgent(); 
                    updateAchatSection(); 
                } else {
                    JOptionPane.showMessageDialog(this, "Pas assez d'argent!", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            });
    
            achatPanelItem.add(achatLabel);
            achatPanelItem.add(acheterButton);
            achatPanel.add(achatPanelItem); 
        }
    
        achatPanel.revalidate(); 
        achatPanel.repaint(); 
    }
    

    
    public void updateArgent() {
        argentLabel.setText("Argent: " + gamePanel.getJoueur().getArgent() + " euros");
    }

    @Override
    protected String getText() {
        return "Fermer";
    }

    @Override
    protected void exitAction() {
        gamePanel.fermerEcranMarche() ;
    }
}
