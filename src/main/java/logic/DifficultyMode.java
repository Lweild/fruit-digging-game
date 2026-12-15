package logic;

/** Rules selected for a game session. */
public enum DifficultyMode {
    NORMAL("Normal", true, 15, 100, 0),
    EASY("Easy", false, 15, 100, 0),
    HARD("Hard", true, 12, 125, 5);

    private final String displayName;
    private final boolean priceInflationEnabled;
    private final int startingTurns;
    private final int pointsPerCoin;
    private final int revealTileStartingPrice;

    DifficultyMode(String displayName, boolean priceInflationEnabled, int startingTurns,
                   int pointsPerCoin, int revealTileStartingPrice) {
        this.displayName = displayName;
        this.priceInflationEnabled = priceInflationEnabled;
        this.startingTurns = startingTurns;
        this.pointsPerCoin = pointsPerCoin;
        this.revealTileStartingPrice = revealTileStartingPrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isPriceInflationEnabled() {
        return priceInflationEnabled;
    }

    public int getStartingTurns() {
        return startingTurns;
    }

    public int getPointsPerCoin() {
        return pointsPerCoin;
    }

    public int getRevealTileStartingPrice() {
        return revealTileStartingPrice;
    }
}
