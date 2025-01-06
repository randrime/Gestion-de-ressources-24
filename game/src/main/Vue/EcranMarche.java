package main.Vue;

import java.awt.*;
import java.util.List;
import java.util.Random;
import javax.swing.*;
import main.GamePanel;
import main.Modele.*;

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

    //-------------------------------------------------------- SECTION VENTE -------------------------------------------------------
    
    private void updateVenteSection() {
        ventePanel.removeAll(); // Vider le panneau avant de le mettre à jour
        Ressource[] inventaire = gamePanel.getJoueur().getInvRessources(); // Récupérer l'inventaire des ressources
    
        for (Ressource ressource : inventaire) {
            if (ressource != null && ressource.getQuantite() > 0) {
                JPanel ressourcePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                JLabel ressourceLabel = new JLabel(ressource.getNom() + " - Quantité: " + ressource.getQuantite() + " - Prix: " + ressource.getPrix() + " euros");
                JButton vendreButton = new JButton("Vendre");
    
                vendreButton.addActionListener(e -> {
                    String input = JOptionPane.showInputDialog("Combien voulez-vous vendre de " + ressource.getNom() + "?");
                    if (input != null && !input.isEmpty()) {
                        try {
                            int quantiteAVendre = Integer.parseInt(input);
                            if (quantiteAVendre > 0 && quantiteAVendre <= ressource.getQuantite()) {
                                int totalPrix = quantiteAVendre * ressource.getPrix();
                                gamePanel.getJoueur().setArgent(gamePanel.getJoueur().getArgent() + totalPrix);
                                ressource.setQuantite(ressource.getQuantite() - quantiteAVendre);
                                if (ressource.getQuantite() == 0) {
                                    gamePanel.getJoueur().rmRessource(ressource);
                                }
                                updateArgent(); // Mettre à jour l'argent du joueur
                                updateVenteSection();  // Mettre à jour l'affichage de la section vente
                                updateInventaireJoueur(); // Mettre à jour l'affichage de l'inventaire du joueur
                                JOptionPane.showMessageDialog(this, quantiteAVendre + " " + ressource.getNom() + "(s) vendu(s) pour " + totalPrix + " euros!", "Vente réussie", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(this, "Quantité invalide!", "Erreur", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(this, "Veuillez entrer un nombre valide!", "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                });
    
                ressourcePanel.add(ressourceLabel);
                ressourcePanel.add(vendreButton);
                ventePanel.add(ressourcePanel);
            }
        }
        ventePanel.revalidate();
        ventePanel.repaint();
    }
    

    // -------------------------------------------------- SECTION ACHAT --------------------------------------------------------------
    
    private void updateAchatSection() {
        achatPanel.removeAll(); // Vider le panneau avant de le mettre à jour
    
        // Ajout des ressources à acheter
        List<RessourceDeBase> ressourcesDisponibles = gamePanel.getCarte().getRessourcesDeBase();
    for (RessourceDeBase ressource : ressourcesDisponibles) {
        JPanel achatPanelItem = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel achatLabel = new JLabel(ressource.getNom() + " - Prix: " + ressource.getPrix() + " euros");
        JButton acheterButton = new JButton("Acheter");

        acheterButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Combien voulez-vous acheter de " + ressource.getNom() + "?");
            if (input != null && !input.isEmpty()) {
                try {
                    int quantiteAAcheter = Integer.parseInt(input);
                    int coutTotal = quantiteAAcheter * ressource.getPrix();
                    if (quantiteAAcheter > 0 && gamePanel.getJoueur().getArgent() >= coutTotal) {
                        gamePanel.getJoueur().setArgent(gamePanel.getJoueur().getArgent() - coutTotal);
                        for (int i = 0; i < quantiteAAcheter; i++) {
                            gamePanel.getJoueur().addRessourceDeBase(ressource);
                        }
                        updateArgent(); // Mettre à jour l'argent du joueur
                        updateVenteSection();  // Mettre à jour l'affichage de la section vente
                        updateInventaireJoueur(); // Mettre à jour l'affichage de l'inventaire du joueur
                        JOptionPane.showMessageDialog(this, quantiteAAcheter + " " + ressource.getNom() + "(s) acheté(s) avec succès!", "Achat réussi", JOptionPane.INFORMATION_MESSAGE);
                    } else if (quantiteAAcheter <= 0) {
                        JOptionPane.showMessageDialog(this, "Quantité invalide!", "Erreur", JOptionPane.ERROR_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "Pas assez d'argent!", "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Veuillez entrer un nombre valide!", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        achatPanelItem.add(achatLabel);
        achatPanelItem.add(acheterButton);
        achatPanel.add(achatPanelItem);
         }
    
        // Ajout des machines à acheter
        String[] machineTypes = {"JamFactory", "CocktailMaker", "DropCollector", "FruitMixer", "FruitPicker"};
        for (String machineType : machineTypes) {
            JPanel machinePanelItem = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JLabel machineLabel = new JLabel(machineType + " - Prix: 1000 euros");
            JButton acheterMachineButton = new JButton("Acheter");
    
            acheterMachineButton.addActionListener(e -> {
                int argentActuel = gamePanel.getJoueur().getArgent();
                //System.out.print(argentActuel);
                if (argentActuel >= 1000) {
                    Machine nouvelleMachine = creerMachine(machineType, gamePanel.getJoueur());
                   // System.out.print(argentActuel);
                    if (nouvelleMachine != null) {
                        gamePanel.getJoueur().setArgent(gamePanel.getJoueur().getArgent() - 1000);
                        gamePanel.getJoueur().addMachine(nouvelleMachine);
                        updateArgent();
                        //System.out.print(argentActuel);
                        JOptionPane.showMessageDialog(this, "Machine achetée avec succès!", "Achat réussi", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Pas assez d'argent!", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            });
    
            machinePanelItem.add(machineLabel);
            machinePanelItem.add(acheterMachineButton);
            achatPanel.add(machinePanelItem);
        }
    
        achatPanel.revalidate();
        achatPanel.repaint();
    }

    // Fonction auxiliaire pour mettre à jour l'affichage de l'inventaire dans l'EcranInvRessourceCraft
    private void updateInventaireJoueur() {
        if (gamePanel.getEcranInvCraft()!= null) {
            gamePanel.getEcranInvCraft().getInvRessource().updateInventory();
        }
    }
    

    private Machine creerMachine(String type, Joueur joueur) {
        Machine machine = null;
        switch (type) {
            case "JamFactory":
                machine = new JamFactory(joueur);
                break;
            case "CocktailMaker":
                machine = new CocktailMaker(joueur);
                break;
            case "DropCollector":
                machine = new DropCollector(joueur);
                break;
            case "FruitMixer":
                machine = new FruitMixer(joueur);
                break;
            case "FruitPicker":
                machine = new FruitPicker(joueur);
                break;
        }
        if (machine != null) {
            // Ajouter des configurations aléatoires
            Random rand = new Random();
            int nbConfigs = rand.nextInt(3) + 1; // 1 à 3 configurations
            for (int i = 0; i < nbConfigs; i++) {
                Machine.ConfigMachine config = Machine.getRandomConfig();
                machine.configuration[i] = config;
            }
        }
        return machine;
    }
    
    public void updateArgent() {
        int argentActuel = gamePanel.getJoueur().getArgent();
        argentLabel.setText("Argent: " + argentActuel + " euros");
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
