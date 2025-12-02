import java.util.*;
import java.io.*;


public class Listener  {
    private static boolean running = true;
    public static Map<Character, Integer> pressed = new HashMap<>();

    Listener() throws Exception {
        enableRaw();
        try {
            while (true) { 
                if (System.in.available() > 0) {
                    int c = System.in.read();
                    if (c == -1) break;
                    char ch = (char) c;
                    pressed.put(ch, pressed.getOrDefault(ch, 0) + 1);
                    Main.clearScreen();
                    System.out.println("Pressed " + ch + " " + pressed.get(ch) + " times");
                    if (ch == 'q') break;
                }
            }
        } finally {
            disableRaw();
        }

    }

    private static void enableRaw() throws IOException, InterruptedException{
        Runtime.getRuntime().exec(new String[]{"/bin/sh","-c","stty raw -echo < /dev/tty"}).waitFor();
    }

    private static void disableRaw() throws IOException, InterruptedException{
        Runtime.getRuntime().exec(new String[]{"/bin/sh","-c","stty cooked echo < /dev/tty"}).waitFor();
    }
}
