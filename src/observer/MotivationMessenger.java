package observer;

public class MotivationMessenger implements ProgressObserver {
    
    private String[] messages = {
        "💪 Отличная работа! Продолжай в том же духе!",
        "🔥 Ты на верном пути к своей цели!",
        "⭐ Каждая тренировка делает тебя сильнее!",
        "🎯 Ещё один шаг к идеальной форме!",
        "💯 Супер! Так держать!"
    };
    
    @Override
    public void update(ProgressEvent event) {
        sendMotivation(event);
    }
    
    private void sendMotivation(ProgressEvent event) {
        int index = event.getTotalWorkouts() % messages.length;
        System.out.println("  → [МОТИВАЦИЯ] " + messages[index]);
    }
    
    @Override
    public String getObserverName() {
        return "Мотивационные сообщения";
    }
}
