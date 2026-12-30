import javax.swing.JLabel;
import java.util.ArrayList;

public class Model {

    // Game settings
    int speedMS = 200; //speed of the snake in milliseconds. Default is 200ms.
    int numApples = 5; // Number of apples on the board, default is 5.
    static final int SIZE = 12; // Board size, default is 12 -> 12x12.
    static final int TILE_SIZE = 42; // Pixels per tile. Default is 42 pixels.
    final int startLength = 2; // Snake starting length. If other than 2, add the tiles to snaketiles.
    char direction = 'R'; // Starting direction. Can be changed before clicking start also. Default is Right.
    
    GUI gui;
    int foodEaten = 0;
    boolean isRunning = false;
    Thread running;
    int headRow, headCol, tailRow, tailCol;
    int middle = gui.SIZE / 2 - 1;
    ArrayList<JLabel> snaketiles = new ArrayList<>(); // Holds the snake-tiles.

    Model(GUI g) {
        gui = g;
        direction = g.direction;
        // Adding starting snake:
        gui.addSnake(middle, middle); gui.addSnake(middle, middle - 1);
        headRow = middle; headCol = middle; tailRow = middle; tailCol = middle - 1;
        
    }

    void resetGame() {
        direction = 'R';
        // Adding starting snake
        gui.addSnake(middle, middle); gui.addSnake(middle, middle - 1);
        headRow = middle; headCol = middle; tailRow = middle; tailCol = middle - 1;
        foodEaten = 0;
        generateApples();
    }

    void generateApples() { // Makes 5 apples at random location (not duplicate and not on snake).
        int slots = 0;
        for (int row = 0; row < gui.SIZE; row++) {
            for (int col = 0; col < gui.SIZE; col++) {
                if (!gui.isApple(row, col) && !gui.isSnake(row, col)) {
                    slots++;
                }
            }
        }
        int amount = Math.min(numApples, slots);
        for (int i = 0; i < amount; i++) {
            int row = ranGen(0,SIZE-1);
            int col = ranGen(0,SIZE-1);
            while (gui.isApple(row, col) || gui.isSnake(row, col)) {
                row = ranGen(0,SIZE-1);
                col = ranGen(0,SIZE-1);
            }
            gui.addApple(row, col);
        }
    }

    void move() {
        snaketiles = gui.snaketiles; // contains list of all snake tiles.
        // Making sure you can't lose if you click the buttons faster than gameUpdating speed:
        if (direction == 'R' && gui.direction != 'L' || direction == 'L' && gui.direction != 'R' || direction == 'U' && gui.direction != 'D' || direction == 'D' && gui.direction != 'U') {
            direction = gui.direction;
        }
        if (gui.collision(headRow, headCol, direction)) { // Collision in next move -> Game over.
            isRunning = false;
            System.out.println("GAME OVER!");
        } else { // No collision in next move:

            if (gui.collisionApple(headRow, headCol, direction)) { // If Eats apple, grows and score goes up:
                // Removes apple, generates 1 new. Also adds a snake on the apple.
                if (direction == 'R') {
                    gui.removeApple(headRow, headCol+1);
                    addNewApple();
                    foodEaten++;
                    gui.addSnake(headRow, headCol+1);
                    headCol++;
                } else if (direction == 'U') {
                    gui.removeApple(headRow-1, headCol);
                    addNewApple();
                    foodEaten++;
                    gui.addSnake(headRow-1, headCol);
                    headRow--;
                } else if (direction == 'L') {
                    gui.removeApple(headRow, headCol-1);
                    addNewApple();
                    foodEaten++;
                    gui.addSnake(headRow, headCol-1);
                    headCol--;
                } else if (direction == 'D') {
                    gui.removeApple(headRow+1, headCol);
                    addNewApple();
                    foodEaten++;
                    gui.addSnake(headRow+1, headCol);
                    headRow++;
                }
                gui.updateLength(startLength+foodEaten);
            } else { // No apple, moves normally:
                // While moving, head goes forward and tail is removed:
                if (direction == 'R') {
                    gui.addSnake(headRow, headCol+1);
                    gui.removeSnake(tailRow, tailCol); // removes the last snaketile
                    headCol++;
                    int[] temp = findtile(snaketiles.get(snaketiles.size()-1)); // Finds last snaketile, this is now the new tail:
                    tailRow = temp[0];
                    tailCol = temp[1];
                } else if (direction == 'U') {
                    gui.addSnake(headRow-1, headCol);
                    gui.removeSnake(tailRow, tailCol);
                    headRow--;
                    int[] temp = findtile(snaketiles.get(snaketiles.size()-1));
                    tailRow = temp[0];
                    tailCol = temp[1];
                } else if (direction == 'L') {
                    gui.addSnake(headRow, headCol-1);
                    gui.removeSnake(tailRow, tailCol);
                    headCol--;
                    int[] temp = findtile(snaketiles.get(snaketiles.size()-1));
                    tailRow = temp[0];
                    tailCol = temp[1];
                } else if (direction == 'D') {
                    gui.addSnake(headRow+1, headCol);
                    gui.removeSnake(tailRow, tailCol);
                    headRow++;
                    int[] temp = findtile(snaketiles.get(snaketiles.size()-1));
                    tailRow = temp[0];
                    tailCol = temp[1];
                }
            }
        }
    }

    int[] findtile(JLabel tile) { // Finds the row and col of a tile:
        int[] temp = new int[2];
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (tile == gui.tiles[row][col]) {
                    temp[0] = row; temp[1] = col;
                }
            }
        }
        return temp;
    }

    void addNewApple() { // adds one random apple on the map:
        int row = ranGen(0,SIZE-1);
        int col = ranGen(0,SIZE-1);
        while (gui.isApple(row, col) || gui.isSnake(row, col)) {
            row = ranGen(0,SIZE-1);
            col = ranGen(0,SIZE-1);
        }
        gui.addApple(row, col);
    }

    private int ranGen (int a, int b) { // Metod for returning a number x: a <= x <= b
        return (int)(Math.random()*(b-a+1)) + a;
    }

}