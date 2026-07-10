package backend.src.models;

/**
 * Why this file exists:
 * Manages daily, weekly, and monthly milestones. It contains business logic 
 * to track incremental progress against targeted thresholds.
 */
public class Goal {
    private String id;
    private String title;
    private String timeframe;      // "DAILY", "WEEKLY", "MONTHLY"
    private double targetValue;    // e.g., 5.0 hours, 10 modules
    private double currentValue;   // current completed work units
    private boolean isAchieved;

    /**
     * Constructor to instantiate an tracking metric milestone.
     */
    public Goal(String id, String title, String timeframe, double targetValue) {
        this.id = id;
        this.title = title;
        this.timeframe = timeframe.toUpperCase();
        this.targetValue = targetValue;
        this.currentValue = 0.0;
        this.isAchieved = false;
    }

    // ==========================================
    // BUSINESS LOGIC METHODS
    // ==========================================

    /**
     * Increments the tracking metric value safely and recalculates state.
     */
    public void progress(double incrementAmount) {
        this.currentValue += incrementAmount;
        if (this.currentValue >= this.targetValue) {
            this.currentValue = this.targetValue; // Cap at limit
            this.isAchieved = true;
        }
    }

    /**
     * Calculates raw percentage for rendering Progress Circles on the UI dashboard.
     */
    public double getProgressPercentage() {
        if (this.targetValue <= 0) return 0.0;
        return (this.currentValue / this.targetValue) * 100.0;
    }

    // ==========================================
    // GETTERS AND SETTERS
    // ==========================================

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getTimeframe() { return timeframe; }
    public double getTargetValue() { return targetValue; }
    public double getCurrentValue() { return currentValue; }
    public boolean isAchieved() { return isAchieved; }

    public void setCurrentValue(double currentValue) {
        this.currentValue = currentValue;
        this.isAchieved = this.currentValue >= this.targetValue;
    }
}