package state;

public class UserProfile {
    private String name;
    private int completedWorkouts;
    private UserState currentState;
    
    public UserProfile(String name) {
        this.name = name;
        this.completedWorkouts = 0;
        this.currentState = new BeginnerState();
        System.out.println("👤 Создан профиль: " + name);
        System.out.println("Начальный уровень: " + currentState.getStateName());
    }
    
    public void setState(UserState state) {
        this.currentState = state;
        System.out.println("📊 Текущий уровень: " + state.getStateName());
    }
    
    public void completeWorkout() {
        completedWorkouts++;
        System.out.println("\n✅ Тренировка #" + completedWorkouts + " завершена!");
        currentState.handleProgress(this, completedWorkouts);
    }
    
    public void getRecommendations() {
        currentState.recommendWorkout(this);
    }
    
    public int getMaxWorkoutDuration() {
        return currentState.getMaxDuration();
    }
    
    public String getAdvice() {
        return currentState.getAdvice();
    }
    
    public String getName() {
        return name;
    }
    
    public int getCompletedWorkouts() {
        return completedWorkouts;
    }
    
    public UserState getCurrentState() {
        return currentState;
    }
}
