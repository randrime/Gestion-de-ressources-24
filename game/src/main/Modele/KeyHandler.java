package main.Modele ; 

import java.awt.event.*;



public class KeyHandler implements KeyListener{
    public boolean upPressed, downPressed, leftPressed, rightPressed ; 
    public boolean ePressed;

    @Override
    public void keyTyped(KeyEvent e){}

    @Override
    public void keyPressed(KeyEvent e){ // Lorsque la touche est pressée
        int code = e.getKeyCode(); 
        if (code == KeyEvent.VK_UP){ //Touche UP du clavier
            this.upPressed = true ; 
        }
        if (code == KeyEvent.VK_DOWN){ //Touche DOWN du clavier
            this.downPressed = true ; 
        }
        if (code == KeyEvent.VK_LEFT){ //Touche LEFT du clavier
            this.leftPressed = true ; 
        }
        if (code == KeyEvent.VK_RIGHT){ //Touche RIGHT du clavier
            this.rightPressed = true ; 
        }
        if (code == KeyEvent.VK_E) {
            this.ePressed = true;
        }
        
    }

    @Override
    public void keyReleased(KeyEvent e){ // Lorsque la touche est "lachée"
        int code = e.getKeyCode(); 
        if (code == KeyEvent.VK_UP){ //Touche UP du clavier
            this.upPressed = false ; 
        }
        if (code == KeyEvent.VK_RIGHT){ //Touche DOWN du clavier
            this.downPressed = false ; 
        }
        if (code == KeyEvent.VK_LEFT){ //Touche LEFT du clavier
            this.leftPressed = false ; 
        }
        if (code == KeyEvent.VK_RIGHT){ //Touche RIGHT du clavier
            this.rightPressed = false ; 
        }
        if (code == KeyEvent.VK_E) {
            this.ePressed = false;
        }
    }

}