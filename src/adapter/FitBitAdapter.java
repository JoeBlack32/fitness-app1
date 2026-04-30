package adapter;

import builder.WorkoutBuilder;
import factory.ExerciseFactory;
import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * ПАТТЕРН: Adapter (Адаптер)
 * 
 * Адаптер для FitBit API формата.
 * Преобразует данные из формата FitBit в наш формат Workout.
 * 
 * Формат FitBit (упрощенный):
 * activity_type|start_time|duration_min|calories|steps
 */
public class FitBitAdapter implements WorkoutImporter {
    
    private ExerciseFactory factory;
    private WorkoutBuilder builder;
    
    public FitBitAdapter() {
        this.factory = new ExerciseFactory();
        this.builder = new WorkoutBuilder();
    }
    
    @Override
    public List<Workout> importWorkouts(String fitbitData) throws Exception {
        System.out.println("⌚ FITBIT АДАПТЕР: Начинаю импорт...");
        
        List<Workout> workouts = new ArrayList<>();
        String[] lines = fitbitData.trim().split("\n");
        
        if (lines.length == 0) {
            throw new Exception("Пустые данные FitBit");
        }
        
        // Группируем активности по дню
        String currentDay = null;
        WorkoutBuilder currentBuilder = null;
        
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            
            String[] parts = line.split("\\|");
            if (parts.length < 4) continue;
            
            String activityType = parts[0].trim();
            String startTime = parts[1].trim();
            int duration = Integer.parseInt(parts[2].trim());
            int calories = Integer.parseInt(parts[3].trim());
            int steps = parts.length > 4 ? Integer.parseInt(parts[4].trim()) : 0;
            
            // Извлекаем день из времени (упрощенно)
            String day = startTime.split(" ")[0];
            
            // Если новый день - создаем новую тренировку
            if (currentDay == null || !currentDay.equals(day)) {
                if (currentBuilder != null) {
                    workouts.add(currentBuilder.build());
                }
                
                currentDay = day;
                currentBuilder = new WorkoutBuilder();
                currentBuilder.setName("Активность " + day);
                currentBuilder.setDescription("Импорт из FitBit");
                currentBuilder.setGoal("FitBit Sync");
            }
            
            // Создаем упражнение из FitBit активности
            Exercise exercise = createExerciseFromFitBit(activityType, duration, calories, steps);
            currentBuilder.addExercise(exercise);
        }
        
        // Добавляем последнюю тренировку
        if (currentBuilder != null) {
            workouts.add(currentBuilder.build());
        }
        
        System.out.println("✅ FITBIT АДАПТЕР: Импортировано тренировок: " + workouts.size());
        return workouts;
    }
    
    /**
     * Преобразует FitBit активность в наше упражнение
     */
    private Exercise createExerciseFromFitBit(String activityType, int duration, 
                                              int calories, int steps) {
        activityType = activityType.toLowerCase();
        double caloriesPerMin = duration > 0 ? (double) calories / duration : 5.0;
        
        // Маппинг FitBit активностей
        if (activityType.contains("run") || activityType.contains("бег")) {
            return factory.createCardioExercise("Бег (FitBit)", 
                                               "Записано: " + steps + " шагов", 
                                               duration, caloriesPerMin);
        } else if (activityType.contains("walk") || activityType.contains("ходьба")) {
            return factory.createCardioExercise("Ходьба (FitBit)", 
                                               "Записано: " + steps + " шагов", 
                                               duration, caloriesPerMin);
        } else if (activityType.contains("bike") || activityType.contains("велосипед")) {
            return factory.createCardioExercise("Велосипед (FitBit)", 
                                               "Импорт из FitBit", 
                                               duration, caloriesPerMin);
        } else if (activityType.contains("weights") || activityType.contains("силовая")) {
            return factory.createStrengthExercise("Силовая (FitBit)",
                                                 "Импорт из FitBit",
                                                 3, 10, 50.0, "CHEST");
        } else if (activityType.contains("yoga") || activityType.contains("йога")) {
            return factory.createYogaExercise("Йога (FitBit)", 
                                             "Импорт из FitBit", 
                                             duration, "Средний", "Релаксация");
        } else {
            // По умолчанию - общая активность
            return factory.createCardioExercise(activityType + " (FitBit)", 
                                               "Импорт из FitBit", 
                                               duration, caloriesPerMin);
        }
    }
    
    @Override
    public String getFormatName() {
        return "FitBit Activity Export";
    }
    
    @Override
    public boolean supports(String filename) {
        return filename != null && 
               (filename.toLowerCase().endsWith(".fitbit") || 
                filename.toLowerCase().contains("fitbit"));
    }
    
    @Override
    public String[] getSupportedExtensions() {
        return new String[] { ".fitbit", ".fb", ".txt" };
    }
    
    /**
     * Генерирует пример FitBit данных для демонстрации
     */
    public static String generateSampleFitBit() {
        StringBuilder fb = new StringBuilder();
        fb.append("# FitBit Activity Export\n");
        fb.append("# Format: activity_type|start_time|duration_min|calories|steps\n");
        fb.append("Run|2024-01-15 07:00|30|250|4500\n");
        fb.append("Walk|2024-01-15 12:30|15|80|2000\n");
        fb.append("Weights|2024-01-15 18:00|45|180|0\n");
        fb.append("Run|2024-01-16 07:00|35|280|5000\n");
        fb.append("Yoga|2024-01-16 19:00|30|120|0\n");
        return fb.toString();
    }
}
