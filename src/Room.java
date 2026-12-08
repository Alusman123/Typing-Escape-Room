import java.util.ArrayList;
import java.util.Collections;

// The room: holds the timer, the search spots, the puzzles and your bag.
public class Room {
    private final GameTimer timer = new GameTimer(300);
    private final Searchable[] spots = {
        new SearchSpot("drawers"), new SearchSpot("paintings"), new SearchSpot("closet")
    };
    // Polymorphism: one array holds three different kinds of Puzzle
    private final Puzzle[] puzzles = { new MathPuzzle(), new RiddlePuzzle(), new KeyPuzzle() };
    private final ArrayList<Item> bag = new ArrayList<>();
    private int phase = 1;

    public Room() {
        Puzzle.reset();
        Item[] items = {
            new Item("Screwdriver", "opens the screen by the door"),
            new Item("UV Light", "reveals the riddle on the door"),
            new Item("Key", "unlocks the door")
        };
        // 3 spots x 2 searches = 6 slots. Hide the 3 items in random slots.
        ArrayList<Integer> slots = new ArrayList<>();
        for (int i = 0; i < 6; i++) slots.add(i);
        Collections.shuffle(slots);
        for (int i = 0; i < items.length; i++) {
            int slot = slots.get(i);
            // Object casting: Searchable -> SearchSpot to reach hide()
            ((SearchSpot) spots[slot / 2]).hide(items[i], slot % 2);
        }
    }

    // returns true if you escaped, false if time ran out
    public boolean run() {
        Util.println("\nThe door slams shut. The lights flicker. You are LOCKED IN. 5:00 on the clock.");
        while (!timer.isOver() && Puzzle.getSolved() < puzzles.length) {
            checkPhase();
            menu();
        }
        return Puzzle.getSolved() == puzzles.length;
    }

    private void menu() {
        Util.println("\n[" + timer + "] Bag: " + bagText());
        Util.println("1/D Search drawers   2/P Search paintings   3/C Search closet");
        Util.println("4/S Use screwdriver  5/U Use UV light      6/K Use key");
        switch (Util.ask("> ").toLowerCase()) {
            case "1": case "d": search(0); break;
            case "2": case "p": search(1); break;
            case "3": case "c": search(2); break;
            case "4": case "s": use(0); break;
            case "5": case "u": use(1); break;
            case "6": case "k": use(2); break;
            default: Util.println("Invalid choice.");
        }
    }

    private void search(int i) {
        Item found = spots[i].search(timer);
        if (found != null) {
            bag.add(found);
            Util.println("You found: " + found.getName() + " (" + found.getUse() + ")");
        }
    }

    private void use(int i) {
        Puzzle p = puzzles[i];
        if (p.isDone()) {
            Util.println("Already solved.");
        } else if (!has(p.getNeeds())) {
            Util.println("You need the " + p.getNeeds() + " first.");
        } else if (p.play(timer)) { // polymorphism: each puzzle plays differently
            Util.println(">>> " + p.getName() + " solved! (" + Puzzle.getSolved() + "/" + puzzles.length + ")");
            if (p instanceof KeyPuzzle) {
                KeyPuzzle k = (KeyPuzzle) p; // casting down to reach KeyPuzzle's own method
                Util.println("Your best dice roll was " + k.getBestRoll() + ".");
            }
        }
    }

    private void checkPhase() {
        int now = timer.getPhase();
        if (now > phase) {
            phase = now;
            if (now == 2) Util.println("\n*** 2:30 LEFT. The lights go red. Puzzles get HARDER. ***");
            else Util.println("\n*** 1:00 LEFT. Something is scratching the door. Puzzles are now INSANE. ***");
        }
    }

    private boolean has(String itemName) {
        for (Item item : bag) {
            if (item.getName().equals(itemName)) return true;
        }
        return false;
    }

    private String bagText() {
        if (bag.isEmpty()) return "(empty)";
        ArrayList<String> names = new ArrayList<>();
        for (Item item : bag) names.add(item.getName());
        return String.join(", ", names);
    }
}
// Room is the main class that runs the game. It holds the timer, search spots, puzzles, and the player's bag.
// This is where the main game loop runs, checking for time, solved puzzles, and handling user input for searching and using items.