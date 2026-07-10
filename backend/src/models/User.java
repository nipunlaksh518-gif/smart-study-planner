package backend.src.models;

/**
 * Why this file exists:
 * The User class acts as the blueprint for an authenticated application user. 
 * It securely holds credentials, user personalization settings (like dark mode), 
 * and handles basic validation.
 */
public class User {
    // Encapsulated fields - private so they cannot be altered directly from outside this class
    private String username;
    private String email;
    private String password;
    private boolean isDarkMode;
    private String profilePictureUrl;

    /**
     * Constructor to initialize a new professional User account.
     */
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.isDarkMode = true; // Defaulting to premium Dark Mode
        this.profilePictureUrl = "assets/default-profile.png"; // Fallback profile image
    }

    // ==========================================
    // GETTERS AND SETTERS (Encapsulation Control)
    // ==========================================

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // For professional safety, we never expose the real password directly in plain logs
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isDarkMode() {
        return isDarkMode;
    }

    public void setDarkMode(boolean darkMode) {
        this.isDarkMode = darkMode;
    }

    public String getProfilePictureUrl() {
        return profilePictureUrl;
    }

    public void setProfilePictureUrl(String profilePictureUrl) {
        this.profilePictureUrl = profilePictureUrl;
    }

    /**
     * Verifies if login credentials provided by the frontend match this user.
     */
    public boolean validateCredentials(String inputEmail, String inputPassword) {
        return this.email.equalsIgnoreCase(inputEmail) && this.password.equals(inputPassword);
    }
}