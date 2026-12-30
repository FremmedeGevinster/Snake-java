import java.awt.event.*;

public class KeyboardInputs implements KeyListener {

    private GUI gui;

    public KeyboardInputs(GUI g) {
        this.gui = g;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gui.model.isRunning) {
            switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
            gui.direction = 'U';
            break;
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
            gui.direction = 'L';
            break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
            gui.direction = 'D';
            break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
            gui.direction = 'R';
            break;
        }
        }
        
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub
        
    }
    
}
