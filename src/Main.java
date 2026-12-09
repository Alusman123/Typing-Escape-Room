public class Main {
    public static void main(String[] args) {
        Util.println("=========== LOCKED IN ===========");
        while (true) {
            Util.println("\n1/S Start    2/E Exit");
            String choice = Util.ask("> ").toLowerCase();
            if (choice.equals("2") || choice.equals("e")) {
                Util.println("Goodbye... if you can leave.");
                return;
            } else if (choice.equals("1") || choice.equals("s")) {
                if (new Room().run()) {
                    Util.println("\nThe door swings open. You ESCAPED. You live!");
                } else {
                    Util.println("\nTime's up. The lights die... You didn't make it.");
                    Util.println("Pick Start to try again from the beginning.");
                }
                Util.println("Wrong answers this run: " + Puzzle.getWrongCount());
            } else {
                Util.println("Invalid choice.");
            }
        }
    }
}