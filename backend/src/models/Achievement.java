package backend.src.models;

/**
 * Why this file exists:
 * Powers the gamified rewards dashboard layout engine. Associates tracked user habits 
 * directly with locked/unlocked visual badges.
 */
public class Achievement {
    private String id;
    private String title;
    private String description;
    private String badgeIconName; // Points toward specific CSS icon assets 
    private boolean isUnlocked;

    public Achievement(String id, String title, String description, String badgeIconName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.badgeIconName = badgeIconName;
        this.isUnlocked = false; // Default state is locked
    }

    // ==========================================
    // GETTERS AND SETTERS
    // ==========================================

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getBadgeIconName() { return badgeIconName; }
    public boolean isUnlocked() { return isUnlocked; }
    public void setUnlocked(boolean unlocked) { this.isUnlocked = unlocked; }
}