import ui.MainWindow;

/**
 * Главный класс приложения - точка входа
 * Здесь запускается GUI и инициализируется приложение
 * 
 * Демонстрирует использование 4 порождающих паттернов:
 * 1. Factory Method - создание упражнений
 * 2. Singleton - единственный экземпляр БД
 * 3. Builder - конструктор тренировок
 * 4. Prototype - клонирование тренировок
 */

public class Main {
    public static void main(String[] args) {
        // Запуск GUI в отдельном потоке (обязательно для Swing)
        javax.swing.SwingUtilities.invokeLater(() -> {
            System.out.println("🏋️ Запуск фитнес-приложения...");
            System.out.println("📋 Используемые паттерны:");
            System.out.println("  1. Factory Method - создание упражнений");
            System.out.println("  2. Singleton - база данных");
            System.out.println("  3. Builder - конструктор тренировок");
            System.out.println("  4. Prototype - клонирование");
            
            // Создаем и показываем главное окно
            MainWindow mainWindow = new MainWindow();
            mainWindow.setVisible(true);
            
            System.out.println("✅ Приложение готово к работе!");
        });
    }
}
