public class Control {

    GUI gui;
    Model model;
    int gameSpeed;

    Control() {
        gui = new GUI();
        model = new Model(gui);
    }

    void start() { // Starting game
        model.generateApples(); //generating 10 apples, random location
        gui.updateLength(2);

        while (!model.isRunning) { // Checks if start-button is pressed:
            model.isRunning = gui.isRunningGUI;
            try {
                Thread.sleep(1);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        model.isRunning = gui.isRunningGUI;
        model.running = new Thread(); // Starting game thread:
        gameSpeed = model.speedMS; // speed of the snake, is modified in "Model.java"
        while(model.isRunning) {
            try {
                Thread.sleep(gameSpeed);
            } catch (Exception e) {System.out.println("Interrupted!");}
            move();

        }
    }

    void move() {
        model.move();
    }

}