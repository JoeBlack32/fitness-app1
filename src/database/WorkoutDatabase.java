package database;

import model.Exercise;
import model.Workout;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import builder.WorkoutBuilder;

/**
 * База данных для хранения истории тренировок
 * Паттерн: Singleton
 * 
 * Преимущества Singleton:
 * 1. Единственная точка доступа к БД
 * 2. Контроль над созданием соединения
 * 3. Экономия ресурсов (одно соединение)
 * 
 * Использует SQLite - легкая встроенная БД, не требует установки сервера
 */
public class WorkoutDatabase {
    
    // Единственный экземпляр класса (Singleton)
    private static WorkoutDatabase instance;
    
    // Соединение с базой данных
    private Connection connection;
    
    // Имя файла базы данных
    private static final String DB_NAME = "fitness_app.db";
    
    /**
     * Приватный конструктор - запрещает создание экземпляров извне
     * Это ключевая особенность паттерна Singleton
     */
    private WorkoutDatabase() {
        try {
            // Загрузка драйвера SQLite
            Class.forName("org.sqlite.JDBC");
            
            // Создание соединения с БД (файл создастся автоматически)
            connection = DriverManager.getConnection("jdbc:sqlite:" + DB_NAME);
            
            // Создание таблиц при первом запуске
            createTables();
            
            System.out.println("✅ База данных подключена: " + DB_NAME);
            
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("❌ Ошибка подключения к БД: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Получить все тренировки как объекты Workout
     * (для Decorator и других паттернов)
     */
    public List<Workout> getAllWorkouts() {
        List<Workout> workouts = new ArrayList<>();
        String sql = "SELECT * FROM workouts ORDER BY id DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String description = rs.getString("description");
                String goal = rs.getString("goal");
                
                // Получаем упражнения для этой тренировки
                List<Exercise> exercises = getExercisesForWorkout(id);
                
                // Создаем тренировку через Builder
                WorkoutBuilder builder = new WorkoutBuilder();
                builder.setName(name);
                builder.setDescription(description);
                builder.setGoal(goal);
                
                for (Exercise ex : exercises) {
                    builder.addExercise(ex);
                }
                
                workouts.add(builder.build());
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Ошибка при получении тренировок: " + e.getMessage());
        }
        
        return workouts;
    }
    
    /**
     * Получить упражнения для конкретной тренировки (вспомогательный метод)
     */
    private List<Exercise> getExercisesForWorkout(int workoutId) {
        // Этот метод нужно реализовать если его нет
        // Здесь должен быть код для загрузки упражнений из БД
        // Для простоты можно вернуть пустой список или создать заглушки
        return new ArrayList<>();
    }

    /**
     * Получить единственный экземпляр базы данных (Singleton)
     * Это единственный способ получить доступ к БД
     */
    public static synchronized WorkoutDatabase getInstance() {
        if (instance == null) {
            instance = new WorkoutDatabase();
        }
        return instance;
    }
    
    /**
     * Создание таблиц в базе данных
     */
    private void createTables() throws SQLException {
        Statement stmt = connection.createStatement();
        
        // Таблица для тренировок
        String createWorkoutsTable = """
            CREATE TABLE IF NOT EXISTS workouts (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                description TEXT,
                goal TEXT,
                total_duration INTEGER,
                total_calories INTEGER,
                created_date TEXT,
                completed_date TEXT
            )
        """;
        
        // Таблица для упражнений в тренировке
        String createExercisesTable = """
            CREATE TABLE IF NOT EXISTS workout_exercises (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                workout_id INTEGER,
                exercise_name TEXT,
                exercise_type TEXT,
                duration_minutes INTEGER,
                calories_burned INTEGER,
                intensity_level INTEGER,
                FOREIGN KEY (workout_id) REFERENCES workouts(id)
            )
        """;
        
        stmt.execute(createWorkoutsTable);
        stmt.execute(createExercisesTable);
        stmt.close();
        
        System.out.println("✅ Таблицы созданы/проверены");
    }
    
    /**
     * Сохранить тренировку в базу данных
     */
    public void saveWorkout(Workout workout) {
        try {
            // Сохраняем основную информацию о тренировке
            String insertWorkout = """
                INSERT INTO workouts (name, description, goal, total_duration, 
                                     total_calories, created_date, completed_date)
                VALUES (?, ?, ?, ?, ?, ?, ?)
            """;
            
            PreparedStatement pstmt = connection.prepareStatement(insertWorkout, 
                                                                 Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, workout.getName());
            pstmt.setString(2, workout.getDescription());
            pstmt.setString(3, workout.getGoal());
            pstmt.setInt(4, workout.getTotalDuration());
            pstmt.setInt(5, workout.getTotalCalories());
            pstmt.setString(6, workout.getCreatedDate().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            pstmt.setString(7, LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            
            pstmt.executeUpdate();
            
            // Получаем ID созданной тренировки
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int workoutId = rs.getInt(1);
                
                // Сохраняем все упражнения тренировки
                saveExercises(workoutId, workout.getExercises());
                
                System.out.println("✅ Тренировка сохранена: " + workout.getName());
            }
            
            rs.close();
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Ошибка сохранения тренировки: " + e.getMessage());
        }
    }
    
    /**
     * Сохранить упражнения тренировки
     */
    private void saveExercises(int workoutId, List<Exercise> exercises) throws SQLException {
        String insertExercise = """
            INSERT INTO workout_exercises (workout_id, exercise_name, exercise_type, 
                                          duration_minutes, calories_burned, intensity_level)
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        
        PreparedStatement pstmt = connection.prepareStatement(insertExercise);
        
        for (Exercise exercise : exercises) {
            pstmt.setInt(1, workoutId);
            pstmt.setString(2, exercise.getName());
            pstmt.setString(3, exercise.getType().name());
            pstmt.setInt(4, exercise.getDurationMinutes());
            pstmt.setInt(5, exercise.getCaloriesBurned());
            pstmt.setInt(6, exercise.getIntensityLevel());
            pstmt.executeUpdate();
        }
        
        pstmt.close();
    }
    
    /**
     * Получить все тренировки из базы данных
     */
    public List<String> getAllWorkoutsInfo() {
        List<String> workouts = new ArrayList<>();
        
        try {
            String query = "SELECT name, goal, total_duration, total_calories, completed_date FROM workouts ORDER BY id DESC";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                String info = String.format("🏋️ %s | Цель: %s | %d мин | %d ккал | Дата: %s",
                    rs.getString("name"),
                    rs.getString("goal"),
                    rs.getInt("total_duration"),
                    rs.getInt("total_calories"),
                    rs.getString("completed_date").substring(0, 10) // Только дата
                );
                workouts.add(info);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Ошибка получения тренировок: " + e.getMessage());
        }
        
        return workouts;
    }
    
    /**
     * Получить статистику пользователя
     */
    public String getUserStatistics() {
        try {
            String query = """
                SELECT 
                    COUNT(*) as total_workouts,
                    SUM(total_duration) as total_minutes,
                    SUM(total_calories) as total_calories
                FROM workouts
            """;
            
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                int totalWorkouts = rs.getInt("total_workouts");
                int totalMinutes = rs.getInt("total_minutes");
                int totalCalories = rs.getInt("total_calories");
                
                String stats = String.format(
                    "📊 Ваша статистика:\n" +
                    "Всего тренировок: %d\n" +
                    "Всего времени: %d мин (%.1f часов)\n" +
                    "Всего калорий: %d ккал",
                    totalWorkouts, totalMinutes, totalMinutes / 60.0, totalCalories
                );
                
                rs.close();
                stmt.close();
                
                return stats;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Ошибка получения статистики: " + e.getMessage());
        }
        
        return "Нет данных";
    }
    
    /**
     * Закрыть соединение с БД (вызывать при закрытии приложения)
     */
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✅ Соединение с БД закрыто");
            }
        } catch (SQLException e) {
            System.err.println("❌ Ошибка закрытия БД: " + e.getMessage());
        }
    }
}
