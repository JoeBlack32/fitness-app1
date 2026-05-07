package state;

public class AdvancedState implements UserState {
    
    @Override
    public void recommendWorkout(UserProfile user) {
        System.out.println("\n💪 Рекомендации для эксперта:");
        System.out.println("  • Длительность: 60-90 минут");
        System.out.println("  • Интенсивность: Высокая");
        System.out.println("  • Частота: 6 раз в неделю");
        System.out.println("  • Фокус: Максимальная производительность");
    }
    
    @Override
    public void handleProgress(UserProfile user, int completed) {
        if (completed >= 100) {
            System.out.println("\n🏆 ЛЕГЕНДА!");
            System.out.println("Ты достиг максимального уровня!");
        }
    }
    
    @Override
    public String getStateName() {
        return "💪 Эксперт";
    }
    
    @Override
    public int getMaxDuration() {
        return 90;
    }
    
    @Override
    public int getMaxIntensity() {
        return 10;
    }
    
    @Override
    public String getAdvice() {
        return "Ты на пике формы! Продолжай поддерживать результат.";
    }
}
