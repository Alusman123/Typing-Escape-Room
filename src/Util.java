import java.util.Random;
import java.util.Scanner;

public class Util {
    private static Scanner kb = new Scanner(System.in);
    private static Random rng = new Random();

    public static void println(String text) {
        System.out.println(text);
    }

    public static void println() {
        System.out.println();
    }

    public static String ask(String prompt) {
        System.out.print(prompt);
        return kb.nextLine().trim();
    }
    
    public static int random(int min, int max) {
        return min + rng.nextInt(max - min + 1);
    }

    public static boolean matches(String input, String answer) {
        return input.toLowerCase().contains(answer.toLowerCase());
    } 
}  // Shortcut helpers. Everything here is static, so no object is needed.