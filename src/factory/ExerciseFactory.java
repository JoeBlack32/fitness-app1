package factory;

import model.*;
import java.util.*;

/**
 * Расширенная фабрика для создания упражнений
 * Паттерн: Factory Method
 * 
 * SOLID принципы:
 * - Single Responsibility: только создание упражнений
 * - Open/Closed: легко добавлять новые категории
 * - Liskov Substitution: все упражнения взаимозаменяемы через интерфейс Exercise
 */
public class ExerciseFactory {
    
        



    /**
     * Создать кардио-упражнение для похудения
     */
    public Exercise createCardioExercise(String name, String description, 
                                        int durationMinutes, double distanceKm) {
        int calories = (int) (distanceKm * 60);
        int intensity = durationMinutes > 30 ? 8 : 6;
        int heartRate = 120 + (intensity * 5);
        
        return new CardioExercise(name, description, durationMinutes, 
                                 calories, intensity, distanceKm, heartRate);
    }
    
    /**
     * Создать силовое упражнение для набора массы или поддержки формы
     */
    public Exercise createStrengthExercise(String name, String description,
                                          int sets, int reps, double weightKg,
                                          String muscleGroup) {
        int durationMinutes = sets * 3;
        int calories = (int) (sets * reps * weightKg * 0.5);
        int intensity = weightKg > 50 ? 9 : 7;
        
        return new StrengthExercise(name, description, durationMinutes,
                                   calories, intensity, sets, reps, 
                                   weightKg, muscleGroup);
    }
    
    /**
     * Получить список кардио упражнений для похудения
     * Factory Method для создания предопределенного набора
     */
    public List<Exercise> getWeightLossExercises() {
        List<Exercise> exercises = new ArrayList<>();
        
        // Кардио упражнения с разной интенсивностью
        exercises.add(createCardioExercise("Беговая дорожка", "Бег средней интенсивности", 30, 5.0));
        exercises.add(createCardioExercise("Быстрая ходьба", "Интенсивная ходьба", 45, 4.0));
        exercises.add(createCardioExercise("Велотренажер", "Кардио на велосипеде", 40, 8.0));
        exercises.add(createCardioExercise("Эллипсоид", "Низкоударное кардио", 35, 4.5));
        exercises.add(createCardioExercise("Скакалка", "Прыжки на скакалке", 20, 2.0));
        exercises.add(createCardioExercise("Степпер", "Имитация подъема по лестнице", 30, 3.5));
        
        return exercises;
    }
    
    /**
     * Получить силовые упражнения для конкретной группы мышц
     * Factory Method с параметром группы мышц
     * 
     * @param muscleGroup группа мышц
     * @param isForMassGain true для набора массы (больше подходов), false для поддержки формы
     */
    public List<Exercise> getStrengthExercises(MuscleGroup muscleGroup, boolean isForMassGain) {
        List<Exercise> exercises = new ArrayList<>();
        
        // Параметры зависят от цели
        int sets = isForMassGain ? 4 : 3;      // Больше подходов для массы
        int reps = isForMassGain ? 10 : 12;    // Меньше повторений для массы (тяжелее)
        double weight = isForMassGain ? 40.0 : 25.0;  // Больше вес для массы
        
        switch (muscleGroup) {
            case CHEST:
                exercises.add(createStrengthExercise("Жим штанги лежа", 
                    "Базовое упражнение для груди", sets, reps, weight, "Грудь"));
                exercises.add(createStrengthExercise("Жим гантелей на наклонной", 
                    "Развитие верхней части груди", sets, reps, weight * 0.7, "Грудь"));
                exercises.add(createStrengthExercise("Разводка гантелей", 
                    "Изолирующее упражнение для груди", sets - 1, reps + 2, weight * 0.5, "Грудь"));
                exercises.add(createStrengthExercise("Отжимания на брусьях", 
                    "Комплексное упражнение", sets, reps, 0, "Грудь"));
                exercises.add(createStrengthExercise("Кроссоверы в блоке", 
                    "Проработка формы груди", sets - 1, reps + 3, weight * 0.4, "Грудь"));
                exercises.add(createStrengthExercise("Жим в тренажере", 
                    "Безопасная проработка груди", sets, reps, weight * 0.8, "Грудь"));
                break;
                
            case BACK:
                exercises.add(createStrengthExercise("Становая тяга", 
                    "Базовое упражнение для спины", sets, reps - 2, weight * 1.5, "Спина"));
                exercises.add(createStrengthExercise("Подтягивания широким хватом", 
                    "Развитие ширины спины", sets, reps, 0, "Спина"));
                exercises.add(createStrengthExercise("Тяга штанги в наклоне", 
                    "Толщина спины", sets, reps, weight, "Спина"));
                exercises.add(createStrengthExercise("Тяга верхнего блока", 
                    "Проработка широчайших", sets, reps + 2, weight * 0.6, "Спина"));
                exercises.add(createStrengthExercise("Тяга гантели в наклоне", 
                    "Односторонняя проработка", sets, reps, weight * 0.6, "Спина"));
                exercises.add(createStrengthExercise("Гиперэкстензия", 
                    "Укрепление поясницы", sets, reps + 5, weight * 0.3, "Спина"));
                break;
                
            case LEGS:
                exercises.add(createStrengthExercise("Приседания со штангой", 
                    "Базовое упражнение для ног", sets, reps, weight * 1.2, "Ноги"));
                exercises.add(createStrengthExercise("Жим ногами", 
                    "Квадрицепсы и ягодицы", sets, reps, weight * 2.0, "Ноги"));
                exercises.add(createStrengthExercise("Румынская тяга", 
                    "Бицепс бедра и ягодицы", sets, reps, weight, "Ноги"));
                exercises.add(createStrengthExercise("Выпады с гантелями", 
                    "Комплексное упражнение", sets, reps + 2, weight * 0.5, "Ноги"));
                exercises.add(createStrengthExercise("Разгибания ног", 
                    "Изоляция квадрицепсов", sets - 1, reps + 3, weight * 0.4, "Ноги"));
                exercises.add(createStrengthExercise("Сгибания ног лежа", 
                    "Изоляция бицепса бедра", sets - 1, reps + 3, weight * 0.4, "Ноги"));
                break;
                
            case ARMS:
                exercises.add(createStrengthExercise("Подъем штанги на бицепс", 
                    "Базовое для бицепса", sets, reps, weight * 0.4, "Руки"));
                exercises.add(createStrengthExercise("Жим лежа узким хватом", 
                    "Базовое для трицепса", sets, reps, weight * 0.7, "Руки"));
                exercises.add(createStrengthExercise("Подъем гантелей на бицепс", 
                    "Изоляция бицепса", sets, reps + 2, weight * 0.3, "Руки"));
                exercises.add(createStrengthExercise("Французский жим", 
                    "Изоляция трицепса", sets, reps, weight * 0.3, "Руки"));
                exercises.add(createStrengthExercise("Молотковые сгибания", 
                    "Брахиалис и бицепс", sets, reps, weight * 0.35, "Руки"));
                exercises.add(createStrengthExercise("Разгибания на блоке", 
                    "Проработка трицепса", sets - 1, reps + 3, weight * 0.3, "Руки"));
                break;
        }
        
        return exercises;
    }
    
    /**
     * Создать упражнение йоги
     */
    public Exercise createYogaExercise(String name, String description,
                                      int durationMinutes, String difficultyLevel,
                                      String focusArea) {
        int calories = durationMinutes * 3;
        int intensity = difficultyLevel.equals("Продвинутый") ? 6 : 4;
        boolean needsEquipment = durationMinutes > 30;
        
        return new YogaExercise(name, description, durationMinutes,
                               calories, intensity, difficultyLevel, 
                               focusArea, needsEquipment);
    }
    
    /**
     * Универсальный метод создания упражнения по типу
     */
    public Exercise createExercise(ExerciseType type, String name, String description) {
        switch (type) {
            case CARDIO:
                return createCardioExercise(name, description, 30, 5.0);
            case STRENGTH:
                return createStrengthExercise(name, description, 3, 12, 20.0, "Общая");
            case YOGA:
                return createYogaExercise(name, description, 45, "Начальный", "Релаксация");
            default:
                throw new IllegalArgumentException("Неизвестный тип упражнения: " + type);
        }
    }
    
    /**
     * Создать предустановленные популярные упражнения (для совместимости)
     */
    public Exercise createPresetExercise(String presetName) {
        switch (presetName.toLowerCase()) {
            case "бег":
                return createCardioExercise("Бег", "Классический бег", 30, 5.0);
            case "велосипед":
                return createCardioExercise("Велосипед", "Кардио на велосипеде", 45, 15.0);
            case "плавание":
                return createCardioExercise("Плавание", "Плавание в бассейне", 30, 1.5);
            case "приседания":
                return createStrengthExercise("Приседания", "Приседания со штангой", 4, 10, 40.0, "Ноги");
            case "жим лежа":
                return createStrengthExercise("Жим лежа", "Жим штанги лежа", 4, 8, 60.0, "Грудь");
            case "подтягивания":
                return createStrengthExercise("Подтягивания", "Подтягивания на перекладине", 3, 12, 0.0, "Спина");
            case "хатха йога":
                return createYogaExercise("Хатха йога", "Базовая практика", 60, "Начальный", "Общая гибкость");
            case "виньяса":
                return createYogaExercise("Виньяса", "Динамическая практика", 45, "Средний", "Сила и гибкость");
            case "йога для релаксации":
            case "йога релакс":
                return createYogaExercise("Йога релакс", "Расслабление", 30, "Начальный", "Релаксация");
            default:
                throw new IllegalArgumentException("Неизвестное упражнение: " + presetName);
        }
    }

    public static StrengthExercise createStrengthExercise(
    String name,
    String description,
    int sets,
    int reps,
    double weight,
    MuscleGroup muscleGroup
) {
    return new StrengthExercise(
        name,
        description,
        sets * 3,                  // duration
        (int)(sets * reps * weight * 0.5), // calories
        weight > 50 ? 9 : 7,       // intensity
        sets,
        reps,
        weight,
        muscleGroup.getDisplayName()
    );
}


}
