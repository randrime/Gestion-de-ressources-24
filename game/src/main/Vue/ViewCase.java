package main.Vue;

import java.awt.*;
import javax.swing.*;
import main.Modele.Case;

public class ViewCase extends Case{
    //Jpanel qui contient la couleur (et dans le futur les images avec les ressources, machine etc...)
    private JPanel cellule ;

    public ViewCase(int type){
        super(type) ;
        this.cellule = new JPanel() ;
        if (this.typeCase==1) {
            cellule.setBorder(BorderFactory.createLineBorder(new Color(144, 238, 144)));
            cellule.setBackground(new Color(119, 221, 119));
        } else {
            cellule.setBackground(Color.red);
        }
    }

    public JPanel getCell(){ return this.cellule ; }
}
