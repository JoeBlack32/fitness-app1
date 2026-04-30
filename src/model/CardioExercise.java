package model;

/**
 * Класс для кардио-упражнений
 * Реализация паттерна Prototype - можно клонировать готовые упражнения
 */
public class CardioExercise extends AbstractExercise {
    
    private double distanceKm; // Дистанция для кардио
    private int heartRateTarget; // Целевой пульс
    
    public CardioExercise(String name, String description, int durationMinutes,
                          int caloriesBurned, int intensityLevel, 
                          double distanceKm, int heartRateTarget) {
        super(name, description, ExerciseType.CARDIO, durationMinutes, caloriesBurned, intensityLevel);
        this.distanceKm = distanceKm;
        this.heartRateTarget = heartRateTarget;
    }
    
    public double getDistanceKm() {
        return distanceKm;
    }
    
    public int getHeartRateTarget() {
        return heartRateTarget;
    }
    
    /**
     * Реализация клонирования для паттерна Prototype
     * Создает полную копию упражнения
     */
    @Override
    public Exercise clone() {
        return new CardioExercise(
            this.name,
            this.description,
            this.durationMinutes,
            this.caloriesBurned,
            this.intensityLevel,
            this.distanceKm,
            this.heartRateTarget
        );
    }
    
    @Override
    public String getDetailedInfo() {
        return super.getDetailedInfo() + 
               String.format("\n🏃 Дистанция: %.1f км\n❤️ Целевой пульс: %d уд/мин", 
                            distanceKm, heartRateTarget);
    }
}
