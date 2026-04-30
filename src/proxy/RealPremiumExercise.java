package proxy;

import model.Exercise;

/**
 * ПАТТЕРН: Proxy
 * 
 * RealSubject - реальный объект, выполняющий настоящую работу.
 * Содержит полный функционал Premium контента.
 */
public class RealPremiumExercise implements PremiumExercise {
    
    private Exercise exercise;
    private String videoUrl;
    private String recommendations;
    
    public RealPremiumExercise(Exercise exercise) {
        this.exercise = exercise;
        // Симуляция загрузки тяжелых ресурсов
        loadPremiumContent();
    }
    
    /**
     * Симуляция загрузки Premium контента
     * (в реальном приложении это был бы запрос к серверу)
     */
    private void loadPremiumContent() {
        System.out.println("🔄 Загрузка Premium контента для: " + exercise.getName());
        
        // Генерируем URL видео
        this.videoUrl = "https://premium-videos.fitpro.com/" + 
                       exercise.getName().toLowerCase().replace(" ", "-") + ".mp4";
        
        // Генерируем персональные рекомендации
        this.recommendations = generateRecommendations();
        
        System.out.println("✅ Premium контент загружен!");
    }
    
    private String generateRecommendations() {
        StringBuilder rec = new StringBuilder();
        rec.append("ПЕРСОНАЛЬНЫЕ РЕКОМЕНДАЦИИ:\n\n");
        rec.append("1. Техника выполнения:\n");
        rec.append("   • Следите за дыханием\n");
        rec.append("   • Контролируйте темп\n");
        rec.append("   • Не допускайте рывков\n\n");
        rec.append("2. Прогрессия нагрузки:\n");
        rec.append("   • Неделя 1-2: освоение техники\n");
        rec.append("   • Неделя 3-4: увеличение интенсивности\n");
        rec.append("   • Неделя 5+: работа на результат\n\n");
        rec.append("3. Питание:\n");
        rec.append("   • За 1-2 часа: сложные углеводы\n");
        rec.append("   • После: белки + углеводы\n");
        return rec.toString();
    }
    
    @Override
    public void start() {
        System.out.println("▶️ Запуск Premium упражнения: " + exercise.getName());
        System.out.println("   Доступны все функции!");
    }
    
    @Override
    public String getDetailedDescription() {
        StringBuilder desc = new StringBuilder();
        desc.append("📖 ДЕТАЛЬНОЕ ОПИСАНИЕ (PREMIUM):\n\n");
        desc.append(exercise.getDescription()).append("\n\n");
        desc.append("⏱️ Длительность: ").append(exercise.getDurationMinutes()).append(" мин\n");
        desc.append("🔥 Калории: ").append(exercise.getCaloriesBurned()).append(" ккал\n");
        desc.append("💪 Тип: ").append(exercise.getType()).append("\n\n");
        desc.append("🎯 ЦЕЛЕВЫЕ МЫШЦЫ:\n");
        desc.append("   • Основные: Квадрицепсы, ягодицы\n");
        desc.append("   • Вспомогательные: Кор, икры\n\n");
        desc.append("⚠️ ПРОТИВОПОКАЗАНИЯ:\n");
        desc.append("   • Травмы коленей\n");
        desc.append("   • Проблемы с позвоночником\n");
        return desc.toString();
    }
    
    @Override
    public String getVideoUrl() {
        return videoUrl;
    }
    
    @Override
    public String getPersonalRecommendations() {
        return recommendations;
    }
    
    @Override
    public Exercise getExercise() {
        return exercise;
    }
    
    @Override
    public boolean isAvailable() {
        return true; // Реальный объект всегда доступен
    }
    
    @Override
    public String getAccessLevel() {
        return "PREMIUM ⭐";
    }
}
