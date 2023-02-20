import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

public class GUI implements ActionListener {

    JFrame gameWindow;
    JPanel main, control, world, directions;
    JLabel length;
    JButton up, left, down, right, exit, start;
    JLabel[][] tiles = new JLabel[12][12];
    char direction = 'R';
    ArrayList<JLabel> snaketiles = new ArrayList<>();
    boolean isRunningGUI = false;

    GUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {System.exit(1);}
        gameWindow = new JFrame("Snake");
        gameWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameWindow.setPreferredSize(new Dimension(600, 600));

        main = new JPanel(); // main panel for putting in the other panels
        main.setLayout(new BorderLayout());

        control = new JPanel(); // This panel keeps the "options and functions" of the game.
        control.setLayout(new GridLayout(0, 3));
        control.setBounds(0, 0, 600, 100);
        control.setPreferredSize(new Dimension(600, 100));

        world = new JPanel(); // This is the grid of which the game is "seen".
        world.setLayout(new GridLayout(12,12));
        world.setBounds(0, 100, 600, 450);
        world.setPreferredSize(new Dimension(600, 450));

        // Adds all the items to the panels:
        length = new JLabel("Length: ");
        length.setHorizontalAlignment(JLabel.CENTER);
        up = new JButton("UP");
        left = new JButton("LEFT");
        down = new JButton("DOWN");
        right = new JButton("RIGHT");
        exit = new JButton("EXIT");
        start = new JButton("START");

        exit.setFocusable(false);
        up.setFocusable(false);
        left.setFocusable(false);
        down.setFocusable(false);
        right.setFocusable(false);
        start.setFocusable(false);

        exit.addActionListener(this);
        up.addActionListener(this);
        left.addActionListener(this);
        down.addActionListener(this);
        right.addActionListener(this);
        start.addActionListener(this);

        // Adds empty tiles to the "world":
        for (int row = 0; row < 12; row++) {
            for (int col = 0; col < 12; col++) {
                JLabel newTile = new JLabel(" ");
                tiles[row][col] = newTile;
                newTile.setFocusable(false);
                newTile.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                newTile.setOpaque(true);
                newTile.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 22));
                world.add(newTile);
            }
        }


        directions = new JPanel(); // Adds panel with the direction-buttons:
        directions.setLayout(new BorderLayout());
        directions.add(up, BorderLayout.NORTH);
        directions.add(left, BorderLayout.WEST);
        directions.add(down, BorderLayout.SOUTH);
        directions.add(right, BorderLayout.EAST);
        directions.add(start, BorderLayout.CENTER);
        start.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 5));
        
        //Adds the GUI for the control part:
        control.add(length); control.add(directions); control.add(exit);

        gameWindow.addKeyListener(new KeyboardInputs(this));
        gameWindow.requestFocus();

        // Adds everything to the frame:
        gameWindow.add(main); main.add(control, BorderLayout.NORTH); main.add(world, BorderLayout.SOUTH);
        gameWindow.pack(); gameWindow.setVisible(true);
    }

    void updateLength(int len) { // Updates snake-length for score:
        length.setText("Length: " + len);
    }

    void addSnake(int row, int col) { // Adds snake at specific row,col:
        tiles[row][col].setBackground(Color.green);
        tiles[row][col].setText("+");
        tiles[row][col].setHorizontalAlignment(JLabel.CENTER);
        snaketiles.add(0, tiles[row][col]);
    }   

    void removeSnake(int row, int col) { // Removes snake at specific row,col:
        if (tiles[row][col].getText().equals("+")) {
            tiles[row][col].setBackground(null);
            tiles[row][col].setText("");
            snaketiles.remove(tiles[row][col]);
        } else {System.out.println("Nothing to remove!");}
    }

    boolean isSnake(int row, int col) { // Checks if tile is snake
        return tiles[row][col].getText().equals("+");
    }

    boolean isApple(int row, int col) { // Checks if tile is "apple"
        return tiles[row][col].getText().equals("$");
    }

    boolean collision(int row, int col, char dir) { // Checks collisions:
        // Checks for collision on the edge of the world:
        if (row == 11 && dir == 'D' || row == 0 && dir == 'U' || col == 0 && dir == 'L' || col == 11 && dir == 'R') {
            return true;
            // Checks for collision on snake-part:
        } else if (dir == 'U') {
            return tiles[row-1][col].getText().equals("+");
        } else if (dir == 'L') {
            return tiles[row][col-1].getText().equals("+");
        } else if (dir == 'D') {
            return tiles[row+1][col].getText().equals("+");
        } else if (dir == 'R') {
            return tiles[row][col+1].getText().equals("+");
        } else {
            return false;
        }
    }

    boolean collisionApple(int row, int col, char dir) { // Checks if collision with apple:
        if (dir == 'U') {
            return tiles[row-1][col].getText().equals("$");
        } else if (dir == 'L') {
            return tiles[row][col-1].getText().equals("$");
        } else if (dir == 'D') {
            return tiles[row+1][col].getText().equals("$");
        } else if (dir == 'R') {
            return tiles[row][col+1].getText().equals("$");
        } else {
            return false;
        }
    }

    void addApple(int row, int col) { // adds apple at specific location:
    tiles[row][col].setText("$");
    tiles[row][col].setHorizontalAlignment(JLabel.CENTER);
    tiles[row][col].setForeground(Color.RED);
    }

    void removeApple(int row, int col) { // removes apple at specific location:
        tiles[row][col].setForeground(null);
        tiles[row][col].setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) { // Checks all the buttons:
        if (e.getSource() == exit) {
            System.exit(0);
        } else if (e.getSource() == up && direction != 'D') {
            direction = 'U';
        } else if (e.getSource() == left && direction != 'R') {
            direction = 'L';
        } else if (e.getSource() == down && direction != 'U') {
            direction = 'D';
        } else if (e.getSource() == right && direction != 'L') {
            direction = 'R';
        } else if (e.getSource() == start) {
            isRunningGUI = true;
        }

    }

}