package command;

import model.Exercise;
import java.util.ArrayList;
import java.util.List;

public class WorkoutEditor {
    private List<Exercise> exercises = new ArrayList<>();
    
    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
        System.out.println("✅ Добавлено: " + exercise.getName());
    }
    
    public void removeExercise(Exercise exercise) {
        exercises.remove(exercise);
        System.out.println("❌ Удалено: " + exercise.getName());
    }
    
    public void updateExercise(int index, Exercise newExercise) {
        if (index >= 0 && index < exercises.size()) {
            exercises.set(index, newExercise);
            System.out.println("✏️ Обновлено: " + newExercise.getName());
        }
    }
    
    public List<Exercise> getExercises() {
        return new ArrayList<>(exercises);
    }
    
    public int size() {
        return exercises.size();
    }
}
