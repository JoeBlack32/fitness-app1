package state;

public interface UserState {
    void recommendWorkout(UserProfile user);
    void handleProgress(UserProfile user, int completedWorkouts);
    String getStateName();
    int getMaxDuration();
    int getMaxIntensity();
    String getAdvice();
}
