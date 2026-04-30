package decorator;

/**
 * ПАТТЕРН: Decorator
 * 
 * Конкретный декоратор - добавляет музыкальный плейлист.
 * Повышает мотивацию и немного увеличивает эффективность.
 */
public class MusicDecorator extends WorkoutDecorator {
    
    private static final double MOTIVATION_MULTIPLIER = 1.1;
    private String playlist;
    
    public MusicDecorator(WorkoutComponent workout, String playlist) {
        super(workout);
        this.playlist = playlist;
    }
    
    public MusicDecorator(WorkoutComponent workout) {
        this(workout, "Энергичная тренировка");
    }
    
    @Override
    public String getName() {
        return "🎵 " + super.getName() + " + Музыка";
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " | С плейлистом: " + playlist;
    }
    
    @Override
    public int getCalories() {
        // Музыка повышает мотивацию и эффективность на 10%
        return (int)(super.getCalories() * MOTIVATION_MULTIPLIER);
    }
    
    @Override
    public double getCost() {
        return super.getCost() + 2.99; // Платный плейлист
    }
    
    @Override
    public String getFullInfo() {
        StringBuilder info = new StringBuilder(super.getFullInfo());
        info.append("\n➕ МУЗЫКАЛЬНЫЙ ПЛЕЙЛИСТ:\n");
        info.append("   • Плейлист: ").append(playlist).append("\n");
        info.append("   • +10% мотивация (").append(getCalories()).append(" ккал)\n");
        info.append("   • Синхронизация с темпом\n");
        info.append("   • Стоимость: $2.99\n");
        return info.toString();
    }
    
    public String getPlaylist() {
        return playlist;
    }
}
