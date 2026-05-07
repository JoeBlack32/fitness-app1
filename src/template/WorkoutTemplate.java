package template;

public abstract class WorkoutTemplate {
    
    // ШАБЛОННЫЙ МЕТОД - определяет алгоритм
    public final void performWorkout() {
        System.out.println("\n🏃 Начало тренировки: " + getWorkoutName());
        System.out.println("==================================================");
        
        warmUp();
        mainExercises();
        coolDown();
        stretching();
        
        if (needsRestDay()) {
            scheduleRest();
        }
        
        System.out.println("==================================================");
        System.out.println("✅ Тренировка завершена!\n");
    }
    
    // Общие шаги
    private void warmUp() {
        System.out.println("\n🔥 ШАГ 1: Разминка");
        System.out.println("  • Лёгкое кардио 5 минут");
        System.out.println("  • Суставная гимнастика");
    }
    
    private void coolDown() {
        System.out.println("\n❄️ ШАГ 3: Заминка");
        System.out.println("  • Снижение темпа");
        System.out.println("  • Восстановление дыхания");
    }
    
    private void stretching() {
        System.out.println("\n🧘 ШАГ 4: Растяжка");
        System.out.println("  • Растяжка основных групп мышц");
        System.out.println("  • 10 минут");
    }
    
    // Абстрактный метод - ОБЯЗАТЕЛЬНО переопределить
    protected abstract void mainExercises();
    
    // Абстрактный метод - название тренировки
    protected abstract String getWorkoutName();
    
    // Hook методы - можно переопределить
    protected boolean needsRestDay() {
        return false;
    }
    
    protected void scheduleRest() {
        System.out.println("\n📅 День отдыха запланирован на завтра");
    }
}
