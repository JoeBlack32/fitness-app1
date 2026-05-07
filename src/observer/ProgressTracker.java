package observer;

import model.Workout;
import java.util.ArrayList;
import java.util.List;

public class ProgressTracker {
    private List<ProgressObserver> observers = new ArrayList<>();
    private int totalWorkouts = 0;
    private int totalCalories = 0;
    
    public void attach(ProgressObserver observer) {
        observers.add(observer);
        System.out.println("📌 Подписан: " + observer.getObserverName());
    }
    
    public void detach(ProgressObserver observer) {
        observers.remove(observer);
        System.out.println("📌 Отписан: " + observer.getObserverName());
    }
    
    public void workoutCompleted(Workout workout) {
        totalWorkouts++;
        totalCalories += workout.getTotalCalories();
        
        System.out.println("\n🔔 Тренировка завершена! Уведомляю наблюдателей...");
        
        ProgressEvent event = new ProgressEvent(totalWorkouts, totalCalories, workout);
        notifyObservers(event);
    }
    
    private void notifyObservers(ProgressEvent event) {
        for (ProgressObserver observer : observers) {
            observer.update(event);
        }
    }
    
    public int getTotalWorkouts() { return totalWorkouts; }
    public int getTotalCalories() { return totalCalories; }
    public List<ProgressObserver> getObservers() { return new ArrayList<>(observers); }
}
