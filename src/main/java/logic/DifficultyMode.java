package logic;

/** Rules selected for a game session. */
public enum DifficultyMode {
    NORMAL("Normal", true),
    EASY("Easy", false);

    private final String displayName;
    private final boolean priceInflationEnabled;

    DifficultyMode(String displayName, boolean priceInflationEnabled) {
        this.displayName = displayName;
        this.priceInflationEnabled = priceInflationEnabled;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isPriceInflationEnabled() {
        return priceInflationEnabled;
    }
}
