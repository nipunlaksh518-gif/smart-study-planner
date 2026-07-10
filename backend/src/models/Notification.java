package backend.src.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Why this file exists:
 * Holds internal event data for alerts (e.g., upcoming exam alerts, goal milestones reached). 
 * Feeds data directly into the premium glass toast notification block panel.
 */
public class Notification {
    private String id;
    private String message;
    private String timestamp;
    private boolean isRead;

    public Notification(String id, String message) {
        this.id = id;
        this.message = message;
        this.isRead = false;
        
        // Generates an automated, user-friendly human readable timestamp profile
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        this.timestamp = LocalDateTime.now().format(formatter);
    }

    // ==========================================
    // GETTERS AND SETTERS
    // ==========================================

    public String getId() { return id; }
    public String getMessage() { return message; }
    public String getTimestamp() { return timestamp; }
    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { this.isRead = read; }
}