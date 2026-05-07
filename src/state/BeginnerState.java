package state;

public class BeginnerState implements UserState {
    
    @Override
    public void recommendWorkout(UserProfile user) {
        System.out.println("\n🌱 Рекомендации для новичка:");
        System.out.println("  • Длительность: 20-30 минут");
        System.out.println("  • Интенсивность: Низкая");
        System.out.println("  • Частота: 3 раза в неделю");
        System.out.println("  • Фокус: Освоение техники");
    }
    
    @Override
    public void handleProgress(UserProfile user, int completed) {
        if (completed >= 10) {
            System.out.println("\n🎉 ПОВЫШЕНИЕ УРОВНЯ!");
            System.out.println("Новичок → Продвинутый");
            user.setState(new IntermediateState());
        }
    }
    
    @Override
    public String getStateName() {
        return "🌱 Новичок";
    }
    
    @Override
    public int getMaxDuration() {
        return 30;
    }
    
    @Override
    public int getMaxIntensity() {
        return 3; 
    }
    
    @Override
    public String getAdvice() {
        return "Не перегружайся! Начни с малого и постепенно увеличивай нагрузку.";
    }
}
