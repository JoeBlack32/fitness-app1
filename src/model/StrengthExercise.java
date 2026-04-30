package model;

/**
 * Класс для силовых упражнений
 * Реализация паттерна Prototype
 */
public class StrengthExercise extends AbstractExercise {
    
    private int sets; // Количество подходов
    private int reps; // Количество повторений
    private double weightKg; // Вес в килограммах
    private String muscleGroup; // Группа мышц
    
    public StrengthExercise(String name, String description, int durationMinutes,
                           int caloriesBurned, int intensityLevel,
                           int sets, int reps, double weightKg, String muscleGroup) {
        super(name, description, ExerciseType.STRENGTH, durationMinutes, caloriesBurned, intensityLevel);
        this.sets = sets;
        this.reps = reps;
        this.weightKg = weightKg;
        this.muscleGroup = muscleGroup;
    }
    
    public int getSets() {
        return sets;
    }
    
    public int getReps() {
        return reps;
    }
    
    public double getWeightKg() {
        return weightKg;
    }
    
    public String getMuscleGroup() {
        return muscleGroup;
    }
    
    /**
     * Реализация клонирования для паттерна Prototype
     */
    @Override
    public Exercise clone() {
        return new StrengthExercise(
            this.name,
            this.description,
            this.durationMinutes,
            this.caloriesBurned,
            this.intensityLevel,
            this.sets,
            this.reps,
            this.weightKg,
            this.muscleGroup
        );
    }
    
    @Override
    public String getDetailedInfo() {
        return super.getDetailedInfo() + 
               String.format("\n🏋️ Подходы: %d\n🔢 Повторения: %d\n⚖️ Вес: %.1f кг\n💪 Группа мышц: %s", 
                            sets, reps, weightKg, muscleGroup);
    }
}
