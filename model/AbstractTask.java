package model;

public abstract class AbstractTask {
    private int taskId;
    private String taskName;
    private String taskDescription;

    public AbstractTask() {
        // default constructor
    }

    public AbstractTask(int taskId, String taskName, String taskDescription) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    // Abstract methods for status
    public abstract Status getStatus();
    public abstract void setStatus(Status status);

    // Enum for task status
    public enum Status {
        NOT_STARTED,
        ONGOING,
        DONE
    }
}
