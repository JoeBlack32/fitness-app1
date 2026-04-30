package decorator;

/**
 * ПАТТЕРН: Decorator
 * 
 * Абстрактный декоратор - базовый класс для всех декораторов.
 * Хранит ссылку на декорируемый объект и делегирует ему вызовы.
 */
public abstract class WorkoutDecorator implements WorkoutComponent {
    
    protected WorkoutComponent wrappedWorkout;
    
    public WorkoutDecorator(WorkoutComponent workout) {
        this.wrappedWorkout = workout;
    }
    
    @Override
    public String getName() {
        return wrappedWorkout.getName();
    }
    
    @Override
    public String getDescription() {
        return wrappedWorkout.getDescription();
    }
    
    @Override
    public int getDuration() {
        return wrappedWorkout.getDuration();
    }
    
    @Override
    public int getCalories() {
        return wrappedWorkout.getCalories();
    }
    
    @Override
    public double getCost() {
        return wrappedWorkout.getCost();
    }
    
    @Override
    public String getFullInfo() {
        return wrappedWorkout.getFullInfo();
    }
}
