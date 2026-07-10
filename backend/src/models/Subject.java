package backend.src.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Why this file exists:
 * Organizes tasks and material around distinct subjects or courses (e.g., Computer Science, Mathematics).
 * It includes an internal module tracking list to manage granular study units.
 */
public class Subject {
    private String id;
    private String name;
    private String colorCode; // Premium theme association for UI cards
    private List<String> modules; // Array list of chapters or modules

    /**
     * Constructor to instantiate an academic subject.
     */
    public Subject(String id, String name, String colorCode) {
        this.id = id;
        this.name = name;
        this.colorCode = colorCode;
        this.modules = new ArrayList<>();
    }

    // ==========================================
    // BUSINESS METHODS
    // ==========================================

    /**
     * Appends a new study module or chapter to this specific subject.
     */
    public void addModule(String moduleName) {
        if(moduleName != null && !moduleName.trim().isEmpty()) {
            this.modules.add(moduleName.trim());
        }
    }

    /**
     * Deletes a specific module if it exists.
     */
    public void removeModule(String moduleName) {
        this.modules.remove(moduleName);
    }

    // ==========================================
    // GETTERS AND SETTERS
    // ==========================================

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getColorCode() { return colorCode; }
    public void setColorCode(String colorCode) { this.colorCode = colorCode; }

    public List<String> getModules() { return modules; }
}