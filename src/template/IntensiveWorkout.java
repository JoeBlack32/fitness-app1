package template;

public class IntensiveWorkout extends WorkoutTemplate {
    
    @Override
    protected void mainExercises() {
        System.out.println("\n💪 ШАГ 2: Интенсивная тренировка (ТЯЖЁЛАЯ)");
        System.out.println("  • HIIT 30 минут");
        System.out.println("  • Силовая тренировка 40 минут");
        System.out.println("  • Кроссфит комплекс 20 минут");
    }
    
    @Override
    protected String getWorkoutName() {
        return "Интенсивная тренировка";
    }
    
    @Override
    protected boolean needsRestDay() {
        return true; // После интенсивной нужен отдых!
    }
}
