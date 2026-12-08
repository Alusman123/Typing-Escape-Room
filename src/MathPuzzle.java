public class MathPuzzle extends Puzzle {

    public MathPuzzle() {
        super("Door Screen", "Screwdriver");
    }

    @Override
    public boolean play(GameTimer timer) {
        Util.println("You unscrew the cover. A screen flickers: SOLVE IT OR STAY.");
        while (!timer.isOver()) {
            String question;
            int answer;
            int phase = timer.getPhase();
            if (phase == 1) {
                int pct = 10 * Util.random(1, 5);          // 10, 20, 30, 40 or 50
                int base = Util.random(2, 20) * 20;        // multiple of 20, so the answer is a whole number
                question = pct + "% of " + base;
                answer = base * pct / 100;
            } else if (phase == 2) {
                int a = Util.random(6, 15), r = Util.random(5, 20), b = Util.random(10, 50);
                question = a + "^2 + sqrt(" + (r * r) + ") + " + b;
                answer = a * a + r + b;
            } else {
                int a = Util.random(3, 9), r = Util.random(12, 30);
                int pct = 10 * Util.random(1, 9), base = Util.random(5, 25) * 20;
                question = a + "^3 + sqrt(" + (r * r) + ") + " + pct + "% of " + base;
                answer = a * a * a + r + base * pct / 100;
            }
            Util.println("[" + timer + "] " + question + " = ?");
            if (Util.ask("> ").equals(String.valueOf(answer))) {
                finish();
                return true;
            }
            wrong(timer);
        }
        return false;
    }
} // This is the math puzzle that appears on the screen by the door. The math gets harder as time runs out.