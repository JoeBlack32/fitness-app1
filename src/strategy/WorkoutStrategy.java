package strategy;

import model.Exercise;
import java.util.List;

/**
 * ПАТТЕРН: Strategy (Стратегия)
 * 
 * Интерфейс стратегии - определяет общий интерфейс для всех алгоритмов.
 * Позволяет выбирать алгоритм создания тренировки во время выполнения.
 */
public interface WorkoutStrategy {
    
    /**
     * Генерирует набор упражнений по стратегии
     */
    List<Exercise> generateWorkout(int durationMinutes, String level);
    
    /**
     * Название стратегии
     */
    String getStrategyName();
    
    /**
     * Описание стратегии
     */
    String getDescription();
    
    /**
     * Рекомендованная частота тренировок в неделю
     */
    int getRecommendedFrequency();
    
    /**
     * Целевая группа пользователей
     */
    String getTargetGroup();
}
