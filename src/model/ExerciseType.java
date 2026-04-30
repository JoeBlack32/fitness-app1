package model;

/**
 * Перечисление типов упражнений
 * Используется в Factory Method для создания разных типов упражнений
 */
public enum ExerciseType {
    CARDIO("Кардио", "Упражнения для сердечно-сосудистой системы"),
    STRENGTH("Силовое", "Упражнения для набора мышечной массы"),
    YOGA("Йога", "Упражнения для гибкости и баланса"),
    STRETCHING("Растяжка", "Упражнения на растяжку мышц"),
    HIIT("HIIT", "Высокоинтенсивные интервальные тренировки");
    
    private final String displayName;
    private final String description;
    
    ExerciseType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getDescription() {
        return description;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
