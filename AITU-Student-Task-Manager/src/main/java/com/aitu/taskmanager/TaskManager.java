package com.aitu.taskmanager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();

    public List<Task> getUrgentTasks() {
        List<Task> urgent = new ArrayList<>();
        LocalDate now = LocalDate.now();
        LocalDate limit = now.plusDays(3); // Сегодня + 3 дня

        for (Task t : tasks) {
            if (!t.isCompleted() && !t.getDeadline().isAfter(limit)) {
                urgent.add(t);
            }
        }
        return urgent;
    }

    public int getCompletedCount() {
        int count = 0;
        for (Task t : tasks) {
            if (t.isCompleted()) count++;
        }
        return count;
    }

    public void addTask(Task task) {
        if (task != null) tasks.add(task);
    }

    public boolean editTask(int index, String newTitle, java.time.LocalDate newDeadline, Course newCourse) {
        Task task = getTask(index);
        if (task == null) return false;

        if (newTitle != null && !newTitle.trim().isEmpty()) task.setTitle(newTitle);
        if (newDeadline != null) task.setDeadline(newDeadline);
        if (newCourse != null) task.setCourse(newCourse);

        return true;
    }

    public boolean deleteTask(int index) {
        Task task = getTask(index);
        if (task == null) return false;
        tasks.remove(index);
        return true;
    }

    public boolean markCompleted(int index) {
        Task task = getTask(index);
        if (task == null) return false;
        task.setCompleted(true);
        return true;
    }

    public Task getTask(int index) {
        if (index < 0 || index >= tasks.size()) return null;
        return tasks.get(index);
    }

    public List<Task> getTasks() {
        return Collections.unmodifiableList(tasks);
    }

    public void setTasks(List<Task> loaded) {
        tasks.clear();
        if (loaded != null) tasks.addAll(loaded);
    }

    public int size() {
        return tasks.size();
    }
}
