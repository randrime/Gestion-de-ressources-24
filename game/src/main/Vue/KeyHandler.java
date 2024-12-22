package main.Vue ; 

import java.awt.event.*;



public class KeyHandler implements KeyListener{
     public boolean upPressed, downPressed, leftPressed, rightPressed ; 

    @Override
    public void keyTyped(KeyEvent e){}

    @Override
    public void keyPressed(KeyEvent e){ // Lorsque la touche est pressée
        int code = e.getKeyCode(); 
        if (code == KeyEvent.VK_W){ //Touche W du clavier
            this.upPressed = true ; 
        }
        if (code == KeyEvent.VK_S){ //Touche S du clavier
            this.downPressed = true ; 
        }
        if (code == KeyEvent.VK_A){ //Touche A du clavier
            this.leftPressed = true ; 
        }
        if (code == KeyEvent.VK_D){ //Touche D du clavier
            this.rightPressed = true ; 
        }
    }

    @Override
    public void keyReleased(KeyEvent e){ // Lorsque la touche est "lachée"
        int code = e.getKeyCode(); 
        if (code == KeyEvent.VK_W){ //Touche W du clavier
            this.upPressed = false ; 
        }
        if (code == KeyEvent.VK_S){ //Touche S du clavier
            this.downPressed = false ; 
        }
        if (code == KeyEvent.VK_A){ //Touche A du clavier
            this.leftPressed = false ; 
        }
        if (code == KeyEvent.VK_D){ //Touche D du clavier
            this.rightPressed = false ; 
    }
}

}