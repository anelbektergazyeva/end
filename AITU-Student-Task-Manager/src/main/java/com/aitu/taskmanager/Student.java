package com.aitu.taskmanager;

public class Student {
    private String name;

    public Student(String name) {
        this.name = name == null ? "Student" : name.trim();
        if (this.name.isEmpty()) this.name = "Student";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }
}
