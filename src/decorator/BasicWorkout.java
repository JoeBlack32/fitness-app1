package decorator;

import model.Workout;

/**
 * ПАТТЕРН: Decorator
 * 
 * Конкретный компонент - базовая тренировка без улучшений.
 * Это объект, который будем "украшать" декораторами.
 */
public class BasicWorkout implements WorkoutComponent {
    
    private Workout workout;
    
    public BasicWorkout(Workout workout) {
        this.workout = workout;
    }
    
    @Override
    public String getName() {
        return workout.getName();
    }
    
    @Override
    public String getDescription() {
        return workout.getDescription();
    }
    
    @Override
    public int getDuration() {
        return workout.getTotalDuration();
    }
    
    @Override
    public int getCalories() {
        return workout.getTotalCalories();
    }
    
    @Override
    public double getCost() {
        return 0.0; // Базовая тренировка бесплатна
    }
    
    @Override
    public String getFullInfo() {
        StringBuilder info = new StringBuilder();
        info.append("📋 ").append(getName()).append("\n");
        info.append("⏱️ Длительность: ").append(getDuration()).append(" мин\n");
        info.append("🔥 Калории: ").append(getCalories()).append(" ккал\n");
        info.append("💰 Стоимость: Бесплатно\n");
        return info.toString();
    }
    
    public Workout getWorkout() {
        return workout;
    }
}
