package state;

public class IntermediateState implements UserState {
    
    @Override
    public void recommendWorkout(UserProfile user) {
        System.out.println("\n🏃 Рекомендации для продвинутого:");
        System.out.println("  • Длительность: 45-60 минут");
        System.out.println("  • Интенсивность: Средняя");
        System.out.println("  • Частота: 4-5 раз в неделю");
        System.out.println("  • Фокус: Прогрессия нагрузки");
    }

    @Override
    public void handleProgress(UserProfile user, int completed) {
        if (completed >= 30) {
            System.out.println("\n🎉 ПОВЫШЕНИЕ УРОВНЯ!");
            System.out.println("Продвинутый → Эксперт");
            user.setState(new AdvancedState());
        }
    }
    
    @Override
    public String getStateName() {
        return "🏃 Продвинутый";
    }
    
    @Override
    public int getMaxDuration() {
        return 60;
    }
    
    @Override
    public int getMaxIntensity() {
        return 7;
    }
    
    @Override
    public String getAdvice() {
        return "Увеличивай интенсивность постепенно. Следи за восстановлением.";
    }
}
