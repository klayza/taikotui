import java.util.*;
import java.io.*;


public class Listener  {
    Listener() throws Exception {
        enableRaw();
        try {
            while (true) { 
                if (System.in.available() > 0) {
                    int c = System.in.read();
                    if (c == -1) break;
                    char ch = (char) c;
                    Util.clearScreen();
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
