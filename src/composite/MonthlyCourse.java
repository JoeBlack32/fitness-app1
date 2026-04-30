package composite;

import java.util.ArrayList;
import java.util.List;

/**
 * ПАТТЕРН: Composite
 * 
 * Контейнер верхнего уровня - месячный курс, содержит недельные программы.
 * Демонстрирует многоуровневую иерархию Composite.
 */
public class MonthlyCourse implements WorkoutProgramComponent {
    
    private String name;
    private String description;
    private List<WorkoutProgramComponent> weeks;
    private String goal; // "Похудение", "Набор массы" и т.д.
    
    public MonthlyCourse(String name, String description, String goal) {
        this.name = name;
        this.description = description;
        this.goal = goal;
        this.weeks = new ArrayList<>();
    }
    
    @Override
    public void add(WorkoutProgramComponent component) {
        weeks.add(component);
    }
    
    @Override
    public void remove(WorkoutProgramComponent component) {
        weeks.remove(component);
    }
    
    @Override
    public List<WorkoutProgramComponent> getChildren() {
        return new ArrayList<>(weeks);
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
        // Рекурсивно суммируем длительность всех недель
        return weeks.stream()
                    .mapToInt(WorkoutProgramComponent::getTotalDuration)
                    .sum();
    }
    
    @Override
    public int getTotalCalories() {
        // Рекурсивно суммируем калории всех недель
        return weeks.stream()
                    .mapToInt(WorkoutProgramComponent::getTotalCalories)
                    .sum();
    }
    
    @Override
    public int getWorkoutCount() {
        // Рекурсивно считаем количество тренировок во всех неделях
        return weeks.stream()
                    .mapToInt(WorkoutProgramComponent::getWorkoutCount)
                    .sum();
    }
    
    @Override
    public void display(int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "📘 КУРС: " + name);
        System.out.println(indent + "   Цель: " + goal);
        System.out.println(indent + "   Недель: " + weeks.size());
        System.out.println(indent + "   Тренировок: " + getWorkoutCount());
        System.out.println(indent + "   Время: " + getTotalDuration() + " мин (" + 
                         getTotalDuration() / 60 + " часов)");
        System.out.println(indent + "   Калории: " + getTotalCalories() + " ккал");
        System.out.println();
        
        // Рекурсивно отображаем все недели
        for (WorkoutProgramComponent week : weeks) {
            week.display(depth + 1);
        }
    }
    
    @Override
    public String getInfo() {
        StringBuilder info = new StringBuilder();
        info.append("📘 КУРС: ").append(name).append("\n");
        info.append("=".repeat(40)).append("\n\n");
        info.append("🎯 Цель: ").append(goal).append("\n");
        info.append("📝 Описание: ").append(description).append("\n\n");
        info.append("📊 СТАТИСТИКА:\n");
        info.append("  • Недель: ").append(weeks.size()).append("\n");
        info.append("  • Тренировок: ").append(getWorkoutCount()).append("\n");
        info.append("  • Длительность: ").append(getTotalDuration()).append(" мин ")
            .append("(≈").append(getTotalDuration() / 60).append(" часов)\n");
        info.append("  • Калории: ").append(getTotalCalories()).append(" ккал\n\n");
        info.append("📅 ПРОГРАММА:\n");
        
        for (int i = 0; i < weeks.size(); i++) {
            WorkoutProgramComponent week = weeks.get(i);
            info.append("\n").append(i + 1).append(". ").append(week.getName()).append("\n");
            info.append("   Тренировок: ").append(week.getWorkoutCount())
                .append(" | ").append(week.getTotalDuration()).append(" мин\n");
        }
        
        return info.toString();
    }
    
    public String getGoal() {
        return goal;
    }
    
    public int getWeekCount() {
        return weeks.size();
    }
}
