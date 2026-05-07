package template;

public class RecoveryWorkout extends WorkoutTemplate {
    
    @Override
    protected void mainExercises() {
        System.out.println("\n🌿 ШАГ 2: Восстановительная тренировка");
        System.out.println("  • Йога 30 минут");
        System.out.println("  • Пилатес 20 минут");
        System.out.println("  • Медитация 10 минут");
    }
    
    @Override
    protected String getWorkoutName() {
        return "Восстановительная тренировка";
    }
    
    @Override
    protected boolean needsRestDay() {
        return false;
    }
}
