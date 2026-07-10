package backend.src.models;

/**
 * Why this file exists:
 * Represents atomic pieces of work inside the Smart Study Planner. It handles task tracking, 
 * completion statuses, color tags, and category separation for the frontend dashboard.
 */
public class Task {
    private String id;
    private String title;
    private String category;      // e.g., "Assignment", "Exam Prep", "Reading"
    private String priority;      // "HIGH", "MEDIUM", "LOW"
    private String colorLabel;    // Hex code or color name for premium UI styling
    private String dueDate;       // Simple string date standard format YYYY-MM-DD
    private boolean isCompleted;

    /**
     * Constructor to instantiate an organized academic task.
     */
    public Task(String id, String title, String category, String priority, String colorLabel, String dueDate) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.priority = priority.toUpperCase();
        this.colorLabel = colorLabel;
        this.dueDate = dueDate;
        this.isCompleted = false; // Always starts pending
    }

    // ==========================================
    // GETTERS AND SETTERS
    // ==========================================

    public String getId() { return id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority.toUpperCase(); }

    public String getColorLabel() { return colorLabel; }
    public void setColorLabel(String colorLabel) { this.colorLabel = colorLabel; }

    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public boolean isCompleted() { return isCompleted; }
    
    /**
     * Toggles completion status or explicitly marks task state.
     */
    public void setCompleted(boolean completed) { 
        this.isCompleted = completed; 
    }
}