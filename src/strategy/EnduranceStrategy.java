package strategy;

import factory.ExerciseFactory;
import model.Exercise;
import java.util.ArrayList;
import java.util.List;

public class EnduranceStrategy implements WorkoutStrategy {
    
    private ExerciseFactory factory;
    
    public EnduranceStrategy() {
        this.factory = new ExerciseFactory();
    }
    
    @Override
    public List<Exercise> generateWorkout(int durationMinutes, String level) {
        List<Exercise> exercises = new ArrayList<>();
        
        switch (level) {
            case "Начинающий":
                exercises.add(factory.createCardioExercise("Бег трусцой", "Кардио", 20, 5.0));
                exercises.add(factory.createCardioExercise("Велосипед", "Кардио", 20, 4.0));
                break;
                
            case "Средний":
                exercises.add(factory.createCardioExercise("Бег", "Длительный", 30, 6.0));
                exercises.add(factory.createCardioExercise("Плавание", "Кардио", 20, 7.0));
                break;
                
            case "Продвинутый":
                exercises.add(factory.createCardioExercise("Бег", "Марафон", 45, 7.0));
                exercises.add(factory.createCardioExercise("Плавание", "Интенсивное", 30, 8.0));
                break;
        }
        
        return exercises;
    }
    
    @Override
    public String getStrategyName() {
        return "Выносливость";
    }
    
    @Override
    public String getDescription() {
        return "Длительные кардио нагрузки для развития выносливости";
    }
    
    @Override
    public int getRecommendedFrequency() {
        return 6;
    }
    
    @Override
    public String getTargetGroup() {
        return "Для развития выносливости";
    }
}
