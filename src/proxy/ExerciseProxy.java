package proxy;

import model.Exercise;

/**
 * ПАТТЕРН: Proxy (Заместитель)
 * 
 * Proxy - контролирует доступ к реальному объекту.
 * Проверяет наличие Premium подписки перед вызовом методов.
 * 
 * Демонстрация:
 * - Без Premium: блокирует доступ к функциям
 * - С Premium: делегирует вызовы реальному объекту
 */
public class ExerciseProxy implements PremiumExercise {
    
    private Exercise exercise;
    private RealPremiumExercise realExercise; // Ленивая инициализация!
    private boolean hasPremium;
    
    public ExerciseProxy(Exercise exercise, boolean hasPremium) {
        this.exercise = exercise;
        this.hasPremium = hasPremium;
        // realExercise НЕ создается сразу - только когда понадобится!
    }
    
    /**
     * Ленивая инициализация реального объекта
     */
    private RealPremiumExercise getRealExercise() {
        if (realExercise == null && hasPremium) {
            System.out.println("🔓 ПРОКСИ: Доступ разрешен, создаю реальный объект...");
            realExercise = new RealPremiumExercise(exercise);
        }
        return realExercise;
    }
    
    @Override
    public void start() {
        if (!hasPremium) {
            System.out.println("🔒 ПРОКСИ: Доступ запрещен!");
            System.out.println("   Требуется Premium подписка для: " + exercise.getName());
            return;
        }
        
        System.out.println("🔓 ПРОКСИ: Доступ разрешен, делегирую запрос...");
        getRealExercise().start();
    }
    
    @Override
    public String getDetailedDescription() {
        if (!hasPremium) {
            return "🔒 ДОСТУП ОГРАНИЧЕН\n\n" +
                   "Для просмотра детального описания требуется Premium.\n\n" +
                   "Базовая информация:\n" +
                   "• Название: " + exercise.getName() + "\n" +
                   "• Тип: " + exercise.getType() + "\n" +
                   "• Длительность: " + exercise.getDurationMinutes() + " мин\n\n" +
                   "🌟 Активируйте Premium для полного доступа!";
        }
        
        return getRealExercise().getDetailedDescription();
    }
    
    @Override
    public String getVideoUrl() {
        if (!hasPremium) {
            System.out.println("🔒 ПРОКСИ: Видео-инструкции только для Premium!");
            return null;
        }
        
        return getRealExercise().getVideoUrl();
    }
    
    @Override
    public String getPersonalRecommendations() {
        if (!hasPremium) {
            return "🔒 ПЕРСОНАЛЬНЫЕ РЕКОМЕНДАЦИИ (PREMIUM)\n\n" +
                   "Эта функция доступна только подписчикам Premium.\n\n" +
                   "С Premium вы получите:\n" +
                   "• Детальные рекомендации по технике\n" +
                   "• План прогрессии нагрузки\n" +
                   "• Советы по питанию\n" +
                   "• Персонализированные программы\n\n" +
                   "🌟 Активируйте Premium всего за $9.99/месяц!";
        }
        
        return getRealExercise().getPersonalRecommendations();
    }
    
    @Override
    public Exercise getExercise() {
        return exercise;
    }
    
    @Override
    public boolean isAvailable() {
        return hasPremium;
    }
    
    @Override
    public String getAccessLevel() {
        return hasPremium ? "PREMIUM ⭐" : "FREE 🆓";
    }
    
    /**
     * Активировать Premium (для демонстрации)
     */
    public void activatePremium() {
        System.out.println("✨ ПРОКСИ: Premium активирован!");
        this.hasPremium = true;
    }
    
    /**
     * Деактивировать Premium (для демонстрации)
     */
    public void deactivatePremium() {
        System.out.println("🔒 ПРОКСИ: Premium деактивирован");
        this.hasPremium = false;
        this.realExercise = null; // Очищаем ресурсы
    }
    
    /**
     * Проверить статус подписки
     */
    public boolean isPremiumActive() {
        return hasPremium;
    }
}
