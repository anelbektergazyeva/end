package com.aitu.taskmanager;

public class Course {
    private String courseName;

    public Course(String courseName) {
        this.courseName = courseName == null ? "General" : courseName.trim();
        if (this.courseName.isEmpty()) this.courseName = "General";
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            this.courseName = courseName.trim();
        }
    }

    @Override
    public String toString() {
        return courseName;
    }
}
