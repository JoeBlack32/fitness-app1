package observer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class WorkoutLogger implements ProgressObserver {
    
    @Override
    public void update(ProgressEvent event) {
        logWorkout(event);
    }
    
    private void logWorkout(ProgressEvent event) {
        LocalDateTime now = LocalDateTime.now();
        String timestamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        
        System.out.println("  → [ЖУРНАЛ] " + timestamp + " - " + 
            event.getLastWorkout().getName() + " завершена");
    }
    
    @Override
    public String getObserverName() {
        return "Журнал тренировок";
    }
}
