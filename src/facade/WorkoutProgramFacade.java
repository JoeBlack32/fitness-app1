package facade;

import builder.WorkoutBuilder;
import composite.*;
import database.WorkoutDatabase;
import factory.ExerciseFactory;
import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * ПАТТЕРН: Facade (Фасад)
 * 
 * Упрощенный интерфейс для сложной подсистемы создания программ.
 * Скрывает детали работы с Factory, Builder, Composite, Database.
 * 
 * Демонстрация: один метод вместо 10+ строк кода!
 */
public class WorkoutProgramFacade {
    
    // Подсистемы (сложность скрыта от пользователя)
    private ExerciseFactory factory;
    private WorkoutBuilder builder;
    private WorkoutDatabase database;
    
    public WorkoutProgramFacade() {
        this.factory = new ExerciseFactory();
        this.builder = new WorkoutBuilder();
        this.database = WorkoutDatabase.getInstance();
    }
    
    /**
     * ГЛАВНЫЙ МЕТОД ФАСАДА!
     * 
     * Создает полную программу тренировок "под ключ" одной строкой.
     * Внутри использует Factory, Builder, Composite, Singleton!
     * 
     * @param goal Цель (Weight Loss, Muscle Gain, etc.)
     * @param level Уровень (Beginner, Intermediate, Advanced)
     * @param daysPerWeek Дней тренировок в неделю (3, 4, 5)
     * @param weeks Количество недель (2, 4, 8, 12)
     * @return Готовый курс с программой
     */
    public MonthlyCourse createCompleteProgram(
            WorkoutGoal goal, 
            String level, 
            int daysPerWeek, 
            int weeks) {
        
        System.out.println("🧙 ФАСАД: Создаю программу...");
        System.out.println("  → Используется Factory для упражнений");
        System.out.println("  → Используется Builder для тренировок");
        System.out.println("  → Используется Composite для структуры");
        System.out.println("  → Используется Singleton для сохранения");
        
        // 1. Создаем курс (Composite верхнего уровня)
        String courseName = goal.getDisplayName() + " - " + weeks + " недель";
        String courseDesc = "Персональная программа для достижения цели: " + goal.getDescription();
        MonthlyCourse course = new MonthlyCourse(courseName, courseDesc, goal.getDisplayName());
        
        // 2. Заполняем курс неделями
        for (int weekNum = 1; weekNum <= weeks; weekNum++) {
            WeeklyProgram week = createWeek(weekNum, goal, level, daysPerWeek);
            course.add(week);
        }
        
        System.out.println("✅ ФАСАД: Программа создана!");
        System.out.println("  • Недель: " + weeks);
        System.out.println("  • Тренировок: " + course.getWorkoutCount());
        System.out.println("  • Время: " + course.getTotalDuration() + " мин");
        
        return course;
    }
    
    /**
     * Создает недельную программу (внутренний метод фасада)
     */
    private WeeklyProgram createWeek(int weekNum, WorkoutGoal goal, String level, int daysPerWeek) {
        String weekDesc = level + " | " + daysPerWeek + " тренировок";
        WeeklyProgram week = new WeeklyProgram(weekNum, weekDesc);
        
        // Заполняем неделю тренировками
        for (int day = 1; day <= daysPerWeek; day++) {
            Workout workout = createWorkout(goal, level, day);
            WorkoutItem item = new WorkoutItem(workout, day);
            week.add(item);
        }
        
        return week;
    }
    
    /**
     * Создает одну тренировку используя Factory и Builder
     */
    private Workout createWorkout(WorkoutGoal goal, String level, int dayNumber) {
        builder.reset();
        builder.setName("Тренировка день " + dayNumber);
        builder.setDescription("Программа: " + goal.getDisplayName());
        builder.setGoal(goal.getDisplayName());
        
        // Используем Factory для создания упражнений
        List<Exercise> exercises = generateExercises(goal, level);
        for (Exercise ex : exercises) {
            builder.addExercise(ex);
        }
        
        return builder.build();
    }
    
    /**
     * Генерирует набор упражнений через Factory
     */
    private List<Exercise> generateExercises(WorkoutGoal goal, String level) {
    List<Exercise> exercises = new ArrayList<>();

    switch (goal) {
        case WEIGHT_LOSS:
            exercises.add(factory.createCardioExercise("Бег", "Кардио", 30, 5.0));
            exercises.add(factory.createCardioExercise("Велосипед", "Кардио", 20, 5.0));
            exercises.add(factory.createYogaExercise("Растяжка", "Гибкость", 10, "Stretching", level));
            break;

        case MUSCLE_GAIN:
            exercises.add(factory.createStrengthExercise("Жим лежа", "Силовая", 
                                                        4, 8, 80, MuscleGroup.CHEST));
            exercises.add(factory.createStrengthExercise("Приседания", "Силовая",
                                                        4, 10, 100, MuscleGroup.LEGS));
            exercises.add(factory.createStrengthExercise("Тяга штанги", "Силовая",
                                                        4, 8, 70, MuscleGroup.BACK));
            break;

        case ENDURANCE:
            exercises.add(factory.createCardioExercise("Бег", "Кардио", 45, 7.0));
            exercises.add(factory.createCardioExercise("Плавание", "Кардио", 30, 6.0));
            break;

        case FLEXIBILITY:
            exercises.add(factory.createYogaExercise("Йога", "Гибкость", 45, "Yoga", level));
            exercises.add(factory.createYogaExercise("Пилатес", "Гибкость", 30, "Pilates", level));
            break;

        default:
            exercises.add(factory.createCardioExercise("Бег", "Общая", 30, 5.0));
    }

    return exercises;
}
    
    /**
     * Быстрое создание программы для начинающих
     */
    public MonthlyCourse createBeginnerProgram(WorkoutGoal goal) {
        return createCompleteProgram(goal, "Начинающий", 3, 4);
    }
    
    /**
     * Сохраняет все тренировки из курса в базу данных
     */
    public void saveCourseToDatabase(MonthlyCourse course) {
        System.out.println("💾 ФАСАД: Сохраняю курс в базу данных...");
        int saved = 0;
        
        // Рекурсивно обходим все тренировки
        for (WorkoutProgramComponent week : course.getChildren()) {
            for (WorkoutProgramComponent day : week.getChildren()) {
                if (day instanceof WorkoutItem) {
                    WorkoutItem item = (WorkoutItem) day;
                    database.saveWorkout(item.getWorkout());
                    saved++;
                }
            }
        }
        
        System.out.println("✅ ФАСАД: Сохранено тренировок: " + saved);
    }
    
    /**
     * Полный цикл: создать и сохранить программу
     */
    public MonthlyCourse createAndSaveProgram(WorkoutGoal goal, String level, 
                                              int daysPerWeek, int weeks) {
        MonthlyCourse course = createCompleteProgram(goal, level, daysPerWeek, weeks);
        saveCourseToDatabase(course);
        return course;
    }
}
