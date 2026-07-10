package backend.src.models;

/**
 * Why this file exists:
 * Tracks states and session configurations for the integrated Pomodoro Timer. 
 * Provides structural definitions for standard focus work blocks.
 */
public class Timer {
    private int focusDurationMinutes;
    private int breakDurationMinutes;
    private String currentSessionType; // "FOCUS" or "BREAK"
    private boolean isRunning;

    /**
     * Constructor setup with default configurations (Standard 25/5 Pomodoro Rule).
     */
    public Timer() {
        this.focusDurationMinutes = 25;
        this.breakDurationMinutes = 5;
        this.currentSessionType = "FOCUS";
        this.isRunning = false;
    }

    // ==========================================
    // GETTERS AND SETTERS
    // ==========================================

    public int getFocusDurationMinutes() { return focusDurationMinutes; }
    public void setFocusDurationMinutes(int mins) { this.focusDurationMinutes = mins; }

    public int getBreakDurationMinutes() { return breakDurationMinutes; }
    public void setBreakDurationMinutes(int mins) { this.breakDurationMinutes = mins; }

    public String getCurrentSessionType() { return currentSessionType; }
    public void setCurrentSessionType(String type) { this.currentSessionType = type.toUpperCase(); }

    public boolean isRunning() { return isRunning; }
    public void setRunning(boolean running) { this.isRunning = running; }
}