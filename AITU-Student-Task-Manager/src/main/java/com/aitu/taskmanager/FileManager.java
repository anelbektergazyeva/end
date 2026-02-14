package com.aitu.taskmanager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final String url = "jdbc:postgresql://localhost:5432/task_db";
    private final String user = "postgres";
    private final String password = "Anel2007"; // Твой пароль


    public FileManager(String filePath) { }

    public void saveTasks(List<Task> tasks) {
        String clearSql = "TRUNCATE TABLE tasks RESTART IDENTITY"; // Очистить таблицу
        String insertSql = "INSERT INTO tasks (title, deadline, is_completed, course_name) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(clearSql);
            }

            if (tasks == null || tasks.isEmpty()) return;

            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                for (Task t : tasks) {
                    pstmt.setString(1, t.getTitle());
                    pstmt.setDate(2, Date.valueOf(t.getDeadline()));
                    pstmt.setBoolean(3, t.isCompleted());
                    pstmt.setString(4, t.getCourse().getCourseName());

                    pstmt.addBatch();
                }
                pstmt.executeBatch();
            }
        } catch (SQLException e) {
            System.out.println("Database save error: " + e.getMessage());
        }
    }

    public List<Task> loadTasks() {
        List<Task> result = new ArrayList<>();
        String query = "SELECT title, deadline, is_completed, course_name FROM tasks";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String title = rs.getString("title");
                LocalDate deadline = rs.getDate("deadline").toLocalDate();
                boolean completed = rs.getBoolean("is_completed");
                String courseName = rs.getString("course_name");


                Task task = new Task(title, deadline, new Course(courseName));
                task.setCompleted(completed);
                result.add(task);
            }
        } catch (SQLException e) {
            System.out.println("Database save error: " + e.getMessage());
        }

        return result;
    }
}