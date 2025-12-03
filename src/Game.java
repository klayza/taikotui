import java.util.*;

public final class Game {
    private boolean running = true;
    public ArrayList<Track> tracks = new ArrayList<>();
    public boolean debug = false;
    
    private final Scanner scanner = new Scanner(System.in);
    
    
    Game() {
        System.out.println("Loading game...");
        loadTracks();
        
        if (debug) {
            try {
                tracks.get(0).run();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        // init game variables here
    }

    
    public void run() throws InterruptedException {
        while (running) {
            // Show available tracks
            Util.clearScreen();
            Util.printTitle("Choose a track");
            // System.out.println("Choose a track: ");
            for (int i = 0; i < tracks.size(); i++) {
                System.out.println(i+1 + " - " + tracks.get(i).getTitle());
            }
            
            // Choose track
            Integer trackIndex = null;
            while (trackIndex == null) {
                System.out.print("> ");
                String response = scanner.nextLine();
                try {
                    trackIndex = Integer.parseInt(response);
                    if (trackIndex <= 0 || trackIndex > tracks.size()) {
                        System.out.println("Track not found");
                        trackIndex = null;
                    }
                    
                } catch (NumberFormatException e) {
                    System.out.println("Pick a track number");
                }
                
                // If out of range
            }

            // Run the selected track
            Track selectedTrack = tracks.get(trackIndex - 1);
            try {
                selectedTrack.run();
                selectedTrack.reset();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    
    public void loadTracks() {
        ArrayList<Integer> n1 = Track.serializeNotes("00001000100010001000.00000000.100100100100.00000000.10101010.00000000.1111.00000000.11111111");
        System.out.println(n1);
        tracks.add(new Track(n1, "Aphex Twin Ultra Blasterxx"));

        tracks.add(new Track("test>_"));
        tracks.add(new Track("Sunny Day"));
    }
}
