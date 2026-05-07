package template;

public class EveningWorkout extends WorkoutTemplate {
    
    @Override
    protected void mainExercises() {
        System.out.println("\n🌙 ШАГ 2: Вечерняя тренировка (СРЕДНЯЯ)");
        System.out.println("  • Силовая 30 минут");
        System.out.println("  • Кардио 20 минут");
        System.out.println("  • Функциональные упражнения 10 минут");
    }
    
    @Override
    protected String getWorkoutName() {
        return "Вечерняя тренировка";
    }
    
    @Override
    protected boolean needsRestDay() {
        return false;
    }
}
