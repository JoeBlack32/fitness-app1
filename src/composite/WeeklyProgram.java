package composite;

import java.util.ArrayList;
import java.util.List;

/**
 * ПАТТЕРН: Composite
 * 
 * Контейнер (Composite) - недельная программа, содержит тренировки.
 * Может содержать дочерние элементы и выполнять операции рекурсивно.
 */
public class WeeklyProgram implements WorkoutProgramComponent {
    
    private String name;
    private String description;
    private List<WorkoutProgramComponent> days;
    private int weekNumber;
    
    public WeeklyProgram(String name, String description, int weekNumber) {
        this.name = name;
        this.description = description;
        this.weekNumber = weekNumber;
        this.days = new ArrayList<>();
    }
    
    public WeeklyProgram(int weekNumber, String description) {
        this("Неделя " + weekNumber, description, weekNumber);
    }
    
    @Override
    public void add(WorkoutProgramComponent component) {
        days.add(component);
    }
    
    @Override
    public void remove(WorkoutProgramComponent component) {
        days.remove(component);
    }
    
    @Override
    public List<WorkoutProgramComponent> getChildren() {
        return new ArrayList<>(days);
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public String getDescription() {
        return description;
    }
    
    @Override
    public int getTotalDuration() {
        // Рекурсивно суммируем длительность всех дочерних элементов
        return days.stream()
                   .mapToInt(WorkoutProgramComponent::getTotalDuration)
                   .sum();
    }
    
    @Override
    public int getTotalCalories() {
        // Рекурсивно суммируем калории всех дочерних элементов
        return days.stream()
                   .mapToInt(WorkoutProgramComponent::getTotalCalories)
                   .sum();
    }
    
    @Override
    public int getWorkoutCount() {
        // Рекурсивно считаем количество тренировок
        return days.stream()
                   .mapToInt(WorkoutProgramComponent::getWorkoutCount)
                   .sum();
    }
    
    @Override
    public void display(int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "📗 " + getName() + ": " + description +
                         " (" + getWorkoutCount() + " тренировок, " +
                         getTotalDuration() + " мин)");
        
        // Рекурсивно отображаем дочерние элементы
        for (WorkoutProgramComponent day : days) {
            day.display(depth + 1);
        }
    }
    
    @Override
    public String getInfo() {
        StringBuilder info = new StringBuilder();
        info.append("📗 ").append(name).append("\n");
        info.append("Описание: ").append(description).append("\n");
        info.append("Тренировок: ").append(getWorkoutCount()).append("\n");
        info.append("Длительность: ").append(getTotalDuration()).append(" мин (")
            .append(getTotalDuration() / 60).append("ч ").append(getTotalDuration() % 60).append("м)\n");
        info.append("Калории: ").append(getTotalCalories()).append(" ккал\n");
        info.append("\nСостав:\n");
        
        for (WorkoutProgramComponent day : days) {
            info.append("  • ").append(day.getName()).append("\n");
        }
        
        return info.toString();
    }
    
    public int getWeekNumber() {
        return weekNumber;
    }
}
