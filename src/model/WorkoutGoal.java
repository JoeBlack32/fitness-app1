package model;

/**
 * Типы целей тренировки
 */
public enum WorkoutGoal {
    WEIGHT_LOSS("Похудение", "🔥", "Кардио тренировка для сжигания жира"),
    MUSCLE_GAIN("Набор массы", "💪", "Силовая тренировка для роста мышц"),
    ENDURANCE("Выносливость", "🏃", "Тренировка на выносливость"),
    FLEXIBILITY("Гибкость", "🧘", "Тренировка на гибкость"),
    MAINTENANCE("Поддержка формы", "⚡", "Сбалансированная тренировка");
    
    private final String displayName;
    private final String emoji;
    private final String description;
    
    WorkoutGoal(String displayName, String emoji, String description) {
        this.displayName = displayName;
        this.emoji = emoji;
        this.description = description;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getEmoji() {
        return emoji;
    }
    
    public String getDescription() {
        return description;
    }
    
    @Override
    public String toString() {
        return emoji + " " + displayName;
    }
}
