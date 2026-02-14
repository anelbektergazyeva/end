package com.aitu.taskmanager;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("AITU Student");

        TaskManager taskManager = new TaskManager();
        FileManager fileManager = new FileManager("tasks.csv");

        taskManager.setTasks(fileManager.loadTasks());

        Menu menu = new Menu(student, taskManager, fileManager);
        menu.start();

        fileManager.saveTasks(taskManager.getTasks());
        System.out.println("Goodbye! Tasks saved.");
    }
}
