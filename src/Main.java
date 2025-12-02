// import java.util.*;

public class Main {
    public void main(String[] args) {
        try {
            // new Listener();
            Game game = new Game();
            game.run();
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();
    }
}