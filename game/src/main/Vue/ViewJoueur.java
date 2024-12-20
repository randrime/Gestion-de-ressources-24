package main.Vue;

import javax.swing.*;
import java.awt.*;

public class ViewJoueur extends JPanel {
    private int joueurX = 0; 
    private int joueurY = 0; 
    private int cellSize;
    
    public void setPosition(int x, int y) {
        this.joueurX = x;
        this.joueurY = y;
        repaint();
    }

    public void setCellSize(int size){
        this.cellSize = size ; 
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLACK);
        g2.fillRect(joueurX * cellSize, joueurY * cellSize, cellSize, cellSize);
    }

    public int getJoueurX(){return this.joueurX;}; 
    public int getJoueurY(){return this.joueurY;}

    
}
