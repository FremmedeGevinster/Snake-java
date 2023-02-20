import java.awt.event.*;

public class KeyboardInputs implements KeyListener {

    private GUI gui;

    public KeyboardInputs(GUI g) {
        this.gui = g;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyChar()) {
            case KeyEvent.VK_W:
            gui.direction = 'U';
            break;
            case KeyEvent.VK_A:
            gui.direction = 'L';
            break;
            case KeyEvent.VK_S:
            gui.direction = 'D';
            break;
            case KeyEvent.VK_D:
            gui.direction = 'R';
            break;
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
