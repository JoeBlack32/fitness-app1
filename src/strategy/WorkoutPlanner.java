package strategy;

import model.Exercise;
import java.util.List;

public class WorkoutPlanner {
    
    private WorkoutStrategy strategy;
    
    public void setStrategy(WorkoutStrategy strategy) {
        this.strategy = strategy;
        System.out.println("📋 Выбрана стратегия: " + strategy.getStrategyName());
    }
    
    public List<Exercise> createWorkout(int duration, String level) {
        if (strategy == null) {
            throw new IllegalStateException("Стратегия не установлена!");
        }
        
        System.out.println("🏃 Создание тренировки по стратегии: " + strategy.getStrategyName());
        System.out.println("   Уровень: " + level);
        System.out.println("   Длительность: " + duration + " мин");
        System.out.println("   Частота: " + strategy.getRecommendedFrequency() + " раз/неделю");
        
        return strategy.generateWorkout(duration, level);
    }
    
    public WorkoutStrategy getStrategy() {
        return strategy;
    }
}
