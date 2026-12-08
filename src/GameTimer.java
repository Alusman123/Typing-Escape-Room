public class GameTimer {
    private final long start = System.currentTimeMillis();
    private final int total;
    private int lost = 0;

    public GameTimer(int totalSeconds) {
        total = totalSeconds;
    }

    public GameTimer() {
        this(300); // 5 Minutes
    }

    public int secondsLeft() {
        int used = (int) ((System.currentTimeMillis() - start) / 1000);
        return Math.max(0, total - used - lost);
    }

    public boolean isOver() {
        return secondsLeft() <= 0;
    }

    public void penalty(int secs) {
        lost += secs;
        Util.println("   -" + secs + " seconds!");
    }

    public int getPhase() { //Difficulty phase based on time left
        int s = secondsLeft();
        if (s > 150) return 1;
        if (s > 60) return 2;
        return 3;
    }

    @Override
    public String toString() {
        int s = secondsLeft();
        return (s / 60) + ":" + String.format("%02d", s % 60);
    }
}