package controller;

import model.AbstractTask;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<AbstractTask> tasks;

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(AbstractTask task) {
        tasks.add(task);
    }

    public void removeTask(AbstractTask task) {
        tasks.remove(task);
    }

    public void updateTask(AbstractTask task, String newName, String newDescription, AbstractTask.Status newStatus) {
        task.setTaskName(newName);
        task.setTaskDescription(newDescription);
        task.setStatus(newStatus);
    }

    public List<AbstractTask> getTasks() {
        return tasks;
    }

    public AbstractTask findTaskById(int taskId) {
        for (AbstractTask task : tasks) {
            if (task.getTaskId() == taskId) {
                return task;
            }
        }
        return null;
    }

    // Generate next Task ID
    public int getNextTaskId() {
        if (tasks.isEmpty()) return 1;
        return tasks.get(tasks.size() - 1).getTaskId() + 1;
    }
}
