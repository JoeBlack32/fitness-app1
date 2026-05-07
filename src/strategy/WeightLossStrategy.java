package strategy;

import factory.ExerciseFactory;
import model.Exercise;
import java.util.ArrayList;
import java.util.List;

/**
 * ПАТТЕРН: Strategy
 * 
 * Конкретная стратегия - похудение.
 * Акцент на кардио упражнения с высокой интенсивностью.
 */
public class WeightLossStrategy implements WorkoutStrategy {
    
    private ExerciseFactory factory;
    
    public WeightLossStrategy() {
        this.factory = new ExerciseFactory();
    }
    
    @Override
    public List<Exercise> generateWorkout(int durationMinutes, String level) {
        List<Exercise> exercises = new ArrayList<>();
        
        // Стратегия похудения = больше кардио!
        switch (level) {
            case "Начинающий":
                exercises.add(factory.createCardioExercise("Быстрая ходьба", "Кардио", 15, 4.0));
                exercises.add(factory.createCardioExercise("Велосипед", "Кардио", 15, 5.0));
                exercises.add(factory.createYogaExercise("Растяжка", "Восстановление", 10, "Легкий", "Релаксация"));
                break;
                
            case "Средний":
                exercises.add(factory.createCardioExercise("Бег", "HIIT", 20, 8.0));
                exercises.add(factory.createCardioExercise("Велосипед", "Интервалы", 15, 6.0));
                exercises.add(factory.createCardioExercise("Скакалка", "Кардио", 10, 10.0));
                break;
                
            case "Продвинутый":
                exercises.add(factory.createCardioExercise("Бег", "HIIT спринты", 25, 10.0));
                exercises.add(factory.createCardioExercise("Берпи", "Интервалы", 15, 12.0));
                exercises.add(factory.createCardioExercise("Скакалка", "Двойные прыжки", 15, 11.0));
                break;
        }
        
        return exercises;
    }
    
    @Override
    public String getStrategyName() {
        return "Похудение";
    }
    
    @Override
    public String getDescription() {
        return "Высокоинтенсивные кардио упражнения для максимального жиросжигания";
    }
    
    @Override
    public int getRecommendedFrequency() {
        return 5; // 5 раз в неделю для похудения
    }
    
    @Override
    public String getTargetGroup() {
        return "Для тех, кто хочет снизить вес";
    }
}
