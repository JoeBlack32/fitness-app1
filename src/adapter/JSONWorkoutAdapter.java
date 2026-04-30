package adapter;

import builder.WorkoutBuilder;
import factory.ExerciseFactory;
import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * ПАТТЕРН: Adapter (Адаптер)
 * 
 * Конкретный адаптер для JSON формата.
 * Преобразует JSON данные в наш формат Workout.
 * 
 * Упрощенный парсинг JSON без внешних библиотек (для демонстрации)
 */
public class JSONWorkoutAdapter implements WorkoutImporter {
    
    private ExerciseFactory factory;
    private WorkoutBuilder builder;
    
    public JSONWorkoutAdapter() {
        this.factory = new ExerciseFactory();
        this.builder = new WorkoutBuilder();
    }
    
    @Override
    public List<Workout> importWorkouts(String jsonData) throws Exception {
        System.out.println("📄 JSON АДАПТЕР: Начинаю импорт...");
        
        List<Workout> workouts = new ArrayList<>();
        
        // Упрощенный парсинг JSON (в реальном проекте используйте Jackson/Gson)
        String[] workoutBlocks = jsonData.split("\\{\\s*\"name\"");
        
        for (int i = 1; i < workoutBlocks.length; i++) {
            String block = "{\"name\"" + workoutBlocks[i];
            
            try {
                Workout workout = parseWorkoutFromJSON(block);
                if (workout != null) {
                    workouts.add(workout);
                }
            } catch (Exception e) {
                System.out.println("⚠️ Ошибка парсинга блока: " + e.getMessage());
            }
        }
        
        System.out.println("✅ JSON АДАПТЕР: Импортировано тренировок: " + workouts.size());
        return workouts;
    }
    
    /**
     * Упрощенный парсинг одной тренировки из JSON
     */
    private Workout parseWorkoutFromJSON(String json) {
        // Извлекаем название
        String name = extractValue(json, "name");
        String goal = extractValue(json, "goal");
        
        if (name == null) return null;
        
        builder.reset();
        builder.setName(name);
        builder.setDescription("Импортировано из JSON");
        builder.setGoal(goal != null ? goal : "Импорт");
        
        // Извлекаем упражнения
        String exercisesBlock = extractBlock(json, "exercises");
        if (exercisesBlock != null) {
            parseExercises(exercisesBlock);
        }
        
        return builder.build();
    }
    
    /**
     * Парсинг упражнений из JSON
     */
    private void parseExercises(String exercisesJson) {
        String[] exerciseBlocks = exercisesJson.split("\\{");
        
        for (String block : exerciseBlocks) {
            if (block.trim().isEmpty()) continue;
            
            String exName = extractValue(block, "name");
            String exType = extractValue(block, "type");
            String durationStr = extractValue(block, "duration");
            
            if (exName == null || durationStr == null) continue;
            
            int duration = Integer.parseInt(durationStr);
            Exercise exercise = createExerciseFromJSON(exName, exType, duration);
            builder.addExercise(exercise);
        }
    }
    
    /**
     * Создает упражнение из JSON данных
     */
    private Exercise createExerciseFromJSON(String name, String type, int duration) {
        if (type == null) type = "cardio";
        type = type.toLowerCase();
        
        if (type.contains("cardio")) {
            return factory.createCardioExercise(name, "Импорт из JSON", duration, 5.0);
        } else if (type.contains("strength")) {
            return factory.createStrengthExercise(name, "Импорт из JSON", 3, 10, 50.0, "CHEST");
        } else if (type.contains("yoga") || type.contains("flexibility")) {
            return factory.createYogaExercise(name, "Импорт из JSON", duration, "Средний", "Гибкость");
        } else {
            return factory.createCardioExercise(name, "Импорт из JSON", duration, 5.0);
        }
    }
    
    /**
     * Извлекает значение поля из JSON
     */
    private String extractValue(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*\"";
        int start = json.indexOf(pattern);
        if (start == -1) return null;
        
        start += pattern.length();
        int end = json.indexOf("\"", start);
        if (end == -1) return null;
        
        return json.substring(start, end);
    }
    
    /**
     * Извлекает блок из JSON
     */
    private String extractBlock(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*\\[";
        int start = json.indexOf(pattern);
        if (start == -1) return null;
        
        start = json.indexOf("[", start);
        int end = json.indexOf("]", start);
        if (end == -1) return null;
        
        return json.substring(start + 1, end);
    }
    
    @Override
    public String getFormatName() {
        return "JSON (JavaScript Object Notation)";
    }
    
    @Override
    public boolean supports(String filename) {
        return filename != null && filename.toLowerCase().endsWith(".json");
    }
    
    @Override
    public String[] getSupportedExtensions() {
        return new String[] { ".json" };
    }
    
    /**
     * Генерирует пример JSON для демонстрации
     */
    public static String generateSampleJSON() {
        return "[\n" +
               "  {\n" +
               "    \"name\": \"Кардио сессия\",\n" +
               "    \"goal\": \"Похудение\",\n" +
               "    \"exercises\": [\n" +
               "      {\"name\": \"Бег\", \"type\": \"cardio\", \"duration\": \"30\"},\n" +
               "      {\"name\": \"Велосипед\", \"type\": \"cardio\", \"duration\": \"20\"}\n" +
               "    ]\n" +
               "  },\n" +
               "  {\n" +
               "    \"name\": \"Силовая\",\n" +
               "    \"goal\": \"Масса\",\n" +
               "    \"exercises\": [\n" +
               "      {\"name\": \"Жим лежа\", \"type\": \"strength\", \"duration\": \"20\"},\n" +
               "      {\"name\": \"Приседания\", \"type\": \"strength\", \"duration\": \"15\"}\n" +
               "    ]\n" +
               "  }\n" +
               "]";
    }
}
