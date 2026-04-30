package composite;

import java.util.List;

public interface WorkoutProgramComponent {
    
    
    String getName();
    
    

    String getDescription();
    

    int getTotalDuration();
    
    
    int getTotalCalories();
    
    
    int getWorkoutCount();
    
    
    void display(int depth);
    
    
    String getInfo();
    
    /**
     * Добавить дочерний элемент (для Composite)
     * Листья могут бросить исключение
     */
    default void add(WorkoutProgramComponent component) {
        throw new UnsupportedOperationException("Операция не поддерживается");
    }
    
    /**
     * Удалить дочерний элемент (для Composite)
     */
    default void remove(WorkoutProgramComponent component) {
        throw new UnsupportedOperationException("Операция не поддерживается");
    }
    
    /**
     * Получить дочерние элементы (для Composite)
     */
    default List<WorkoutProgramComponent> getChildren() {
        throw new UnsupportedOperationException("Операция не поддерживается");
    }
}
