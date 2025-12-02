import java.util.*;

public class Game {
    private final int maxStep = 100;

    public boolean running = true;
    public Display display = new Display();
    public static int step = 0;
    public ArrayList<Track> tracks = new ArrayList<>();

    Game() {
        System.out.println("Loading game...");
        loadTracks();
        // init game variables here
    }

    
    public void run() throws InterruptedException {
        while (running) {
            // Show available tracks
            System.out.println("Choose a song: ");
            for (int i = 0; i < tracks.size(); i++) {
                System.out.println(i+1 + " - " + tracks.get(i).getTitle());
            }

            // Choose track
            Scanner scanner = new Scanner(System.in);
            Integer response = null;
            while (response == null) {
                response = scanner.nextInt();
                // TODO: add checking here
            }
            scanner.close();

            // Run the selected track
            Track selectedTrack = tracks.get(response - 1);
            selectedTrack.run();
        }
    }

    
    public void loadTracks() {
        tracks.add(new Track("track1"));
        tracks.add(new Track("track2"));
    }
    
    
    public static void step() {
        step += 1;
    }

    public static int getStep() {
        return step;
    }

    public int getMaxStep() {
        return maxStep;
    }
}
