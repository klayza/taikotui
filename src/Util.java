public class Util {
    public static void clearScreen() {
        System.out.print("\033[H\033[2J"); 
        System.out.flush();
    }

    public static void printTitle(String title) {
        System.out.println("--====< " + title + " >====--");
    }
}
