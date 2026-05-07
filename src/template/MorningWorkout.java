package template;

public class MorningWorkout extends WorkoutTemplate {
    
    @Override
    protected void mainExercises() {
        System.out.println("\n☀️ ШАГ 2: Утренняя тренировка (ЛЁГКАЯ)");
        System.out.println("  • Лёгкий бег 15 минут");
        System.out.println("  • Йога 20 минут");
        System.out.println("  • Дыхательные упражнения 5 минут");
    }
    
    @Override
    protected String getWorkoutName() {
        return "Утренняя тренировка";
    }
    
    @Override
    protected boolean needsRestDay() {
        return false; // Утром можно каждый день
    }
}
