package decorator;

/**
 * ПАТТЕРН: Decorator
 * 
 * Конкретный декоратор - добавляет заминку к тренировке.
 * Увеличивает длительность на 5 минут и калории на 30 ккал.
 */
public class CooldownDecorator extends WorkoutDecorator {
    
    private static final int COOLDOWN_DURATION = 5; // минут
    private static final int COOLDOWN_CALORIES = 30; // ккал
    
    public CooldownDecorator(WorkoutComponent workout) {
        super(workout);
    }
    
    @Override
    public String getName() {
        return "❄️ " + super.getName() + " + Заминка";
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " | Включает 5-минутную заминку для восстановления";
    }
    
    @Override
    public int getDuration() {
        return super.getDuration() + COOLDOWN_DURATION;
    }
    
    @Override
    public int getCalories() {
        return super.getCalories() + COOLDOWN_CALORIES;
    }
    
    @Override
    public String getFullInfo() {
        StringBuilder info = new StringBuilder(super.getFullInfo());
        info.append("\n➕ ЗАМИНКА:\n");
        info.append("   • +").append(COOLDOWN_DURATION).append(" минут\n");
        info.append("   • +").append(COOLDOWN_CALORIES).append(" ккал\n");
        info.append("   • Статическая растяжка\n");
        info.append("   • Дыхательные упражнения\n");
        return info.toString();
    }
}
