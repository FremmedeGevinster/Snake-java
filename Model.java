import javax.swing.JLabel;
import java.util.ArrayList;

public class Model {

    GUI gui;
    final int startLength = 2; // if other than 2, remember to add the tiles to snaketiles.
    int foodEaten = 0;
    boolean isRunning = false;
    Thread running;
    int speedMS = 500; //speed of the snake in milliseconds.
    char direction = 'R';
    int headRow, headCol, tailRow, tailCol;
    ArrayList<JLabel> snaketiles = new ArrayList<>(); // Holds the snake-tiles.

    Model(GUI g) {
        gui = g;
        direction = g.direction;
        // adding the starting snake:
        gui.addSnake(5, 5); gui.addSnake(5, 4);
        headRow = 5; headCol = 5; tailRow = 5; tailCol = 4;
        
    }

    void generateApples() { // Makes 10 apples at random location (not duplicate and not on snake).
        for (int i = 0; i < 10; i++) {
            int row = ranGen(0,11);
            int col = ranGen(0,11);
            while (gui.isApple(row, col) || gui.isSnake(row, col)) {
                row = ranGen(0,11);
                col = ranGen(0,11);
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
        for (int row = 0; row < 12; row++) {
            for (int col = 0; col < 12; col++) {
                if (tile == gui.tiles[row][col]) {
                    temp[0] = row; temp[1] = col;
                }
            }
        }
        return temp;
    }

    void addNewApple() { // adds one random apple on the map:
        int row = ranGen(0,11);
        int col = ranGen(0,11);
        while (gui.isApple(row, col) || gui.isSnake(row, col)) {
            row = ranGen(0,11);
            col = ranGen(0,11);
        }
        gui.addApple(row, col);
    }

    private int ranGen (int a, int b) { // Metod for returning a number x: a <= x <= b
        return (int)(Math.random()*(b-a+1)) + a;
    }

}