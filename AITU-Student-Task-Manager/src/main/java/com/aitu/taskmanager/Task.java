package com.aitu.taskmanager;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task {
    private String title;
    private LocalDate deadline;
    private boolean completed;
    private Course course;

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Task(String title, LocalDate deadline, Course course) {
        setTitle(title);
        setDeadline(deadline);
        this.course = (course == null) ? new Course("General") : course;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        String t = (title == null) ? "" : title.trim();
        if (t.isEmpty()) t = "Untitled Task";
        this.title = t;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = (deadline == null) ? LocalDate.now() : deadline;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        if (course != null) this.course = course;
    }

    public String deadlineString() {
        return deadline.format(FMT);
    }

    @Override
    public String toString() {
        String status = completed ? "DONE" : "TODO";
        return String.format("[%s] %s | Course: %s | Deadline: %s",
                status, title, course.getCourseName(), deadlineString());
    }
}
