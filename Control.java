public class Control {

    GUI gui;
    Model model;
    int gameSpeed;

    Control() {
        gui = new GUI();
        model = new Model(gui);
        gui.model = model;
    }

    void start() { // Runs for as long as the window is open
        gui.updateLength(2);
        model.generateApples();
        while (true) {
            
            try {
                Thread.sleep(model.isRunning ? model.speedMS : 50);
            } catch (InterruptedException e) {
                return;
            }

            if (gui.restartRequested) {
                gui.restartRequested = false;
                gui.resetBoard();
                gui.direction = 'R';
                model.resetGame();
                gui.updateLength(2);
            } else if (model.isRunning) {
                move();
            }
        }
    }

    void move() {
        model.move();
    }

}