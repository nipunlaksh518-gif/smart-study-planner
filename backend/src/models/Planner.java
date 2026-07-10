package backend.src.models;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Why this file exists:
 * The primary manager class following the structural layout pattern. It hosts full list arrays 
 * for Tasks, Subjects, and Goals, acting as the centralized storage container.
 */
public class Planner {
    private List<Task> globalTasks;
    private List<Subject> globalSubjects;
    private List<Goal> globalGoals;

    public Planner() {
        this.globalTasks = new ArrayList<>();
        this.globalSubjects = new ArrayList<>();
        this.globalGoals = new ArrayList<>();
    }

    // ==========================================
    // SYSTEM CORE OPERATION METHODS
    // ==========================================

    public void addTask(Task t) { this.globalTasks.add(t); }
    public void removeTask(String taskId) {
        this.globalTasks.removeIf(task -> task.getId().equals(taskId));
    }

    public void addSubject(Subject s) { this.globalSubjects.add(s); }
    public void addGoal(Goal g) { this.globalGoals.add(g); }

    /**
     * Filters tasks based on status for advanced UI column division.
     */
    public List<Task> getFilteredTasks(boolean completionStatus) {
        return this.globalTasks.stream()
                .filter(t -> t.isCompleted() == completionStatus)
                .collect(Collectors.toList());
    }

    // ==========================================
    // GETTERS
    // ==========================================

    public List<Task> getGlobalTasks() { return globalTasks; }
    public List<Subject> getGlobalSubjects() { return globalSubjects; }
    public List<Goal> getGlobalGoals() { return globalGoals; }
}