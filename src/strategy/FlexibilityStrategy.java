package strategy;

import factory.ExerciseFactory;
import model.Exercise;
import java.util.ArrayList;
import java.util.List;

public class FlexibilityStrategy implements WorkoutStrategy {
    
    private ExerciseFactory factory;
    
    public FlexibilityStrategy() {
        this.factory = new ExerciseFactory();
    }
    
    @Override
    public List<Exercise> generateWorkout(int durationMinutes, String level) {
        List<Exercise> exercises = new ArrayList<>();
        
        exercises.add(factory.createYogaExercise("Хатха йога", "Гибкость", 30, level, "Баланс"));
        exercises.add(factory.createYogaExercise("Растяжка", "Гибкость", 20, level, "Релаксация"));
        
        return exercises;
    }
    
    @Override
    public String getStrategyName() {
        return "Гибкость";
    }
    
    @Override
    public String getDescription() {
        return "Йога и растяжка для развития гибкости";
    }
    
    @Override
    public int getRecommendedFrequency() {
        return 3;
    }
    
    @Override
    public String getTargetGroup() {
        return "Для гибкости и баланса";
    }
}
