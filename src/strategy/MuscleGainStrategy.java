package strategy;

import factory.ExerciseFactory;
import model.Exercise;
import java.util.ArrayList;
import java.util.List;

public class MuscleGainStrategy implements WorkoutStrategy {
    
    private ExerciseFactory factory;
    
    public MuscleGainStrategy() {
        this.factory = new ExerciseFactory();
    }
    
    @Override
    public List<Exercise> generateWorkout(int durationMinutes, String level) {
        List<Exercise> exercises = new ArrayList<>();
        
        // Стратегия набора массы = силовые упражнения!
        switch (level) {
            case "Начинающий":
                exercises.add(factory.createStrengthExercise("Отжимания", "Грудь", 3, 10, 0.0, "CHEST"));
                exercises.add(factory.createStrengthExercise("Приседания", "Ноги", 3, 12, 20.0, "LEGS"));
                exercises.add(factory.createStrengthExercise("Планка", "Кор", 3, 8, 0.0, "ABS"));
                break;
                
            case "Средний":
                exercises.add(factory.createStrengthExercise("Жим лежа", "Грудь", 4, 10, 60.0, "CHEST"));
                exercises.add(factory.createStrengthExercise("Приседания со штангой", "Ноги", 4, 8, 80.0, "LEGS"));
                exercises.add(factory.createStrengthExercise("Тяга штанги", "Спина", 4, 10, 70.0, "BACK"));
                break;
                
            case "Продвинутый":
                exercises.add(factory.createStrengthExercise("Жим лежа", "Грудь", 5, 8, 100.0, "CHEST"));
                exercises.add(factory.createStrengthExercise("Становая тяга", "Спина/Ноги", 5, 6, 120.0, "FULL_BODY"));
                exercises.add(factory.createStrengthExercise("Приседания", "Ноги", 5, 8, 100.0, "LEGS"));
                break;
        }
        
        return exercises;
    }
    
    @Override
    public String getStrategyName() {
        return "Набор массы";
    }
    
    @Override
    public String getDescription() {
        return "Силовые упражнения с прогрессивной нагрузкой для роста мышц";
    }
    
    @Override
    public int getRecommendedFrequency() {
        return 4; // 4 раза в неделю
    }
    
    @Override
    public String getTargetGroup() {
        return "Для роста мышечной массы";
    }
}
