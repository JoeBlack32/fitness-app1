package model;

/**
 * Группы мышц для силовых тренировок
 * Используется в Factory Method для создания специализированных упражнений
 */
public enum MuscleGroup {
    CHEST("Грудь", "💪"),
    BACK("Спина", "🔙"),
    LEGS("Ноги", "🦵"),
    ARMS("Руки", "💪"),

    // 🔥 ДОБАВИТЬ
    ENDURANCE("Выносливость", "🏃"),
    FLEXIBILITY("Гибкость", "🧘"),
    FULL_BODY("Все тело", "🔥");

    private final String displayName;
    private final String emoji;

    MuscleGroup(String displayName, String emoji) {
        this.displayName = displayName;
        this.emoji = emoji;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getEmoji() {
        return emoji;
    }

    @Override
    public String toString() {
        return emoji + " " + displayName;
    }
}