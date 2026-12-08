// Interface: only says WHAT a searchable thing can do, not HOW.
public interface Searchable {
    int MAX_SEARCHES = 2; // fields in an interface are automatically public static final

    Item search(GameTimer timer);

    int searchesLeft();
} 
// This interface defines the methods that any searchable object must have.
// he search method takes a GameTimer object as a parameter to track time spent searching.