public class RiddlePuzzle extends Puzzle {
    // one row per phase. Each riddle = {question, answer}
    private static final String[][][] RIDDLES = {
       {   // Normal
            {"What is cold, white and falls from the sky in winter?", "snow"},
            {"What do you use to open a locked door?", "key"},
            {"What shines in the sky at night and changes shape?", "moon"},
            {"What has hands but can't clap?", "clock"},
            {"What has to be broken before you can use it?", "egg"}
        },
        {   // Hard
            {"What is full of holes but still holds water?", "sponge"},
            {"What has legs but cannot walk?", "table"},
            {"What goes up when the rain comes down?", "umbrella"},
            {"What has a head and a tail but no body?", "coin"},
            {"I have keys but open no locks. What am I?", "piano"}
        },
        {   // Nightmare
            {"What is white, floats and says boo?", "ghost"},
            {"What kind of room has no doors or windows?", "mushroom"},
            {"I follow you in the dark but vanish in the light. What am I?", "shadow"},
            {"What do witches ride through the night sky?", "broom"},
            {"What is the opposite of alive?", "dead"},
            {"What monster drinks blood and sleeps in a coffin?", "vampire"}
        }
    };

    public RiddlePuzzle() {
        super("Door Riddle", "UV Light");
    }

    @Override
    public boolean play(GameTimer timer) {
        Util.println("The UV light shows glowing words on the door. Answer out loud (type it):");
        while (!timer.isOver()) {
            if (quiz(timer, RIDDLES)) {
                finish();
                return true;
            }
            wrong(timer);
        }
        return false;
    }
} // This is the riddle puzzle that appears on the door. The riddles get harder as time runs out.