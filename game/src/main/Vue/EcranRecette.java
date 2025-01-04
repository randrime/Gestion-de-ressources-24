package main.Vue;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import main.Modele.Joueur;
import main.Modele.Recette;
import main.Modele.RecetteRessource;
import main.Modele.Ressource;
import main.Vue.ViewInventaire.InvRessource;

public class EcranRecette extends JPanel{
    private Recette recetteCraft ;
    private ViewRessource viewRessource ;
    private Joueur joueur ;
    private InvRessource invRessource ;

    public EcranRecette(Recette recetteCraft, Joueur joueur, InvRessource invRessource){
        this.invRessource = invRessource ;
        this.joueur = joueur ;
        this.recetteCraft = recetteCraft ;
        this.viewRessource = new ViewRessource() ;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
        JLabel titre = new JLabel("Recettes");
        titre.setFont(new Font("Arial", Font.BOLD, 24));
        titre.setBorder(new javax.swing.border.EmptyBorder(10, 0, 10, 0));        
        add(titre);
        initRecette();
    }

   public void initRecette() {
        for (String key : recetteCraft.getRecetteKeys()) {
            String[] ressources = key.split("\\+");
            Ressource recette = (Ressource) recetteCraft.getRecetteMenu(ressources[0], ressources[1]);

            if (recette != null) {
                JPanel recettePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                recettePanel.setOpaque(false);

                // Image de la ressource 1
                JPanel ressource1Image = new JPanel(){
                    @Override
                    protected void paintComponent(Graphics g){
                        super.paintComponent(g);
                        viewRessource.drawRessources(g, ressources[0], this);
                    }
                } ;
                ressource1Image.setPreferredSize(new java.awt.Dimension(50, 50));
                recettePanel.add(ressource1Image);

                recettePanel.add(new JLabel("+"));

                // Image de la ressource 2
                JPanel ressource2Image = new JPanel(){
                    @Override
                    protected void paintComponent(Graphics g){
                        super.paintComponent(g);
                        viewRessource.drawRessources(g, ressources[1], this);
                    }
                } ;
                ressource2Image.setPreferredSize(new java.awt.Dimension(50, 50));
                recettePanel.add(ressource2Image);

                recettePanel.add(new JLabel("="));

                JPanel craftImage = new JPanel(){
                    @Override
                    protected void paintComponent(Graphics g){
                        super.paintComponent(g);
                        viewRessource.drawRessources(g, recette, this);
                    }
                } ;
                craftImage.setPreferredSize(new java.awt.Dimension(50, 50));
                craftImage.setOpaque(false);
                recettePanel.add(craftImage);
                
                JButton creerButton = new JButton("Créer");
                creerButton.addActionListener(e -> {
                    if (joueur.isCraftingPossible((RecetteRessource) recette)) {
                        joueur.addRessource(recette);
                        invRessource.updateInventory();
                    } 
                });
                recettePanel.add(creerButton);
                
                add(recettePanel); 
            }
        }
        revalidate();
        repaint();
    }
  
    
}
