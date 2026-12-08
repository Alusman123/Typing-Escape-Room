// Implementing an interface: SearchSpot must write every method of Searchable.
public class SearchSpot implements Searchable {
    private final String name;
    private final Item[] slots = new Item[MAX_SEARCHES]; // empty slot = nothing hidden
    private final TypingPuzzle lock = new TypingPuzzle();
    private int used = 0;

    public SearchSpot(String name) {
        this.name = name;
    }

    public void hide(Item item, int slot) {
        slots[slot] = item;
    }

    public String getName() {
        return name;
    }

    @Override
    public int searchesLeft() {
        return MAX_SEARCHES - used;
    }

    // A failed typing test costs time but doesn't use up a search.
    @Override
    public Item search(GameTimer timer) {
        if (searchesLeft() == 0) {
            Util.println("You already searched the " + name + " twice. Nothing left.");
            return null;
        }
        Util.println("You dig through the " + name + "... a code lock blocks the way!");
        if (!lock.play(timer)) {
            return null;
        }
        Item found = slots[used++];
        if (found == null) {
            Util.println("Nothing here but dust and old bones.");
        }
        return found;
    }
} 
// SearchSpot is a place where the player can search for items. 
// The search method checks if there are any searches left, prompts the player to solve the lock, and returns the found item or null if nothing is found.