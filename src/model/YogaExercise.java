package model;

/**
 * Класс для йоги и растяжки
 * Реализация паттерна Prototype
 */
public class YogaExercise extends AbstractExercise {
    
    private String difficultyLevel; // Уровень сложности (Начальный, Средний, Продвинутый)
    private String focusArea; // Область фокуса (Гибкость, Баланс, Релаксация)
    private boolean requiresEquipment; // Требуется ли оборудование (коврик, блоки)
    
    public YogaExercise(String name, String description, int durationMinutes,
                       int caloriesBurned, int intensityLevel,
                       String difficultyLevel, String focusArea, boolean requiresEquipment) {
        super(name, description, ExerciseType.YOGA, durationMinutes, caloriesBurned, intensityLevel);
        this.difficultyLevel = difficultyLevel;
        this.focusArea = focusArea;
        this.requiresEquipment = requiresEquipment;
    }
    
    public String getDifficultyLevel() {
        return difficultyLevel;
    }
    
    public String getFocusArea() {
        return focusArea;
    }
    
    public boolean isRequiresEquipment() {
        return requiresEquipment;
    }
    
    /**
     * Реализация клонирования для паттерна Prototype
     */
    @Override
    public Exercise clone() {
        return new YogaExercise(
            this.name,
            this.description,
            this.durationMinutes,
            this.caloriesBurned,
            this.intensityLevel,
            this.difficultyLevel,
            this.focusArea,
            this.requiresEquipment
        );
    }
    
    @Override
    public String getDetailedInfo() {
        String equipment = requiresEquipment ? "Да (коврик, блоки)" : "Нет";
        return super.getDetailedInfo() + 
               String.format("\n🧘 Уровень: %s\n🎯 Фокус: %s\n🛠️ Оборудование: %s", 
                            difficultyLevel, focusArea, equipment);
    }
}
