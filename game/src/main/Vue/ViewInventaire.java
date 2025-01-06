package main.Vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import main.GamePanel;
import main.Modele.*;



public interface ViewInventaire {

    public static class InvMachine implements ViewInventaire{
        private Machine[] machines ;
        private ViewMachine viewMachine ;
        private Joueur j ;
        private GamePanel gamePanel ;

        public InvMachine(GamePanel gamePanel){
            this.gamePanel = gamePanel ;
            this.j = gamePanel.getJoueur() ;
            j.addInventaire(new JamFactory(j));
            j.addInventaire(new CocktailMaker(j));
            j.addInventaire(new DropCollector(j));
            j.addInventaire(new FruitMixer(j));
            j.addInventaire(new FruitPicker(j));
            this.machines = j.getInvMachines() ;
            this.viewMachine = new ViewMachine() ;
        }

        public void draw(MenuAction menuAction) {
            for (int i = 0; i < machines.length; i++) {
                if (machines[i]!=null) {
                    Machine temp = machines[i] ;
                    JButton image = new JButton(){
                        @Override
                        protected void paintComponent(Graphics g){
                            super.paintComponent(g);
                            viewMachine.draw(g, temp, this);
                        }
                    } ;
                    // TODO : TOOLTIP SWING
                    image.setToolTipText("les infos de la machine");
                    image.addActionListener(e->{
                        if (gamePanel.addMachinetoMap(temp)) {
                            j.rmMachine(temp) ;
                            menuAction.exitAction();
                        } else {
                            Graphics g = menuAction.getGraphics() ;
                            String texte = "Impossible d'ajouter la machine ici";
                            Font nouvellePolice = new Font("Arial", Font.PLAIN, 30); 
                            g.setFont(nouvellePolice);
                            // Pour centrer le texte
                            FontMetrics fontMetrics = g.getFontMetrics(); 
                            g.setColor(Color.WHITE);
                            g.drawString(texte, (menuAction.getWidth() - fontMetrics.stringWidth(texte)) / 2, menuAction.getHeight()-250);
                        }   
                    });
                    image.setPreferredSize(new Dimension(150, 150));
                    image.setOpaque(false);            
                    image.setContentAreaFilled(false);      

                    menuAction.add(image);
                }
            }
        }

    }

    public static class InvRessource extends JPanel implements ViewInventaire{

        private Ressource[] ressources ;
        private ViewRessource viewRessource ;
        private GamePanel gamePanel ;
        
        public InvRessource(GamePanel gamePanel){
            this.gamePanel = gamePanel ;
            this.ressources = gamePanel.getJoueur().getInvRessources() ;
            this.viewRessource = new ViewRessource() ;
            setOpaque(false);
            gamePanel.getJoueur().addRessourceDeBase(new Pomme("pomme",2,1)) ;
            gamePanel.getJoueur().addRessourceDeBase(new Pomme("pomme",2,1)) ;
            gamePanel.getJoueur().addRessourceDeBase(new Banane("banane", 2, 1)) ;
            gamePanel.getJoueur().addRessourceDeBase(new Pasteque("pasteque",2,1)) ;

            JPanel titlePanel = new JPanel();
            titlePanel.setOpaque(false);

            JLabel titre = new JLabel("Inventaire : ", SwingConstants.CENTER);
           
            titre.setFont(new Font("Arial", Font.BOLD, 24));
            titre.setBorder(new javax.swing.border.EmptyBorder(10, 0, 10, 0));
            titlePanel.add(titre, BorderLayout.CENTER);
            add(titlePanel);
            add(titre);

            for (Ressource ressource : ressources) {
                if (ressource != null) {
                    
                    JPanel imagePanel = createImagePanel(ressource);
                    add(imagePanel); 
                } 
            }

            updateInventory();
        }

        public void updateInventory() {
            removeAll();
    
            // Ajouter le titre à nouveau
            JPanel titlePanel = new JPanel(new BorderLayout());
            titlePanel.setOpaque(false);
            JLabel titre = new JLabel("Inventaire :", SwingConstants.CENTER);
            titre.setFont(new Font("Arial", Font.BOLD, 24));
            titre.setBorder(new javax.swing.border.EmptyBorder(10, 0, 10, 0));
            titlePanel.add(titre, BorderLayout.CENTER);
            add(titlePanel);
    
            // Recharger les ressources
            this.ressources = gamePanel.getJoueur().getInvRessources();
            for (Ressource ressource : ressources) {
                if (ressource != null) {
                    JPanel imagePanel = createImagePanel(ressource);
                    add(imagePanel);
                }
            }
    
            revalidate();
            repaint();
        }

        private JPanel createImagePanel(Ressource ressource) {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setPreferredSize(new Dimension(50, 50));

            JPanel imagePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    viewRessource.drawRessources(g, ressource, this);
                }
            };
            imagePanel.setOpaque(false);
            imagePanel.setPreferredSize(new Dimension(50, 50));

            JLabel quantityLabel = new JLabel("x" + ressource.getQuantite(), SwingConstants.CENTER);

            panel.add(imagePanel, BorderLayout.CENTER);
            panel.add(quantityLabel, BorderLayout.SOUTH);

            return panel;
        }



        
    }
    
} 