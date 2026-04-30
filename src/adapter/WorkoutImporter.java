package adapter;

import model.Workout;
import java.util.List;

/**
 * ПАТТЕРН: Adapter (Адаптер)
 * 
 * Target - целевой интерфейс, который ожидает клиент.
 * Все адаптеры должны реализовывать этот интерфейс.
 */
public interface WorkoutImporter {
    
    /**
     * Импортировать тренировки из источника
     * @param source Путь к файлу или строка с данными
     * @return Список импортированных тренировок
     */
    List<Workout> importWorkouts(String source) throws Exception;
    
    /**
     * Получить название формата
     */
    String getFormatName();
    
    /**
     * Проверить поддерживается ли этот тип файла
     */
    boolean supports(String filename);
    
    /**
     * Получить расширения файлов которые поддерживаются
     */
    String[] getSupportedExtensions();
}
