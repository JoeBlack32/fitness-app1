package composite;

import model.Workout;

/**
 * ПАТТЕРН: Composite
 * 
 * Лист (Leaf) - одиночная тренировка, не имеет дочерних элементов.
 * Представляет элементарный объект в иерархии.
 */
public class WorkoutItem implements WorkoutProgramComponent {
    
    private Workout workout;
    private String dayLabel; // "День 1", "День 2" и т.д.
    
    public WorkoutItem(Workout workout, String dayLabel) {
        this.workout = workout;
        this.dayLabel = dayLabel;
    }
    
    public WorkoutItem(Workout workout, int dayNumber) {
        this(workout, "День " + dayNumber);
    }
    
    @Override
    public String getName() {
        return dayLabel + ": " + workout.getName();
    }
    
    @Override
    public String getDescription() {
        return workout.getDescription();
    }
    
    @Override
    public int getTotalDuration() {
        return workout.getTotalDuration();
    }
    
    @Override
    public int getTotalCalories() {
        return workout.getTotalCalories();
    }
    
    @Override
    public int getWorkoutCount() {
        return 1;
    }
    
    @Override
    public void display(int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "└─ " + getName() + 
                         " (" + getTotalDuration() + " мин, " + 
                         getTotalCalories() + " ккал)");
    }
    
    @Override
    public String getInfo() {
        StringBuilder info = new StringBuilder();
        info.append(getName()).append("\n");
        info.append("  • Длительность: ").append(getTotalDuration()).append(" мин\n");
        info.append("  • Калории: ").append(getTotalCalories()).append(" ккал\n");
        info.append("  • Упражнений: ").append(workout.getExercises().size()).append("\n");
        return info.toString();
    }
    
    public Workout getWorkout() {
        return workout;
    }
}
