# 🏋️ Фитнес-приложение - Курсовая работа

Приложение для создания персональных программ тренировок с использованием **порождающих паттернов проектирования**.

---

## 📋 Используемые паттерны

### 1. **Factory Method** 🏭
- **Где**: `factory/ExerciseFactory.java`
- **Назначение**: Создание различных типов упражнений (кардио, силовые, йога)
- **Преимущества**: 
  - Инкапсуляция логики создания
  - Легко добавлять новые типы
  - Соблюдение принципа Open/Closed (SOLID)

### 2. **Singleton** 🔒
- **Где**: `database/WorkoutDatabase.java`
- **Назначение**: Единственный экземпляр базы данных для всего приложения
- **Преимущества**:
  - Единая точка доступа к данным
  - Контроль над созданием соединения
  - Экономия ресурсов

### 3. **Builder** 🏗️
- **Где**: `builder/WorkoutBuilder.java`
- **Назначение**: Пошаговое создание сложных программ тренировок
- **Преимущества**:
  - Fluent interface (цепочка вызовов)
  - Гибкая конфигурация объектов
  - Валидация на этапе создания

### 4. **Prototype** 🔄
- **Где**: Реализован во всех классах моделей через метод `clone()`
- **Назначение**: Клонирование готовых тренировок и упражнений
- **Преимущества**:
  - Быстрое создание копий сложных объектов
  - Независимость от конкретных классов
  - Возможность создания вариаций

---

## 📁 Структура проекта

```
fitness-app/
├── src/
│   ├── Main.java                    # Точка входа
│   ├── model/                       # Модели данных
│   │   ├── Exercise.java           # Интерфейс упражнения
│   │   ├── ExerciseType.java       # Типы упражнений
│   │   ├── AbstractExercise.java   # Базовый класс
│   │   ├── CardioExercise.java     # Кардио
│   │   ├── StrengthExercise.java   # Силовые
│   │   ├── YogaExercise.java       # Йога
│   │   └── Workout.java            # Тренировка
│   ├── factory/                     # Factory Method
│   │   └── ExerciseFactory.java    
│   ├── builder/                     # Builder
│   │   └── WorkoutBuilder.java     
│   ├── database/                    # Singleton
│   │   └── WorkoutDatabase.java    
│   └── ui/                          # GUI (Swing)
│       ├── MainWindow.java         
│       ├── WorkoutBuilderWindow.java
│       ├── ExerciseLibraryWindow.java
│       ├── WorkoutHistoryWindow.java
│       └── PrototypeWindow.java    
└── fitness_app.db                   # SQLite база данных (создается автоматически)
```

---

## 🚀 Запуск приложения

### Вариант 1: IntelliJ IDEA (рекомендуется)

1. **Открой проект**:
   - File → Open → Выбери папку `fitness-app`

2. **Добавь библиотеку SQLite**:
   - File → Project Structure → Libraries
   - Нажми "+" → From Maven
   - Введи: `org.xerial:sqlite-jdbc:3.44.1.0`
   - Нажми OK

3. **Запусти**:
   - Открой `src/Main.java`
   - Нажми зеленую стрелку ▶️ или Shift+F10

### Вариант 2: Командная строка

1. **Скачай SQLite JDBC драйвер**:
   ```bash
   # Скачай файл sqlite-jdbc-3.44.1.0.jar
   # Или используй Maven/Gradle
   ```

2. **Компиляция**:
   ```bash
   cd fitness-app/src
   javac -cp ".:sqlite-jdbc-3.44.1.0.jar" Main.java
   ```

3. **Запуск**:
   ```bash
   java -cp ".:sqlite-jdbc-3.44.1.0.jar" Main
   ```

---

## 🎯 Возможности приложения

### 1. 🏗️ Создание тренировок (Builder)
- Выбор цели (похудение, масса, выносливость)
- Уровень сложности
- Автоматическая генерация упражнений
- Добавление разминки/заминки

### 2. 📚 Библиотека упражнений (Factory Method)
- Предустановленные упражнения
- Создание новых через фабрику
- Клонирование упражнений (Prototype)

### 3. 📊 История тренировок (Singleton)
- Просмотр выполненных тренировок
- Статистика (время, калории)
- Единая база данных

### 4. 🔄 Шаблоны тренировок (Prototype)
- Готовые программы
- Клонирование и кастомизация
- Быстрый старт

---

## 💡 Принципы SOLID в проекте

### **S** - Single Responsibility Principle
- Каждый класс отвечает за одну задачу
- `ExerciseFactory` - только создание упражнений
- `WorkoutDatabase` - только работа с БД

### **O** - Open/Closed Principle
- Легко добавлять новые типы упражнений
- Интерфейс `Exercise` позволяет расширять без изменения существующего кода

### **L** - Liskov Substitution Principle
- Все упражнения взаимозаменяемы через интерфейс `Exercise`

### **I** - Interface Segregation Principle
- Интерфейсы не перегружены лишними методами

### **D** - Dependency Inversion Principle
- Зависимости от абстракций (`Exercise`), а не от конкретных классов

---

## 🔮 Планы на будущее (следующие части курсовой)

### Структурные паттерны:
- **Adapter** - подключение к фитнес-трекерам (Apple Watch, Fitbit)
- **Decorator** - добавление музыки, рекомендаций по питанию
- **Facade** - упрощенный интерфейс для сложных операций

### Поведенческие паттерны:
- **Observer** - уведомления о прогрессе
- **Strategy** - адаптивная нагрузка (легкий/средний/тяжелый)
- **Command** - отмена/повтор действий

---

## 📝 Пример использования паттернов в коде

### Factory Method:
```java
ExerciseFactory factory = new ExerciseFactory();
Exercise cardio = factory.createCardioExercise("Бег", "Легкий бег", 30, 5.0);
Exercise strength = factory.createStrengthExercise("Приседания", "Со штангой", 4, 10, 40.0, "Ноги");
```

### Builder:
```java
Workout workout = new WorkoutBuilder()
    .setName("Моя тренировка")
    .setGoal("Похудение")
    .autoFillByGoal()
    .addWarmup()
    .addCooldown()
    .build();
```

### Singleton:
```java
WorkoutDatabase db = WorkoutDatabase.getInstance();
db.saveWorkout(workout);
```

### Prototype:
```java
Workout original = getTemplate();
Workout copy = original.clone();
```

---

## 🐛 Решение проблем

### Ошибка: "ClassNotFoundException: org.sqlite.JDBC"
**Решение**: Добавь SQLite JDBC библиотеку в проект (см. раздел "Запуск")

### Ошибка: "Cannot find symbol: WorkoutDatabase"
**Решение**: Убедись, что все файлы правильно скомпилированы и структура пакетов соответствует

### База данных не создается
**Решение**: Проверь права на запись в директории проекта

---

## 👨‍💻 Автор
Курсовая работа по дисциплине "Паттерны проектирования"

## 📄 Лицензия
Учебный проект

---

**Удачи с курсовой! 💪**

```
fitness-app
├─ ADVANCED_BUILDER_V4.md
├─ ARCHITECTURE.md
├─ bin
│  ├─ adapter
│  │  ├─ CSVWorkoutAdapter.class
│  │  ├─ FitBitAdapter.class
│  │  ├─ JSONWorkoutAdapter.class
│  │  └─ WorkoutImporter.class
│  ├─ builder
│  │  └─ WorkoutBuilder.class
│  ├─ composite
│  │  ├─ MonthlyCourse.class
│  │  ├─ WeeklyProgram.class
│  │  ├─ WorkoutItem.class
│  │  └─ WorkoutProgramComponent.class
│  ├─ database
│  │  └─ WorkoutDatabase.class
│  ├─ decorator
│  │  ├─ BasicWorkout.class
│  │  ├─ CooldownDecorator.class
│  │  ├─ MusicDecorator.class
│  │  ├─ PremiumDecorator.class
│  │  ├─ WarmupDecorator.class
│  │  ├─ WorkoutComponent.class
│  │  └─ WorkoutDecorator.class
│  ├─ facade
│  │  └─ WorkoutProgramFacade.class
│  ├─ factory
│  │  └─ ExerciseFactory.class
│  ├─ Main.class
│  ├─ model
│  │  ├─ AbstractExercise.class
│  │  ├─ CardioExercise.class
│  │  ├─ Exercise.class
│  │  ├─ ExerciseType.class
│  │  ├─ MuscleGroup.class
│  │  ├─ StrengthExercise.class
│  │  ├─ Workout.class
│  │  ├─ WorkoutGoal.class
│  │  └─ YogaExercise.class
│  ├─ proxy
│  │  ├─ ExerciseProxy.class
│  │  ├─ PremiumExercise.class
│  │  └─ RealPremiumExercise.class
│  └─ ui
│     ├─ AdapterPanel$1.class
│     ├─ AdapterPanel.class
│     ├─ CompositePanel$1.class
│     ├─ CompositePanel.class
│     ├─ DecoratorPanel$1.class
│     ├─ DecoratorPanel.class
│     ├─ ExerciseLibraryWindow$GradientPanel.class
│     ├─ ExerciseLibraryWindow.class
│     ├─ FacadePanel$1.class
│     ├─ FacadePanel.class
│     ├─ MainWindow$1.class
│     ├─ MainWindow$2.class
│     ├─ MainWindow$3.class
│     ├─ MainWindow$4.class
│     ├─ MainWindow$GradientPanel.class
│     ├─ MainWindow.class
│     ├─ PrototypeWindow.class
│     ├─ ProxyPanel$1.class
│     ├─ ProxyPanel.class
│     ├─ WorkoutBuilderWindow$1.class
│     ├─ WorkoutBuilderWindow$GradientPanel.class
│     ├─ WorkoutBuilderWindow.class
│     └─ WorkoutHistoryWindow.class
├─ DEFENSE_CHEATSHEET.md
├─ DOWNLOAD_CORRECT_LIBRARIES.md
├─ fitness_app.db
├─ FITNESS_APP_INTEGRATION_GUIDE.md
├─ lib
│  ├─ slf4j-api-2.0.9.jar
│  ├─ slf4j-simple-2.0.9.jar
│  └─ sqlite-jdbc-3.44.1.0.jar
├─ PATTERNS_EXPLANATION.md
├─ PROJECT_SUMMARY.md
├─ README.md
├─ README_START_HERE.md
├─ run.bat
├─ setup-and-run.ps1
├─ SETUP_GUIDE.md
├─ SINGLE_PAGE_APP_V3.md
├─ src
│  ├─ adapter
│  │  ├─ CSVWorkoutAdapter.java
│  │  ├─ FitBitAdapter.java
│  │  ├─ JSONWorkoutAdapter.java
│  │  └─ WorkoutImporter.java
│  ├─ builder
│  │  └─ WorkoutBuilder.java
│  ├─ composite
│  │  ├─ MonthlyCourse.java
│  │  ├─ WeeklyProgram.java
│  │  ├─ WorkoutItem.java
│  │  └─ WorkoutProgramComponent.java
│  ├─ database
│  │  └─ WorkoutDatabase.java
│  ├─ decorator
│  │  ├─ BasicWorkout.java
│  │  ├─ CooldownDecorator.java
│  │  ├─ MusicDecorator.java
│  │  ├─ PremiumDecorator.java
│  │  ├─ WarmupDecorator.java
│  │  ├─ WorkoutComponent.java
│  │  └─ WorkoutDecorator.java
│  ├─ facade
│  │  └─ WorkoutProgramFacade.java
│  ├─ factory
│  │  └─ ExerciseFactory.java
│  ├─ Main.java
│  ├─ model
│  │  ├─ AbstractExercise.java
│  │  ├─ CardioExercise.java
│  │  ├─ Exercise.java
│  │  ├─ ExerciseType.java
│  │  ├─ MuscleGroup.java
│  │  ├─ StrengthExercise.java
│  │  ├─ Workout.java
│  │  ├─ WorkoutGoal.java
│  │  └─ YogaExercise.java
│  ├─ proxy
│  │  ├─ ExerciseProxy.java
│  │  ├─ PremiumExercise.java
│  │  └─ RealPremiumExercise.java
│  └─ ui
│     ├─ AdapterPanel.java
│     ├─ CompositePanel.java
│     ├─ DecoratorPanel.java
│     ├─ ExerciseLibraryWindow.java
│     ├─ FacadePanel.java
│     ├─ MainWindow.java
│     ├─ PrototypeWindow.java
│     ├─ ProxyPanel.java
│     ├─ WorkoutBuilderWindow.java
│     └─ WorkoutHistoryWindow.java
├─ STRUCTURAL_PATTERNS_DEFENSE_GUIDE.md
└─ UI_UPGRADE_INFO.md

```
```
fitness-app
├─ ADVANCED_BUILDER_V4.md
├─ ARCHITECTURE.md
├─ bin
│  ├─ adapter
│  │  ├─ CSVWorkoutAdapter.class
│  │  ├─ FitBitAdapter.class
│  │  ├─ JSONWorkoutAdapter.class
│  │  └─ WorkoutImporter.class
│  ├─ builder
│  │  └─ WorkoutBuilder.class
│  ├─ command
│  │  ├─ AddExerciseCommand.class
│  │  ├─ CommandHistory$1.class
│  │  ├─ CommandHistory.class
│  │  ├─ RemoveExerciseCommand.class
│  │  ├─ WorkoutCommand.class
│  │  └─ WorkoutEditor.class
│  ├─ composite
│  │  ├─ MonthlyCourse.class
│  │  ├─ WeeklyProgram.class
│  │  ├─ WorkoutItem.class
│  │  └─ WorkoutProgramComponent.class
│  ├─ database
│  │  └─ WorkoutDatabase.class
│  ├─ decorator
│  │  ├─ BasicWorkout.class
│  │  ├─ CooldownDecorator.class
│  │  ├─ MusicDecorator.class
│  │  ├─ PremiumDecorator.class
│  │  ├─ WarmupDecorator.class
│  │  ├─ WorkoutComponent.class
│  │  └─ WorkoutDecorator.class
│  ├─ facade
│  │  └─ WorkoutProgramFacade.class
│  ├─ factory
│  │  └─ ExerciseFactory.class
│  ├─ Main.class
│  ├─ model
│  │  ├─ AbstractExercise.class
│  │  ├─ CardioExercise.class
│  │  ├─ Exercise.class
│  │  ├─ ExerciseType.class
│  │  ├─ MuscleGroup.class
│  │  ├─ StrengthExercise.class
│  │  ├─ Workout.class
│  │  ├─ WorkoutGoal.class
│  │  └─ YogaExercise.class
│  ├─ observer
│  │  ├─ AchievementNotifier.class
│  │  ├─ MotivationMessenger.class
│  │  ├─ ProgressEvent.class
│  │  ├─ ProgressObserver.class
│  │  ├─ ProgressTracker.class
│  │  ├─ StatisticsUpdater.class
│  │  └─ WorkoutLogger.class
│  ├─ proxy
│  │  ├─ ExerciseProxy.class
│  │  ├─ PremiumExercise.class
│  │  └─ RealPremiumExercise.class
│  ├─ state
│  │  ├─ AdvancedState.class
│  │  ├─ BeginnerState.class
│  │  ├─ IntermediateState.class
│  │  ├─ UserProfile.class
│  │  └─ UserState.class
│  ├─ strategy
│  │  ├─ EnduranceStrategy.class
│  │  ├─ FlexibilityStrategy.class
│  │  ├─ MuscleGainStrategy.class
│  │  ├─ WeightLossStrategy.class
│  │  ├─ WorkoutPlanner.class
│  │  └─ WorkoutStrategy.class
│  ├─ template
│  │  ├─ EveningWorkout.class
│  │  ├─ IntensiveWorkout.class
│  │  ├─ MorningWorkout.class
│  │  ├─ RecoveryWorkout.class
│  │  └─ WorkoutTemplate.class
│  └─ ui
│     ├─ AdapterPanel$1.class
│     ├─ AdapterPanel$2.class
│     ├─ AdapterPanel.class
│     ├─ CommandPanel$1.class
│     ├─ CommandPanel$2.class
│     ├─ CommandPanel.class
│     ├─ CompositePanel$1.class
│     ├─ CompositePanel$2.class
│     ├─ CompositePanel.class
│     ├─ DecoratorPanel$1.class
│     ├─ DecoratorPanel$2.class
│     ├─ DecoratorPanel.class
│     ├─ ExerciseLibraryWindow$GradientPanel.class
│     ├─ ExerciseLibraryWindow.class
│     ├─ FacadePanel$1.class
│     ├─ FacadePanel$2.class
│     ├─ FacadePanel.class
│     ├─ MainWindow$1.class
│     ├─ MainWindow$2.class
│     ├─ MainWindow$3.class
│     ├─ MainWindow$4.class
│     ├─ MainWindow$GradientPanel.class
│     ├─ MainWindow.class
│     ├─ ObserverPanel$1.class
│     ├─ ObserverPanel$2.class
│     ├─ ObserverPanel.class
│     ├─ PrototypeWindow.class
│     ├─ ProxyPanel$1.class
│     ├─ ProxyPanel$2.class
│     ├─ ProxyPanel.class
│     ├─ StatePanel$1.class
│     ├─ StatePanel$2.class
│     ├─ StatePanel.class
│     ├─ StrategyPanel$1.class
│     ├─ StrategyPanel$2.class
│     ├─ StrategyPanel.class
│     ├─ TemplatePanel$1.class
│     ├─ TemplatePanel$2.class
│     ├─ TemplatePanel.class
│     ├─ WorkoutBuilderWindow$1.class
│     ├─ WorkoutBuilderWindow$GradientPanel.class
│     ├─ WorkoutBuilderWindow.class
│     └─ WorkoutHistoryWindow.class
├─ DEFENSE_CHEATSHEET.md
├─ DOWNLOAD_CORRECT_LIBRARIES.md
├─ fitness_app.db
├─ FITNESS_APP_INTEGRATION_GUIDE.md
├─ javafiles.txt
├─ lib
│  ├─ slf4j-api-2.0.9.jar
│  ├─ slf4j-simple-2.0.9.jar
│  └─ sqlite-jdbc-3.44.1.0.jar
├─ PATTERNS_EXPLANATION.md
├─ PROJECT_SUMMARY.md
├─ README.md
├─ README_START_HERE.md
├─ run.bat
├─ setup-and-run.ps1
├─ SETUP_GUIDE.md
├─ SINGLE_PAGE_APP_V3.md
├─ src
│  ├─ adapter
│  │  ├─ CSVWorkoutAdapter.java
│  │  ├─ FitBitAdapter.java
│  │  ├─ JSONWorkoutAdapter.java
│  │  └─ WorkoutImporter.java
│  ├─ builder
│  │  └─ WorkoutBuilder.java
│  ├─ command
│  │  ├─ AddExerciseCommand.java
│  │  ├─ CommandHistory.java
│  │  ├─ RemoveExerciseCommand.java
│  │  ├─ WorkoutCommand.java
│  │  └─ WorkoutEditor.java
│  ├─ composite
│  │  ├─ MonthlyCourse.java
│  │  ├─ WeeklyProgram.java
│  │  ├─ WorkoutItem.java
│  │  └─ WorkoutProgramComponent.java
│  ├─ database
│  │  └─ WorkoutDatabase.java
│  ├─ decorator
│  │  ├─ BasicWorkout.java
│  │  ├─ CooldownDecorator.java
│  │  ├─ MusicDecorator.java
│  │  ├─ PremiumDecorator.java
│  │  ├─ WarmupDecorator.java
│  │  ├─ WorkoutComponent.java
│  │  └─ WorkoutDecorator.java
│  ├─ facade
│  │  └─ WorkoutProgramFacade.java
│  ├─ factory
│  │  └─ ExerciseFactory.java
│  ├─ Main.java
│  ├─ model
│  │  ├─ AbstractExercise.java
│  │  ├─ CardioExercise.java
│  │  ├─ Exercise.java
│  │  ├─ ExerciseType.java
│  │  ├─ MuscleGroup.java
│  │  ├─ StrengthExercise.java
│  │  ├─ Workout.java
│  │  ├─ WorkoutGoal.java
│  │  └─ YogaExercise.java
│  ├─ observer
│  │  ├─ AchievementNotifier.java
│  │  ├─ MotivationMessenger.java
│  │  ├─ ProgressEvent.java
│  │  ├─ ProgressObserver.java
│  │  ├─ ProgressTracker.java
│  │  ├─ StatisticsUpdater.java
│  │  └─ WorkoutLogger.java
│  ├─ proxy
│  │  ├─ ExerciseProxy.java
│  │  ├─ PremiumExercise.java
│  │  └─ RealPremiumExercise.java
│  ├─ state
│  │  ├─ AdvancedState.java
│  │  ├─ BeginnerState.java
│  │  ├─ IntermediateState.java
│  │  ├─ UserProfile.java
│  │  └─ UserState.java
│  ├─ strategy
│  │  ├─ EnduranceStrategy.java
│  │  ├─ FlexibilityStrategy.java
│  │  ├─ MuscleGainStrategy.java
│  │  ├─ WeightLossStrategy.java
│  │  ├─ WorkoutPlanner.java
│  │  └─ WorkoutStrategy.java
│  ├─ template
│  │  ├─ EveningWorkout.java
│  │  ├─ IntensiveWorkout.java
│  │  ├─ MorningWorkout.java
│  │  ├─ RecoveryWorkout.java
│  │  └─ WorkoutTemplate.java
│  └─ ui
│     ├─ AdapterPanel.java
│     ├─ CommandPanel.java
│     ├─ CompositePanel.java
│     ├─ DecoratorPanel.java
│     ├─ ExerciseLibraryWindow.java
│     ├─ FacadePanel.java
│     ├─ MainWindow.java
│     ├─ ObserverPanel.java
│     ├─ PrototypeWindow.java
│     ├─ ProxyPanel.java
│     ├─ StatePanel.java
│     ├─ StrategyPanel.java
│     ├─ TemplatePanel.java
│     ├─ WorkoutBuilderWindow.java
│     └─ WorkoutHistoryWindow.java
├─ STRUCTURAL_PATTERNS_DEFENSE_GUIDE.md
└─ UI_UPGRADE_INFO.md

```