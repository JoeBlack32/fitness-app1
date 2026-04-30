package model;

/**
 * Абстрактный базовый класс для всех упражнений
 * Реализует общую логику для всех типов упражнений
 * Наследники будут реализовывать специфичную логику (Template Method в будущем)
 */
public abstract class AbstractExercise implements Exercise {
    
    protected String name;
    protected String description;
    protected ExerciseType type;
    protected int durationMinutes;
    protected int caloriesBurned;
    protected int intensityLevel;
    
    // Конструктор защищен - создание только через наследников
    protected AbstractExercise(String name, String description, ExerciseType type,
                               int durationMinutes, int caloriesBurned, int intensityLevel) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned;
        this.intensityLevel = intensityLevel;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public String getDescription() {
        return description;
    }
    
    @Override
    public ExerciseType getType() {
        return type;
    }
    
    @Override
    public int getDurationMinutes() {
        return durationMinutes;
    }
    
    @Override
    public int getCaloriesBurned() {
        return caloriesBurned;
    }
    
    @Override
    public int getIntensityLevel() {
        return intensityLevel;
    }
    
    @Override
    public String getDetailedInfo() {
        return String.format(
            "📋 %s\n" +
            "Тип: %s\n" +
            "Описание: %s\n" +
            "⏱️ Длительность: %d мин\n" +
            "🔥 Калории: %d ккал\n" +
            "💪 Интенсивность: %d/10",
            name, type.getDisplayName(), description, 
            durationMinutes, caloriesBurned, intensityLevel
        );
    }
    
    /**
     * Клонирование упражнения (паттерн Prototype)
     * Каждый наследник должен реализовать свою версию
     */
    @Override
    public abstract Exercise clone();
    
    @Override
    public String toString() {
        return name + " (" + type.getDisplayName() + ")";
    }
}
