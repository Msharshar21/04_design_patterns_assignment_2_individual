package se.dsve.game;

public class StatisticsTracker implements GameEventListener {
    private int totalWins = 0;
    private int totalDeaths = 0;
    private int totalGoldEarned = 0;

    @Override
    public void onEvent(GameEvent event, Object data) {
        switch (event) {
            case COMBAT_WIN -> totalWins++;
            case PLAYER_DEATH -> totalDeaths++;
            case GOLD_EARNED -> totalGoldEarned += (Integer) data;
            default -> {
            }
        }
    }

    public void showStats() {
        System.out.println("\n=== Player Statistics ===");
        System.out.println("Total Wins: " + totalWins);
        System.out.println("Total Deaths: " + totalDeaths);
        System.out.println("Total Gold Earned: " + totalGoldEarned);
        System.out.println("=========================\n");
    }
}
