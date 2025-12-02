
import java.util.*;
import java.util.concurrent.TimeUnit;

public class Display {

    public void update() throws InterruptedException {
        print();
        TimeUnit.MILLISECONDS.sleep(waitTimeMS);
        clear();
        Game.step();
    }

    public void print() {
        String top = "";
        String middle = "";
        String bottom = "";

        // Draw top
        top += "\n   |";
        for (int i = 0; i < laneDisplayRange; i++) {
            top += "   |";
        }

        // Draw middle lanes
        middle += " O |";
        for (int i = 0; i < laneDisplayRange; i++) {
            System.out.println(Game.getStep());
            System.out.println(i);
            String laneValue = notes.get(Game.getStep() + i) == 1 ? "o" : " ";
            // String laneValue = "1";
            middle += " " + laneValue + " |";
        }

        // Draw bottom of the lanes
        bottom += "   |";
        for (int i = 0; i < laneDisplayRange; i++) {
            bottom += "   |";
        }

        System.out.println("Step " + Game.getStep());
        System.out.println(top + "\n" + middle + "\n" + bottom);
    }

    public void clear() {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();
    }
}
