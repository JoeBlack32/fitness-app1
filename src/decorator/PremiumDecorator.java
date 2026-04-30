package decorator;

/**
 * ПАТТЕРН: Decorator
 * 
 * Конкретный декоратор - Premium версия тренировки.
 * Увеличивает эффективность (калории x1.5) и добавляет бонусы.
 */
public class PremiumDecorator extends WorkoutDecorator {
    
    private static final double EFFICIENCY_MULTIPLIER = 1.5;
    private static final double PREMIUM_COST = 9.99; // $ за тренировку
    
    public PremiumDecorator(WorkoutComponent workout) {
        super(workout);
    }
    
    @Override
    public String getName() {
        return "⭐ " + super.getName() + " [PREMIUM]";
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " | Premium: +50% эффективность, персональные рекомендации";
    }
    
    @Override
    public int getCalories() {
        // Увеличиваем эффективность на 50%
        return (int)(super.getCalories() * EFFICIENCY_MULTIPLIER);
    }
    
    @Override
    public double getCost() {
        return super.getCost() + PREMIUM_COST;
    }
    
    @Override
    public String getFullInfo() {
        StringBuilder info = new StringBuilder(super.getFullInfo());
        info.append("\n➕ PREMIUM БОНУСЫ:\n");
        info.append("   • +50% эффективность (").append(getCalories()).append(" ккал)\n");
        info.append("   • Персональные рекомендации\n");
        info.append("   • Видео-инструкции HD\n");
        info.append("   • Трекинг прогресса\n");
        info.append("   • Стоимость: $").append(String.format("%.2f", PREMIUM_COST)).append("\n");
        return info.toString();
    }
}
