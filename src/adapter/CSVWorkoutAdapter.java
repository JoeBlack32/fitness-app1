package adapter;

import builder.WorkoutBuilder;
import factory.ExerciseFactory;
import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * ПАТТЕРН: Adapter (Адаптер)
 * 
 * Конкретный адаптер для CSV формата.
 * Преобразует CSV данные в наш формат Workout.
 * 
 * Формат CSV:
 * workout_name;exercise_name;exercise_type;duration;calories
 */
public class CSVWorkoutAdapter implements WorkoutImporter {
    
    private ExerciseFactory factory;
    private WorkoutBuilder builder;
    
    public CSVWorkoutAdapter() {
        this.factory = new ExerciseFactory();
        this.builder = new WorkoutBuilder();
    }
    
    @Override
    public List<Workout> importWorkouts(String csvData) throws Exception {
        System.out.println("📄 CSV АДАПТЕР: Начинаю импорт...");
        
        List<Workout> workouts = new ArrayList<>();
        String[] lines = csvData.trim().split("\n");
        
        if (lines.length == 0) {
            throw new Exception("Пустой CSV файл");
        }
        
        // Пропускаем заголовок если есть
        int startLine = lines[0].contains("workout_name") ? 1 : 0;
        
        String currentWorkoutName = null;
        WorkoutBuilder currentBuilder = new WorkoutBuilder();
        
        for (int i = startLine; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.isEmpty()) continue;
            
            String[] parts = line.split(";");
            if (parts.length < 5) {
                System.out.println("⚠️ Пропускаю некорректную строку: " + line);
                continue;
            }
            
            String workoutName = parts[0].trim();
            String exerciseName = parts[1].trim();
            String exerciseType = parts[2].trim();
            int duration = Integer.parseInt(parts[3].trim());
            double calories = Double.parseDouble(parts[4].trim());
            
            // Если началась новая тренировка
            if (currentWorkoutName == null || !currentWorkoutName.equals(workoutName)) {
                // Сохраняем предыдущую
                if (currentWorkoutName != null) {
                    workouts.add(currentBuilder.build());
                }
                
                // Начинаем новую
                currentWorkoutName = workoutName;
                currentBuilder = new WorkoutBuilder();
                currentBuilder.setName(workoutName);
                currentBuilder.setDescription("Импортировано из CSV");
                currentBuilder.setGoal("Импорт");
            }
            
            // Создаем упражнение через Factory
            Exercise exercise = createExerciseFromCSV(exerciseName, exerciseType, duration, calories);
            currentBuilder.addExercise(exercise);
        }
        
        // Добавляем последнюю тренировку
        if (currentWorkoutName != null) {
            workouts.add(currentBuilder.build());
        }
        
        System.out.println("✅ CSV АДАПТЕР: Импортировано тренировок: " + workouts.size());
        return workouts;
    }
    
    /**
     * Создает упражнение из CSV данных через Factory
     */
    private Exercise createExerciseFromCSV(String name, String type, int duration, double caloriesPerMin) {
        type = type.toLowerCase();
        
        if (type.contains("cardio") || type.contains("кардио")) {
            return factory.createCardioExercise(name, "Импорт из CSV", duration, caloriesPerMin);
        } else if (type.contains("strength") || type.contains("силов")) {
            return factory.createStrengthExercise(name, "Импорт из CSV",
                                                 3, 10, 50.0, "CHEST");
        } else if (type.contains("yoga") || type.contains("йога") || type.contains("flexibility")) {
            return factory.createYogaExercise(name, "Импорт из CSV", duration, "Средний", "Гибкость");
        } else {
            // По умолчанию - кардио
            return factory.createCardioExercise(name, "Импорт из CSV", duration, caloriesPerMin);
        }
    }
    
    @Override
    public String getFormatName() {
        return "CSV (Comma-Separated Values)";
    }
    
    @Override
    public boolean supports(String filename) {
        return filename != null && filename.toLowerCase().endsWith(".csv");
    }
    
    @Override
    public String[] getSupportedExtensions() {
        return new String[] { ".csv", ".txt" };
    }
    
    /**
     * Генерирует пример CSV для демонстрации
     */
    public static String generateSampleCSV() {
        StringBuilder csv = new StringBuilder();
        csv.append("workout_name;exercise_name;exercise_type;duration;calories\n");
        csv.append("Утренняя пробежка;Легкий бег;Cardio;30;8.0\n");
        csv.append("Утренняя пробежка;Растяжка;Yoga;10;3.0\n");
        csv.append("Силовая тренировка;Жим лежа;Strength;20;6.0\n");
        csv.append("Силовая тренировка;Приседания;Strength;15;7.0\n");
        csv.append("Вечерняя йога;Асаны;Yoga;45;4.0\n");
        return csv.toString();
    }
}
