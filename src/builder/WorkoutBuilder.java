package builder;

import model.Exercise;
import model.Workout;
import factory.ExerciseFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Builder для создания программ тренировок
 * Паттерн: Builder
 * 
 * Преимущества Builder:
 * 1. Пошаговое создание сложных объектов
 * 2. Один и тот же процесс создания, разные представления
 * 3. Читаемый и понятный код (fluent interface)
 * 4. Валидация на этапе создания
 * 
 * Позволяет создавать тренировки с разными параметрами:
 * - Цель (похудение, масса, выносливость)
 * - Уровень сложности
 * - Продолжительность
 * - Типы упражнений
 */
public class WorkoutBuilder {
    
    // Параметры для построения тренировки
    private String workoutName;
    private String workoutDescription;
    private String goal;
    private int targetDuration; // Целевая продолжительность в минутах
    private String difficultyLevel; // "Легкий", "Средний", "Тяжелый"
    private List<Exercise> exercises;
    
    // Фабрика для создания упражнений
    private ExerciseFactory exerciseFactory;
    
    /**
     * Конструктор Builder
     */
    public WorkoutBuilder() {
        this.exercises = new ArrayList<>();
        this.exerciseFactory = new ExerciseFactory();
        // Значения по умолчанию
        this.workoutName = "Моя тренировка";
        this.workoutDescription = "Персональная программа тренировок";
        this.goal = "Общая физическая подготовка";
        this.targetDuration = 60;
        this.difficultyLevel = "Средний";
    }
    
    /**
     * Установить название тренировки
     * Fluent interface - возвращаем this для цепочки вызовов
     */
    public WorkoutBuilder setName(String name) {
        this.workoutName = name;
        return this;
    }
    
    /**
     * Установить описание тренировки
     */
    public WorkoutBuilder setDescription(String description) {
        this.workoutDescription = description;
        return this;
    }
    
    /**
     * Установить цель тренировки
     */
    public WorkoutBuilder setGoal(String goal) {
        this.goal = goal;
        return this;
    }
    
    /**
     * Установить целевую продолжительность
     */
    public WorkoutBuilder setTargetDuration(int minutes) {
        this.targetDuration = minutes;
        return this;
    }
    
    /**
     * Установить уровень сложности
     */
    public WorkoutBuilder setDifficultyLevel(String level) {
        this.difficultyLevel = level;
        return this;
    }
    
    /**
     * Добавить упражнение вручную
     */
    public WorkoutBuilder addExercise(Exercise exercise) {
        this.exercises.add(exercise);
        return this;
    }
    
    /**
     * Добавить предустановленное упражнение по названию
     */
    public WorkoutBuilder addPresetExercise(String presetName) {
        Exercise exercise = exerciseFactory.createPresetExercise(presetName);
        this.exercises.add(exercise);
        return this;
    }
    
    /**
     * Автоматически заполнить тренировку упражнениями на основе цели
     * Это демонстрирует мощь Builder - сложная логика инкапсулирована
     */
    public WorkoutBuilder autoFillByGoal() {
        exercises.clear(); // Очищаем текущие упражнения
        
        switch (goal.toLowerCase()) {
            case "похудение":
                // Для похудения - больше кардио
                addPresetExercise("бег");
                addPresetExercise("велосипед");
                addPresetExercise("плавание");
                addPresetExercise("йога для релаксации");
                break;
                
            case "набор массы":
                // Для массы - силовые упражнения
                addPresetExercise("жим лежа");
                addPresetExercise("приседания");
                addPresetExercise("подтягивания");
                addPresetExercise("бег"); // Легкая разминка
                break;
                
            case "выносливость":
                // Для выносливости - микс кардио и силовых
                addPresetExercise("бег");
                addPresetExercise("велосипед");
                addPresetExercise("приседания");
                addPresetExercise("виньяса");
                break;
                
            default:
                // Общая тренировка
                addPresetExercise("бег");
                addPresetExercise("приседания");
                addPresetExercise("хатха йога");
                break;
        }
        
        return this;
    }
    
    /**
     * Автоматически заполнить по уровню сложности и длительности
     */
    public WorkoutBuilder autoFillByDifficulty() {
        exercises.clear();
        
        switch (difficultyLevel.toLowerCase()) {
            case "легкий":
                // Легкие упражнения
                addPresetExercise("йога для релаксации");
                addPresetExercise("бег");
                break;
                
            case "средний":
                // Средние упражнения
                addPresetExercise("бег");
                addPresetExercise("приседания");
                addPresetExercise("хатха йога");
                break;
                
            case "тяжелый":
                // Интенсивные упражнения
                addPresetExercise("велосипед");
                addPresetExercise("жим лежа");
                addPresetExercise("подтягивания");
                addPresetExercise("виньяса");
                break;
        }
        
        return this;
    }
    
    /**
     * Добавить разминку
     */
    public WorkoutBuilder addWarmup() {
        Exercise warmup = exerciseFactory.createYogaExercise(
            "Разминка", 
            "Легкая растяжка перед тренировкой", 
            10, 
            "Начальный", 
            "Разминка"
        );
        exercises.add(0, warmup); // Добавляем в начало
        return this;
    }
    
    /**
     * Добавить заминку
     */
    public WorkoutBuilder addCooldown() {
        Exercise cooldown = exerciseFactory.createYogaExercise(
            "Заминка", 
            "Растяжка после тренировки", 
            10, 
            "Начальный", 
            "Релаксация"
        );
        exercises.add(cooldown); // Добавляем в конец
        return this;
    }
    
    /**
     * Валидация тренировки
     */
    private void validate() {
        if (exercises.isEmpty()) {
            throw new IllegalStateException("Тренировка должна содержать хотя бы одно упражнение!");
        }
        if (workoutName == null || workoutName.trim().isEmpty()) {
            throw new IllegalStateException("Название тренировки не может быть пустым!");
        }
    }
    
    /**
     * Построить тренировку (финальный метод)
     * Возвращает готовый объект Workout
     */
    public Workout build() {
        validate(); // Проверяем корректность
        
        Workout workout = new Workout(workoutName, workoutDescription, goal);
        
        // Добавляем все упражнения
        for (Exercise exercise : exercises) {
            workout.addExercise(exercise);
        }
        
        return workout;
    }
    
    /**
     * Сбросить Builder для создания новой тренировки
     */
    public WorkoutBuilder reset() {
        this.exercises.clear();
        this.workoutName = "Моя тренировка";
        this.workoutDescription = "Персональная программа тренировок";
        this.goal = "Общая физическая подготовка";
        this.targetDuration = 60;
        this.difficultyLevel = "Средний";
        return this;
    }
    
    /**
     * Получить текущее количество упражнений
     */
    public int getExerciseCount() {
        return exercises.size();
    }
    
    /**
     * Получить текущую продолжительность
     */
    public int getCurrentDuration() {
        return exercises.stream()
                       .mapToInt(Exercise::getDurationMinutes)
                       .sum();
    }
}
