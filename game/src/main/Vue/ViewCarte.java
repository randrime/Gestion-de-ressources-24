package main.Vue;

import main.GamePanel;
import main.Modele.Carte;
import main.Modele.CaseMarche;
import main.Modele.CaseRessource;
import main.Modele.Machine;

import java.awt.*;

public class ViewCarte {

    // Pour afficher la carte qu'on souhaite
    private Carte carte;
    // Pour voir les ressources de la carte
    private ViewRessource viewRessource ;
    // Pour afficher les machines sur la carte
    private ViewMachine viewMachine ;

    // Pour avoir la case qu'on a sélectionné (en cours)
    private int iCase ;
    private int jCase ;

    public ViewCarte(Carte carte) {
        this.carte = carte;
        this.viewRessource = new ViewRessource();
        this.viewMachine = new ViewMachine() ;
    }

    //DESSINER LA CARTE : 
    public void draw(Graphics g, int cellSize, int xCurrentCell, int yCurrentCell, int startX, int startY, GamePanel gp) {
        //pour chaque case du tableau, on affiche un carré de couleur de taille cellSize
        for (int i = 0; i < carte.getLargeur(); i++) {
            for (int j = 0; j < carte.getLongueur(); j++) {
                int x = startX + j * cellSize;
                int y = startY + i * cellSize;

                //DESSINER LE MARCHÉ
                if (carte.getCases()[i][j] instanceof CaseMarche) {
                    g.setColor(Color.BLUE); // Couleur spécifique pour le marché
                }else if(carte.getCases()[i][j] instanceof CaseRessource){
                    CaseRessource caseRessource = (CaseRessource) carte.getCases()[i][j];
                    String nomRessource = caseRessource.getRessource().getNom();
                    g.setColor(viewRessource.getColorForResource(nomRessource)); // Colorer la case selon la ressource
                }else if (carte.getCases()[i][j].getType() == 1) {
                    g.setColor(new Color(119, 221, 119));
                } else {
                    g.setColor(new Color(210, 180, 140));
      
                }
                g.fillRect(x, y, cellSize, cellSize);
                g.setColor(new Color(200, 238, 144));
                g.drawRect(x, y, cellSize, cellSize);
                // à chaque case on vérifie si c'est celle qu'on a séléctionné
                drawSelect(g, x, y, cellSize, xCurrentCell, yCurrentCell, gp);
            }
        }
        //dessiner les ressources
        viewRessource.drawRessources(g, carte, cellSize, startX, startY);
        //dessiner les machines
        viewMachine.drawMachine(g,carte,cellSize,startX,startY);
    }

    //DESSINER LA CASE SELECTIONNEE :
    private void drawSelect(Graphics g, int x, int y, int cellSize, int xCurrentCell, int yCurrentCell, GamePanel gp) {
        // Si on est hors de la map
        if (xCurrentCell == -1 || yCurrentCell == -1) {
            return;
        }
        // Pour pouvoir faire mes traits de la séléction plus épais 
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(2));
        // si on est dans la cellule qu'on a select
        if (xCurrentCell > x && xCurrentCell < x + cellSize && yCurrentCell > y && yCurrentCell < y + cellSize) {
            //pour avoir les coordonnées de la carte qu'on a séléctionné (pour ajouter une machine)
            this.iCase = y/cellSize ;
            this.jCase = x/cellSize ;
            //System.out.println(iCase);System.out.println(jCase);
            //pour afficher l'inventaire de la machine dans la navBar
            g.setColor(Color.RED);
            g.drawRect(x, y, cellSize, cellSize);
        }
        // Parce que dans la fonction drawCarte(g) le drawRect repasse par dessus le trait rouge créé précédemment

        // (théoriquement on pourrait laisser les deux prochains if vide pour dire qu'on fait rien
        // lorsqu'on est dans ces cellules mais vu que je veux des traits + épais quand on select)

        // on regarde la cellule à droite de celle actuelle
        if (xCurrentCell + cellSize > x && xCurrentCell + cellSize < x + cellSize && yCurrentCell > y && yCurrentCell < y + cellSize) {
            // on colorie la ligne gauche 
            g.setColor(Color.RED);
            g.drawLine(x, y, x, y + cellSize);
        }
        // on regarde la cellule en bas de celle actuelle
        if (yCurrentCell + cellSize > y && yCurrentCell + cellSize < y + cellSize && xCurrentCell > x && xCurrentCell < x + cellSize) {
            // on colorie la ligne haute 
            g.setColor(Color.RED);
            g.drawLine(x, y, x + cellSize, y);
        }
        
        // TODO : affichage de traits rouges en trop quand on est à l'extérieur de la map
        g2d.setStroke(new BasicStroke(1));
    }

    public Carte getCarte() {
        return this.carte ;
    }

    public void addMachine(Machine m){
        this.carte.getCases()[iCase][jCase].setTypeCase(m) ;
        // TODO : vérifier si on peut ajouter la machine
        // System.out.println(this.carte.getCases()[iCase][jCase].getTypeCase());
    }

    public int getICase(){return iCase;}
    public int getJCase(){return jCase;}
}