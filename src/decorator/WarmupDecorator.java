package decorator;

/**
 * ПАТТЕРН: Decorator
 * 
 * Конкретный декоратор - добавляет разминку к тренировке.
 * Увеличивает длительность на 10 минут и калории на 50 ккал.
 */
public class WarmupDecorator extends WorkoutDecorator {
    
    private static final int WARMUP_DURATION = 10; // минут
    private static final int WARMUP_CALORIES = 50; // ккал
    
    public WarmupDecorator(WorkoutComponent workout) {
        super(workout);
    }
    
    @Override
    public String getName() {
        return "🔥 " + super.getName() + " + Разминка";
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " | Включает 10-минутную разминку для подготовки мышц";
    }
    
    @Override
    public int getDuration() {
        return super.getDuration() + WARMUP_DURATION;
    }
    
    @Override
    public int getCalories() {
        return super.getCalories() + WARMUP_CALORIES;
    }
    
    @Override
    public String getFullInfo() {
        StringBuilder info = new StringBuilder(super.getFullInfo());
        info.append("\n➕ РАЗМИНКА:\n");
        info.append("   • +").append(WARMUP_DURATION).append(" минут\n");
        info.append("   • +").append(WARMUP_CALORIES).append(" ккал\n");
        info.append("   • Динамическая растяжка\n");
        info.append("   • Суставная гимнастика\n");
        return info.toString();
    }
}
