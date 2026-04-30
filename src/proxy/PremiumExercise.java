package proxy;

import model.Exercise;

/**
 * ПАТТЕРН: Proxy (Заместитель)
 * 
 * Subject - общий интерфейс для реальных и прокси объектов.
 * Определяет операции которые должны быть контролируемы.
 */
public interface PremiumExercise {
    
    /**
     * Запустить упражнение (может требовать Premium)
     */
    void start();
    
    /**
     * Получить детальное описание (может требовать Premium)
     */
    String getDetailedDescription();
    
    /**
     * Получить видео-инструкцию (только Premium)
     */
    String getVideoUrl();
    
    /**
     * Получить персональные рекомендации (только Premium)
     */
    String getPersonalRecommendations();
    
    /**
     * Получить базовое упражнение
     */
    Exercise getExercise();
    
    /**
     * Проверить доступность (Free или Premium)
     */
    boolean isAvailable();
    
    /**
     * Получить уровень доступа (Free / Premium)
     */
    String getAccessLevel();
}
