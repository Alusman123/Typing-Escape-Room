// Inheritance: TypingPuzzle IS-A Puzzle. Used every time you search a spot.
public class TypingPuzzle extends Puzzle {
    // one row per phase: normal, hard, nightmare
   private static final String[][] TEXTS = {
    {"shadow", "ghost", "scream", "coffin", "dungeon", "whisper", "darkness",
     "banana", "mayonnaise", "toenail", "gremlin", "spaghetti"},
    {"psychologically", "inconsequential", "extraterrestrial", "incomprehensible",
     "indistinguishable", "uncharacteristic", "overenthusiastically",
     "unintentionally", "antidisestablishmentarianism",
     "hippopotomonstrosesquippedaliophobia"},
    {"xK9#qZ7!mW2$vL", "D0n't L00k B3hind Y0u!", "h3lp_m3-pl34s3_d0n't_l34v3"}
};

    public TypingPuzzle() {
        super("Typing Lock"); // Calling the superclass constructor
    }

    // Overriding: the abstract method from Puzzle gets its real body here
    @Override
    public boolean play(GameTimer timer) {
        String[] pool = TEXTS[timer.getPhase() - 1];
        String text = pool[Util.random(0, pool.length - 1)];
        Util.println("[" + timer + "] Type this exactly: " + text);
        if (Util.ask("> ").equals(text)) {
            return true;
        }
        wrong(timer);
        return false;
    }
} 
// TypingPuzzle extends the abstract Puzzle class. It holds the texts to type,
// grouped by difficulty phase, and overrides play() to pick a random text for the
// current phase. The player's input must match it exactly, or time is deducted.