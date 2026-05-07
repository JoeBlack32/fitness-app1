package observer;

public class AchievementNotifier implements ProgressObserver {
    
    @Override
    public void update(ProgressEvent event) {
        checkAchievements(event);
    }
    
    private void checkAchievements(ProgressEvent event) {
        if (event.getTotalWorkouts() == 5) {
            showNotification("🏆 ДОСТИЖЕНИЕ: Первые 5 тренировок!");
        }
        if (event.getTotalWorkouts() == 10) {
            showNotification("🏆 ДОСТИЖЕНИЕ: 10 тренировок выполнено!");
        }
        if (event.getTotalWorkouts() == 25) {
            showNotification("🏆 ДОСТИЖЕНИЕ: 25 тренировок - отличный результат!");
        }
        if (event.getTotalCalories() >= 1000) {
            showNotification("🔥 ДОСТИЖЕНИЕ: 1000 ккал сожжено!");
        }
        if (event.getTotalCalories() >= 5000) {
            showNotification("🔥 ДОСТИЖЕНИЕ: 5000 ккал - невероятно!");
        }
    }
    
    private void showNotification(String message) {
        System.out.println("  → [ДОСТИЖЕНИЯ] " + message);
    }
    
    @Override
    public String getObserverName() {
        return "Отслеживание достижений";
    }
}
