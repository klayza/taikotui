import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;


public final class Track {
    private final int laneDisplayRange = 10;
    private final int waitTimeMS = 100;
    private final int defaultTrackLength = 25;
    private final int songPaddingLength = 10;
    private final String noteChar = "o";
    private final String pressChar = "#";

    private ArrayList<Integer> notes = new ArrayList<>();
    private String title = "untitled";
    private int hitCount = 0;
    private int missCount = 0;
    private boolean running = true;
    private boolean isPressing = false;
    private int step = 0;
    // maybe add scores? for now I will just reinit after finishing a track

    Track(ArrayList<Integer> notes, String title) {
        this.title = title;
        this.notes = processNotes(notes);
    }


    Track(String title) {
        this.title = title;
        this.notes = processNotes(generateRandomNotes(defaultTrackLength));
    }

    public void reset() {
        hitCount = 0;
        missCount = 0;
        running = true;
        step = 0;        
    }



    private ArrayList<Integer> processNotes(ArrayList<Integer> notes) {
        // prepend empty notes to the beginning and end
        for (int i = 0; i < songPaddingLength; i++) {
            notes.addFirst(0);
            notes.addLast(0);
        }
        return notes;
    }

    
    public void run() throws Exception {
        Util.clearScreen();
        enableRaw();
        try {
            while(running) {
                // If pressing something
                if (System.in.available() > 0) {
                    int c = System.in.read();

                    if (c != -1) {
                        char ch = (char) c;
                        handleKey(ch);
                    }
                } else {
                    isPressing = false;
                }
                
                // Check for game over
                if (step == notes.size() - 1) {
                    running = false;
                }


                // 1. Print game
                // 2. Wait 
                // 3. Refresh
                print();
                TimeUnit.MILLISECONDS.sleep(waitTimeMS);
                Util.clearScreen();
                step();
                
            }

            
        } finally  {
            disableRaw();
        }
        
        // When the game ends
        Util.printTitle("Score");
        System.out.println("Points: " + getScore());
        System.out.println("Accuracy: " + getAccuracy());
        System.out.println("Notes hit: " + getHits());
        System.out.println("Notes missed: " + getMissed());
        System.out.println("\nPress Enter to continue");

        int c = System.in.read();
        while (c != '\n') {
            c = System.in.read();
        }
        Util.clearScreen();
    }



    public int getHits() {
        return hitCount;
    }
    
    public int getMissed() {
        return missCount;
    }
    

    public int getAccuracy() {
            return getNoteCount() > 0 ? hitCount / getNoteCount() : 0;
    }

    public int getScore() {
        // return notes hit * multiplier... maybe multiplier is 100 if the click was within .10 sec or a 50 if within .50 sec
        return 0;
    }


    public static ArrayList<Integer> serializeNotes(String seq) {
        ArrayList<Integer> newNotes = new ArrayList<>();
        for (char c : seq.toCharArray()) {
            // For characters that dont do anything. Helps with making the map
            if (c == '.') {
                continue;
            }
            // If not valid note, add 0
            else if (c != '1' && c != '0') {
                newNotes.add(0);
            } 
            else {
                newNotes.add(Integer.parseInt(String.valueOf(c)));
            }
        }
        return newNotes;
    }

    public int getNoteCount() {
        int count = 0;
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i) == 1) {
                count += 1;
            }
        }
        return count;
    }

    private void handleKey(char ch) {
        if (ch == 'q') {
            running = false;
            return;
        }
        
        if (ch == ' ') {
            isPressing = true;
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
        top += isPressing ? "\n " + pressChar + " |" : "\n   |";
        for (int i = 0; i < laneDisplayRange; i++) {
            top += "   |";
        }

        // Draw middle lanes
        middle += isPressing ? (" " + pressChar + " |") : " O |";
        for (int i = 0; i < laneDisplayRange; i++) {
            String laneValue = " ";
            if (step + i < notes.size()) {
                laneValue = notes.get(step + i) == 1 ? noteChar : " ";
            }
            middle += " " + laneValue + " |";
        }

        // Draw bottom of the lanes
        bottom += isPressing ? " " + pressChar + " |" : "   |";
        for (int i = 0; i < laneDisplayRange; i++) {
            bottom += "   |";
        }

        System.out.print("Step " + step);
        System.out.print("\r" + top + "\r\n" + middle + "\r\n" + bottom);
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

    private static void enableRaw() throws IOException, InterruptedException {
        Runtime.getRuntime()
            .exec(new String[]{"/bin/sh","-c","stty raw -echo < /dev/tty"})
            .waitFor();
    }

    private static void disableRaw() throws IOException, InterruptedException {
        Runtime.getRuntime()
            .exec(new String[]{"/bin/sh","-c","stty cooked echo < /dev/tty"})
            .waitFor();
    }


}
