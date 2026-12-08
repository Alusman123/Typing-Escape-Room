import java.util.ArrayList;

// Key puzzle: answer a general question, then roll two dice against the game.
public class KeyPuzzle extends Puzzle {
    private static final String[][][] QUESTIONS = {
        {   // Normal
            {"What is the capital of the Philippines?", "manila"},
            {"How many days are in a week?", "7"},
            {"What color do you get from mixing red and white?", "pink"},
            {"How many months are in a year?", "12"},
            {"What is the largest ocean on Earth?", "pacific"},
            {"What do bees make?", "honey"}
        },
        {   // Hard
            {"What is the largest planet in our solar system?", "jupiter"},
            {"Who painted the Mona Lisa?", "vinci"},
            {"What is the capital of Japan?", "tokyo"},
            {"What is the capital of France?", "paris"},
            {"Which planet is known as the Red Planet?", "mars"},
            {"What is the hardest natural substance?", "diamond"}
        },
        {   // Nightmare
            {"Who wrote Noli Me Tangere?", "rizal"},
            {"In what year did the Titanic sink?", "1912"},
            {"Are you alone in this room? (yes/no)", "no"},
            {"In what year did World War 2 end?", "1945"},
            {"Who was the first president of the Philippines?", "aguinaldo"},
            {"What is the capital of Australia?", "canberra"}
        }
    };

    // Autoboxing: int values go into an ArrayList<Integer> automatically
    private final ArrayList<Integer> rolls = new ArrayList<>();

    public KeyPuzzle() {
        super("Door Lock", "Key");
    }

    @Override
    public boolean play(GameTimer timer) {
        Util.println("You push the key in. The lock asks you a question, then demands a dice roll.");
        while (!timer.isOver()) {
            if (!quiz(timer, QUESTIONS)) {
                wrong(timer);
                continue;
            }
            if (rollDice()) {
                finish();
                return true;
            }
            Util.println("   The lock holds. You must answer another question.");
            wrong(timer, 10);
        }
        return false;
    }

    private boolean rollDice() {
        Util.ask("Correct! Press Enter to roll your dice...");
        int mine = Util.random(1, 6) + Util.random(1, 6);
        int game = Util.random(1, 6) + Util.random(1, 6);
        rolls.add(mine); // autoboxing
        Util.println("You rolled " + mine + ". The game rolled " + game + ".");
        return mine > game;
    }

    public int getBestRoll() {
        int best = 0;
        for (int r : rolls) { // unboxing
            best = Math.max(best, r);
        }
        return best;
    }
} // This is the key puzzle that appears on the lock. The player must answer a question, then roll two dice against the game.