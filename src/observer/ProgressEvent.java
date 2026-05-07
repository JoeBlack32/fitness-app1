package observer;

import model.Workout;

public class ProgressEvent {
    private int totalWorkouts;
    private int totalCalories;
    private Workout lastWorkout;
    
    public ProgressEvent(int totalWorkouts, int totalCalories, Workout lastWorkout) {
        this.totalWorkouts = totalWorkouts;
        this.totalCalories = totalCalories;
        this.lastWorkout = lastWorkout;
    }
    
    public int getTotalWorkouts() { return totalWorkouts; }
    public int getTotalCalories() { return totalCalories; }
    public Workout getLastWorkout() { return lastWorkout; }
}
