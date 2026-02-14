package com.aitu.taskmanager;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final Student student;
    private final TaskManager taskManager;
    private final FileManager fileManager;
    private final Scanner sc = new Scanner(System.in);

    public Menu(Student student, TaskManager taskManager, FileManager fileManager) {
        this.student = student;
        this.taskManager = taskManager;
        this.fileManager = fileManager;
    }

    public void start() {
        System.out.println("=== Student Task Manager ===");
        System.out.println("Hello, " + student.getName() + "!");
        System.out.println("Tasks loaded: " + taskManager.size());

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> addTask();
                case 2 -> editTask();
                case 3 -> deleteTask();
                case 4 -> markCompleted();
                case 5 -> showAllTasks();
                case 6 -> saveNow();
                case 7 -> showStatistics();
                case 8 -> showUrgentTasks();
                case 0 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println("1) Add a Task");
        System.out.println("2) Edit a Task");
        System.out.println("3) Delete a Task");
        System.out.println("4) Mark as Completed");
        System.out.println("5) Show All Tasks");
        System.out.println("6) Save Tasks to File");
        System.out.println("7) Show Statistics");
        System.out.println("8) Show Urgent Tasks");
        System.out.println("0) Exit");
    }

    private void addTask() {
        System.out.println("\n--- Add Task ---");
        String title = readLine("Title: ");
        String courseName = readLine("Course name: ");
        LocalDate deadline = readDate("Deadline (yyyy-MM-dd): ");

        Task task = new Task(title, deadline, new Course(courseName));
        taskManager.addTask(task);

        System.out.println("Task added!");
    }

    private void editTask() {
        System.out.println("\n--- Edit Task ---");
        if (taskManager.size() == 0) {
            System.out.println("No tasks to edit.");
            return;
        }

        showAllTasks();
        int idx = readInt("Enter task number to edit: ") - 1;

        Task t = taskManager.getTask(idx);
        if (t == null) {
            System.out.println("Task not found.");
            return;
        }

        System.out.println("Leave empty to keep old value.");

        String newTitle = readLine("New title [" + t.getTitle() + "]: ");
        String newCourse = readLine("New course [" + t.getCourse().getCourseName() + "]: ");
        String newDeadlineRaw = readLine("New deadline [" + t.deadlineString() + "] (yyyy-MM-dd): ");

        LocalDate newDeadline = null;
        if (!newDeadlineRaw.trim().isEmpty()) {
            newDeadline = safeParseDate(newDeadlineRaw);
            if (newDeadline == null) {
                System.out.println("Bad date format. Deadline unchanged.");
            }
        }

        Course course = newCourse.trim().isEmpty() ? null : new Course(newCourse);

        boolean ok = taskManager.editTask(idx,
                newTitle.trim().isEmpty() ? null : newTitle,
                newDeadline,
                course);

        System.out.println(ok ? "Task updated!" : "Failed to update task.");
    }

    private void deleteTask() {
        System.out.println("\n--- Delete Task ---");
        if (taskManager.size() == 0) {
            System.out.println("No tasks to delete.");
            return;
        }

        showAllTasks();
        int idx = readInt("Enter task number to delete: ") - 1;

        boolean ok = taskManager.deleteTask(idx);
        System.out.println(ok ? "Task deleted!" : "Task not found.");
    }

    private void markCompleted() {
        System.out.println("\n--- Mark as Completed ---");
        if (taskManager.size() == 0) {
            System.out.println("No tasks.");
            return;
        }

        showAllTasks();
        int idx = readInt("Enter task number to mark done: ") - 1;

        boolean ok = taskManager.markCompleted(idx);
        System.out.println(ok ? "Marked as DONE!" : "Task not found.");
    }

    private void showAllTasks() {
        System.out.println("\n--- All Tasks ---");
        List<Task> tasks = taskManager.getTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ") " + tasks.get(i));
        }
    }

    private void saveNow() {
        fileManager.saveTasks(taskManager.getTasks());
        System.out.println("Saved to file.");
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Enter a number.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            LocalDate d = safeParseDate(s);
            if (d != null) return d;
            System.out.println("Wrong format. Use yyyy-MM-dd (example: 2026-01-23).");
        }
    }

    private LocalDate safeParseDate(String s) {
        try {
            return LocalDate.parse(s.trim());
        } catch (Exception e) {
            return null;
        }
    }

    private void showStatistics() {
        int total = taskManager.size();
        if (total == 0) {
            System.out.println("No tasks yet. Progress: 0%");
            return;
        }

        int completed = taskManager.getCompletedCount();
        int percent = (int) ((double) completed / total * 100);

        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < 10; i++) {
            if (i < percent / 10) bar.append("#");
            else bar.append(".");
        }
        bar.append("]");

        System.out.println("\nSTATISTICS");
        System.out.println("Total Tasks: " + total);
        System.out.println("Completed:   " + completed);
        System.out.println("Left to do:  " + (total - completed));
        System.out.println("Progress:    " + bar + " " + percent + "%");

        if (percent == 100) System.out.println("Great job! All done!");
        else if (percent < 30) System.out.println("Keep working! You can do it!");
    }

    private void showUrgentTasks() {
        System.out.println("\nURGENT TASKS (Due in 3 days or Overdue)");
        List<Task> urgent = taskManager.getUrgentTasks();

        if (urgent.isEmpty()) {
            System.out.println("Relax! Nothing allows immediate attention.");
        } else {
            for (int i = 0; i < urgent.size(); i++) {
                System.out.println("!!! " + urgent.get(i));
            }
        }
    }
}
