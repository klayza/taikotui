import java.util.ArrayList;
import java.util.concurrent.TimeUnit;


public final class Track {
    private final int laneDisplayRange = 20;
    private final long waitTimeMS = 100;
    private final int defaultTrackLength = 100;

    private ArrayList<Integer> notes = new ArrayList<>();
    private String title = "untitled";
    private int step = 0;

    Track(ArrayList<Integer> notes, String title) {
        this.title = title;
        this.notes = notes;
    }

    
    Track(String title) {
        this.title = title;
        this.notes = generateRandomNotes(defaultTrackLength);
    }

    
    public void run() throws InterruptedException {
        boolean running = true;
        while(running) {
            // print - wait - clear - step
            print();
            TimeUnit.MILLISECONDS.sleep(waitTimeMS);
            clear();
            step();
        }
    }

    public void step() {
        step += 1;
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
            System.out.println(step);
            System.out.println(i);
            String laneValue = notes.get(step + i) == 1 ? "o" : " ";
            // String laneValue = "1";
            middle += " " + laneValue + " |";
        }

        // Draw bottom of the lanes
        bottom += "   |";
        for (int i = 0; i < laneDisplayRange; i++) {
            bottom += "   |";
        }

        System.out.println("Step " + step);
        System.out.println(top + "\n" + middle + "\n" + bottom);
    }

    public void clear() {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();
    }


    public String getTitle() {
        return title;
    }

    public ArrayList<Integer> generateRandomNotes(int trackLength) {
        ArrayList<Integer> newNotes = new ArrayList<>();

        for (int i = 0; i < trackLength; i++) {
            newNotes.add(i % 5 == 0 ? 1 : 0);
        }

        return newNotes;
    }
}
