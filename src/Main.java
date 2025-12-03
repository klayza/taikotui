// Author: Clayton Wieberg

public class Main {
    public void main(String[] args) {
        try {
            // new Listener();
            Game game = new Game();
            game.run();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}