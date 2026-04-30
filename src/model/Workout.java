package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Класс представляет одну тренировку
 * Содержит список упражнений и метаданные
 * Будет использоваться в Builder для создания программ тренировок
 */
public class Workout implements Cloneable {
    
    private String name;
    private String description;
    private List<Exercise> exercises;
    private LocalDateTime createdDate;
    private String goal; // Цель тренировки: "Похудение", "Набор массы", "Выносливость"
    private int totalDuration; // Общая длительность в минутах
    private int totalCalories; // Общее количество калорий
    
    public Workout(String name, String description, String goal) {
        this.name = name;
        this.description = description;
        this.goal = goal;
        this.exercises = new ArrayList<>();
        this.createdDate = LocalDateTime.now();
        this.totalDuration = 0;
        this.totalCalories = 0;
    }
    
    /**
     * Добавить упражнение в тренировку
     */
    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
        recalculateTotals();
    }
    
    /**
     * Удалить упражнение из тренировки
     */
    public void removeExercise(Exercise exercise) {
        exercises.remove(exercise);
        recalculateTotals();
    }
    
    /**
     * Пересчитать общую длительность и калории
     */
    private void recalculateTotals() {
        totalDuration = exercises.stream()
                                .mapToInt(Exercise::getDurationMinutes)
                                .sum();
        totalCalories = exercises.stream()
                                .mapToInt(Exercise::getCaloriesBurned)
                                .sum();
    }
    
    // Геттеры
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public List<Exercise> getExercises() {
        return Collections.unmodifiableList(exercises); // Защита от изменений извне
    }
    
    public String getGoal() {
        return goal;
    }
    
    public int getTotalDuration() {
        return totalDuration;
    }
    
    public int getTotalCalories() {
        return totalCalories;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    
    /**
     * Клонирование тренировки (паттерн Prototype)
     * Создает полную копию тренировки со всеми упражнениями
     */
    @Override
    public Workout clone() {
        Workout cloned = new Workout(this.name + " (копия)", this.description, this.goal);
        for (Exercise exercise : this.exercises) {
            cloned.addExercise(exercise.clone()); // Клонируем каждое упражнение
        }
        return cloned;
    }
    
    @Override
    public String toString() {
        return String.format("%s - %d мин, %d ккал (%d упражнений)", 
                           name, totalDuration, totalCalories, exercises.size());
    }
    
    /**
     * Получить детальную информацию о тренировке
     */
    public String getDetailedInfo() {
        StringBuilder info = new StringBuilder();
        info.append("🏋️ ").append(name).append("\n");
        info.append("📝 ").append(description).append("\n");
        info.append("🎯 Цель: ").append(goal).append("\n");
        info.append("⏱️ Длительность: ").append(totalDuration).append(" мин\n");
        info.append("🔥 Калории: ").append(totalCalories).append(" ккал\n");
        info.append("📊 Упражнений: ").append(exercises.size()).append("\n\n");
        info.append("Упражнения:\n");
        for (int i = 0; i < exercises.size(); i++) {
            info.append(i + 1).append(". ").append(exercises.get(i).toString()).append("\n");
        }
        return info.toString();
    }
}
