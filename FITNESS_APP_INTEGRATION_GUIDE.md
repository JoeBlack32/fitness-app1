# 🔧 ИНТЕГРАЦИЯ СТРУКТУРНЫХ ПАТТЕРНОВ В MAINWINDOW

## ШАГ 1: Добавить константы для новых панелей

В файле `src/ui/MainWindow.java` найди строку 28 (после `PROTOTYPE_PANEL`):

```java
private static final String PROTOTYPE_PANEL = "PROTOTYPE_PANEL";
```

**ДОБАВЬ ПОСЛЕ НЕЁ:**

```java
    
    // Структурные паттерны
    private static final String DECORATOR_PANEL = "DECORATOR_PANEL";
    private static final String COMPOSITE_PANEL = "COMPOSITE_PANEL";
    private static final String FACADE_PANEL = "FACADE_PANEL";
    private static final String PROXY_PANEL = "PROXY_PANEL";
    private static final String ADAPTER_PANEL = "ADAPTER_PANEL";
```

---

## ШАГ 2: Обновить метод initializeUI()

Найди метод `initializeUI()` (строка ~83):

```java
mainContentPanel.add(createMainMenuPanel(), MAIN_MENU);
mainContentPanel.add(createAdvancedBuilderPanel(), WORKOUT_BUILDER);
mainContentPanel.add(createExerciseLibraryPan(), EXERCISE_LIBRARY);
mainContentPanel.add(createWorkoutHistoryPan(), WORKOUT_HISTORY);
mainContentPanel.add(createPrototypePan(), PROTOTYPE_PANEL);
```

**ДОБАВЬ ПОСЛЕ:**

```java
        
        // Добавляем панели структурных паттернов
        mainContentPanel.add(new DecoratorPanel(), DECORATOR_PANEL);
        mainContentPanel.add(new CompositePanel(), COMPOSITE_PANEL);
        mainContentPanel.add(new FacadePanel(), FACADE_PANEL);
        mainContentPanel.add(new ProxyPanel(), PROXY_PANEL);
        mainContentPanel.add(new AdapterPanel(), ADAPTER_PANEL);
```

---

## ШАГ 3: Обновить главное меню

Найди метод `createMainMenuPanel()` (ищи где создаются кнопки меню).

Там должно быть что-то вроде:

```java
private JPanel createMainMenuPanel() {
    // ... код создания панели ...
    
    JButton builderBtn = createMenuButton(...);
    JButton libraryBtn = createMenuButton(...);
    JButton historyBtn = createMenuButton(...);
    JButton prototypeBtn = createMenuButton(...);
    
    // ... добавление кнопок ...
}
```

**ДОБАВЬ ПОСЛЕ СУЩЕСТВУЮЩИХ КНОПОК:**

```java
        
        // === СТРУКТУРНЫЕ ПАТТЕРНЫ ===
        JLabel structuralLabel = new JLabel("📐 СТРУКТУРНЫЕ ПАТТЕРНЫ");
        structuralLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        structuralLabel.setForeground(TEXT_WHITE);
        structuralLabel.setBorder(new EmptyBorder(20, 0, 10, 0));
        
        JButton decoratorBtn = createMenuButton(
            "🎨 Decorator",
            "Динамически добавляй функциональность",
            ACCENT_BLUE,
            e -> showPanel(DECORATOR_PANEL)
        );
        
        JButton compositeBtn = createMenuButton(
            "📚 Composite",
            "Иерархическая структура: Курсы → Недели → Тренировки",
            ACCENT_PURPLE,
            e -> showPanel(COMPOSITE_PANEL)
        );
        
        JButton facadeBtn = createMenuButton(
            "🧙 Facade",
            "Мастер создания программ одной кнопкой",
            ACCENT_ORANGE,
            e -> showPanel(FACADE_PANEL)
        );
        
        JButton proxyBtn = createMenuButton(
            "🔒 Proxy",
            "Контроль доступа к Premium контенту",
            ACCENT_PINK,
            e -> showPanel(PROXY_PANEL)
        );
        
        JButton adapterBtn = createMenuButton(
            "🔄 Adapter",
            "Импорт из CSV, JSON, FitBit",
            ACCENT_CYAN,
            e -> showPanel(ADAPTER_PANEL)
        );
```

**И ДОБАВЬ ИХ В ПАНЕЛЬ КНОПОК:**

Найди где добавляются кнопки в панель (обычно `buttonsPanel.add(...)` или похожее):

```java
        // Добавляем заголовок структурных паттернов
        buttonsPanel.add(structuralLabel);
        
        // Добавляем кнопки структурных паттернов
        buttonsPanel.add(decoratorBtn);
        buttonsPanel.add(compositeBtn);
        buttonsPanel.add(facadeBtn);
        buttonsPanel.add(proxyBtn);
        buttonsPanel.add(adapterBtn);
```

---

## ШАГ 4: Добавить метод в WorkoutDatabase

Открой файл `src/database/WorkoutDatabase.java`

**ДОБАВЬ ЭТОТ МЕТОД:**

```java
    /**
     * Получить все тренировки как объекты Workout
     * (для Decorator и других паттернов)
     */
    public List<Workout> getAllWorkouts() {
        List<Workout> workouts = new ArrayList<>();
        String sql = "SELECT * FROM workouts ORDER BY id DESC";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String description = rs.getString("description");
                String goal = rs.getString("goal");
                
                // Получаем упражнения для этой тренировки
                List<Exercise> exercises = getExercisesForWorkout(id);
                
                // Создаем тренировку через Builder
                WorkoutBuilder builder = new WorkoutBuilder();
                builder.setName(name);
                builder.setDescription(description);
                builder.setGoal(goal);
                
                for (Exercise ex : exercises) {
                    builder.addExercise(ex);
                }
                
                workouts.add(builder.build());
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Ошибка при получении тренировок: " + e.getMessage());
        }
        
        return workouts;
    }
    
    /**
     * Получить упражнения для конкретной тренировки (вспомогательный метод)
     */
    private List<Exercise> getExercisesForWorkout(int workoutId) {
        // Этот метод нужно реализовать если его нет
        // Здесь должен быть код для загрузки упражнений из БД
        // Для простоты можно вернуть пустой список или создать заглушки
        return new ArrayList<>();
    }
```

**ТАКЖЕ ДОБАВЬ ИМПОРТЫ В НАЧАЛЕ ФАЙЛА:**

```java
import builder.WorkoutBuilder;
```

---

## ШАГ 5: Компиляция и запуск

После всех изменений:

1. **Закрой и открой VS Code** (чтобы обновились зависимости)

2. **Скомпилируй:**
   ```powershell
   javac -encoding UTF-8 -d bin -cp "lib/*" src/**/*.java
   ```

3. **Запусти:**
   ```powershell
   java -Dfile.encoding=UTF-8 -cp "bin;lib/*" Main
   ```

---

## ✅ ПРОВЕРКА

После запуска в главном меню должны появиться 5 НОВЫХ кнопок:

1. 🎨 **Decorator** - Динамически добавляй функциональность
2. 📚 **Composite** - Иерархическая структура
3. 🧙 **Facade** - Мастер создания программ
4. 🔒 **Proxy** - Контроль доступа
5. 🔄 **Adapter** - Импорт из форматов

Каждая кнопка открывает соответствующую панель демонстрации!

---

## 🎯 ДЛЯ ЗАЩИТЫ

Теперь у тебя **9 ПАТТЕРНОВ** для демонстрации:

### Порождающие (4):
1. Factory Method
2. Singleton
3. Builder
4. Prototype

### Структурные (5):
5. Decorator
6. Composite
7. Facade
8. Proxy
9. Adapter

**Каждый паттерн имеет свою отдельную панель для наглядной демонстрации!**

🚀 **Удачи на защите!**
