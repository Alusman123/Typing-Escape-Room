public abstract class Puzzle { // Shared by ALL puzzles, not owned by one object
    private static int solved = 0;
    private static int wrongCount = 0;

    private final String name;
    private final String needs; // item required to start this puzzle
    private boolean done = false;

    public Puzzle(String name, String needs) { // Constructor overloading
        this.name = name;
        this.needs = needs;
    }

    public Puzzle(String name) {
        this(name, "");
    }

    // Abstract method: no body here, every subclass MUST write its own
    public abstract boolean play(GameTimer timer); 

    // Method overloading: wrong(t) costs 5s per phase, wrong(t, secs) is custom
    protected void wrong(GameTimer timer) {
        wrong(timer, 5 * timer.getPhase());
    }

    protected void wrong(GameTimer timer, int secs) {
        wrongCount++;
        Util.println("   Wrong!");
        timer.penalty(secs);
    }

    protected void finish() {
        done = true;
        solved++;
    }

    // Asks one random question from the bank. bank[phase][question][0 = question, 1 = answer]
    protected boolean quiz(GameTimer timer, String[][][] bank) { 
        String[][] pool = bank[timer.getPhase() - 1];
        String[] q = pool[Util.random(0, pool.length - 1)];
        Util.println("[" + timer + "] " + q[0]);
        return Util.matches(Util.ask("> "), q[1]);
    }

    public String getName() { return name; }
    public String getNeeds() { return needs; }
    public boolean isDone() { return done; }

    // Static methods: called as Puzzle.getSolved()
    public static int getSolved() { return solved; }
    public static int getWrongCount() { return wrongCount; }

    public static void reset() {
        solved = 0;
        wrongCount = 0;
    }
} 
// This is the abstract parent class for all puzzles.
// Its where all shared data and methods of the puzzles.