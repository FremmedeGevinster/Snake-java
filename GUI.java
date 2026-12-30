import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

public class GUI implements ActionListener {

    Model model;

    volatile boolean restartRequested = false;

    static final int SIZE = Model.SIZE;       // Tiles per side
    static final int TILE_SIZE = Model.TILE_SIZE;  // Pixels per tile

    // What a tile can contain:
    static final char EMPTY = ' ';
    static final char SNAKE = '+';
    static final char APPLE = '$';

    // Colors:
    static final Color TILE_COLOR = Color.WHITE;
    static final Color GRID_COLOR = new Color(225, 225, 225);
    static final Color SNAKE_COLOR = new Color(60, 170, 80);
    static final Color APPLE_COLOR = new Color(220, 50, 50);
    static final Color BAR_COLOR = new Color(245, 245, 245);
    static final Color TEXT_COLOR = new Color(50, 50, 50);

    JFrame gameWindow;
    JPanel main, control, world;
    JLabel length;
    JButton exit, start, restart;
    JLabel[][] tiles = new JLabel[SIZE][SIZE];
    char[][] cells = new char[SIZE][SIZE]; // Keeps track of what is on each tile
    char direction = 'R';
    ArrayList<JLabel> snaketiles = new ArrayList<>();
    boolean isRunningGUI = false;

    GUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {System.exit(1);}
        gameWindow = new JFrame("Snake");
        gameWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameWindow.setResizable(false);

        main = new JPanel(new BorderLayout()); // Main panel for putting in the other panels

        // Top bar with start, snake length and exit:
        control = new JPanel(new BorderLayout());
        control.setBackground(BAR_COLOR);
        control.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        length = new JLabel("Length: ", JLabel.CENTER);
        length.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        length.setForeground(TEXT_COLOR);
        start = makeButton("Start", SNAKE_COLOR, Color.WHITE);
        exit = makeButton("Exit", GRID_COLOR, TEXT_COLOR);
        restart = makeButton("Restart", APPLE_COLOR, Color.WHITE);

                JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false); // Shows the bar color behind it
        buttons.add(start);
        buttons.add(restart);

        control.add(buttons, BorderLayout.WEST);
        control.add(length, BorderLayout.CENTER);
        control.add(exit, BorderLayout.EAST);

        // The board. The 1px gaps between tiles show the background as grid lines:
        world = new JPanel(new GridLayout(SIZE, SIZE, 1, 1));
        world.setBackground(GRID_COLOR);
        world.setBorder(BorderFactory.createLineBorder(GRID_COLOR));

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                JLabel newTile = new JLabel("", JLabel.CENTER);
                newTile.setPreferredSize(new Dimension(TILE_SIZE, TILE_SIZE));
                newTile.setOpaque(true);
                newTile.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 26));
                tiles[row][col] = newTile;
                setTile(row, col, EMPTY);
                world.add(newTile);
            }
        }

        // Adds everything to the frame:
        main.add(control, BorderLayout.NORTH);
        main.add(world, BorderLayout.CENTER);
        gameWindow.add(main);
        gameWindow.addKeyListener(new KeyboardInputs(this));
        gameWindow.pack();
        gameWindow.setLocationRelativeTo(null); // Centers the window
        gameWindow.setVisible(true);
        gameWindow.requestFocus();
    }

    private JButton makeButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setBorderPainted(false);
        button.setFocusable(false); // Keeps keyboard focus on the game
        button.setPreferredSize(new Dimension(90, 34));
        button.addActionListener(this);
        return button;
    }

    private void setTile(int row, int col, char type) { // Updates a tile and how it looks:
        cells[row][col] = type;
        tiles[row][col].setBackground(type == SNAKE ? SNAKE_COLOR : TILE_COLOR);
        tiles[row][col].setForeground(APPLE_COLOR);
        tiles[row][col].setText(type == APPLE ? "\u25CF" : ""); // \u25CF is a filled circle
    }

    void updateLength(int len) { // Updates snake-length for score:
        length.setText("Length: " + len);
    }

    void addSnake(int row, int col) { // Adds snake at specific row,col:
        setTile(row, col, SNAKE);
        snaketiles.add(0, tiles[row][col]);
    }

    void removeSnake(int row, int col) { // Removes snake at specific row,col:
        if (isSnake(row, col)) {
            setTile(row, col, EMPTY);
            snaketiles.remove(tiles[row][col]);
        } 
    }

    boolean isSnake(int row, int col) { // Checks if tile is snake
        return cells[row][col] == SNAKE;
    }

    boolean isApple(int row, int col) { // Checks if tile is "apple"
        return cells[row][col] == APPLE;
    }

    boolean collision(int row, int col, char dir) { // Checks collisions:
        // Checks for collision on the edge of the world:
        if (row == SIZE - 1 && dir == 'D' || row == 0 && dir == 'U' || col == 0 && dir == 'L' || col == SIZE - 1 && dir == 'R') {
            return true;
            // Checks for collision on snake-part:
        } else if (dir == 'U') {
            return isSnake(row - 1, col);
        } else if (dir == 'L') {
            return isSnake(row, col - 1);
        } else if (dir == 'D') {
            return isSnake(row + 1, col);
        } else if (dir == 'R') {
            return isSnake(row, col + 1);
        } else {
            return false;
        }
    }

    boolean collisionApple(int row, int col, char dir) { // Checks if collision with apple:
        if (dir == 'U') {
            return isApple(row - 1, col);
        } else if (dir == 'L') {
            return isApple(row, col - 1);
        } else if (dir == 'D') {
            return isApple(row + 1, col);
        } else if (dir == 'R') {
            return isApple(row, col + 1);
        } else {
            return false;
        }
    }

    void addApple(int row, int col) { // Adds apple at specific location:
        setTile(row, col, APPLE);
    }

    void removeApple(int row, int col) { // Removes apple at specific location:
        if (isApple(row, col)) {
            setTile(row, col, EMPTY);
        }
    }

    void resetBoard() { // Removes all apples and all snakes from the game.
            for (int i = 0; i < SIZE; i++) {
            for (int n = 0; n < SIZE; n++) {
                removeApple(i, n);
                removeSnake(i, n);
                }
            }
    }

    @Override
    public void actionPerformed(ActionEvent e) { // Checks the buttons:
        if (e.getSource() == exit) {
            System.exit(0);
        } else if (e.getSource() == start) {
            isRunningGUI = true;
            model.isRunning = true;
            restartRequested = false;
        } else if (e.getSource() == restart) {
            model.isRunning = false;
            resetBoard();
            model.resetGame();
            restartRequested = true;
        }
    }

}