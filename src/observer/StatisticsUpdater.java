package observer;

public class StatisticsUpdater implements ProgressObserver {
    
    @Override
    public void update(ProgressEvent event) {
        updateStatistics(event);
    }
    
    private void updateStatistics(ProgressEvent event) {
        System.out.println("  → [СТАТИСТИКА] Обновлена:");
        System.out.println("     • Всего тренировок: " + event.getTotalWorkouts());
        System.out.println("     • Всего калорий: " + event.getTotalCalories() + " ккал");
        System.out.println("     • Средняя длительность: " + 
            (event.getTotalWorkouts() > 0 ? event.getLastWorkout().getTotalDuration() : 0) + " мин");
    }
    
    @Override
    public String getObserverName() {
        return "Обновление статистики";
    }
}
