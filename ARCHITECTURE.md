# 📐 Архитектура и диаграммы классов

## 🏗️ Общая архитектура проекта

```
┌─────────────────────────────────────────────────────────┐
│                    UI Layer (Swing)                      │
│  MainWindow, WorkoutBuilderWindow, ExerciseLibraryWindow│
└────────────────────┬────────────────────────────────────┘
                     │
                     ├─── использует ───┐
                     │                   │
      ┌──────────────▼──────────┐  ┌───▼────────────────┐
      │   Builder Layer         │  │  Factory Layer     │
      │  WorkoutBuilder         │  │  ExerciseFactory   │
      └──────────────┬──────────┘  └───┬────────────────┘
                     │                  │
                     │ создает          │ создает
                     │                  │
      ┌──────────────▼──────────────────▼────────────────┐
      │            Model Layer                            │
      │  Exercise, Workout, CardioExercise, etc.         │
      └──────────────┬───────────────────────────────────┘
                     │
                     │ сохраняет
                     │
      ┌──────────────▼──────────┐
      │   Database Layer        │
      │  WorkoutDatabase        │
      │    (Singleton)          │
      └─────────────────────────┘
```

---

## 📦 Детальная структура классов

### 1. Model Layer (Модели данных)

```
                    ┌─────────────────────┐
                    │  <<interface>>      │
                    │     Exercise        │
                    │                     │
                    │ + getName()         │
                    │ + getType()         │
                    │ + getDuration()     │
                    │ + getCalories()     │
                    │ + clone()           │◄────── Prototype
                    └──────────▲──────────┘
                               │
                               │ implements
                               │
                    ┌──────────┴──────────┐
                    │                     │
         ┌──────────┴──────────┐         │
         │  AbstractExercise   │         │
         │   (abstract)        │         │
         │                     │         │
         │ # name              │         │
         │ # type              │         │
         │ # duration          │         │
         └──────────▲──────────┘         │
                    │                     │
         ┌──────────┴──────────────┬─────┴──────┐
         │                         │            │
┌────────┴──────────┐   ┌─────────┴────────┐  ┌┴──────────────┐
│ CardioExercise    │   │ StrengthExercise │  │ YogaExercise  │
│                   │   │                  │  │               │
│ - distanceKm      │   │ - sets           │  │ - difficulty  │
│ - heartRate       │   │ - reps           │  │ - focusArea   │
│                   │   │ - weightKg       │  │               │
│ + clone()         │   │ + clone()        │  │ + clone()     │
└───────────────────┘   └──────────────────┘  └───────────────┘

┌─────────────────────┐
│      Workout        │
│                     │
│ - name              │
│ - exercises: List   │◄────────┐
│ - goal              │         │ содержит
│                     │         │
│ + addExercise()     ├─────────┘
│ + clone()           │◄────── Prototype
└─────────────────────┘
```

### 2. Factory Layer (Factory Method Pattern)

```
┌─────────────────────────────────────────┐
│        ExerciseFactory                  │
│                                         │
│ + createCardioExercise()     ──┐       │
│ + createStrengthExercise()     │       │
│ + createYogaExercise()         │       │
│                                │       │
│ + createExercise(type)         │       │
│ + createPresetExercise(name)   │       │
└────────────────────┬────────────┘       │
                     │                    │
                     │ создает            │
                     │                    │
                     ▼                    │
            ┌─────────────────┐           │
            │    Exercise     │◄──────────┘
            │   implementations│
            └─────────────────┘

Factory Method паттерн:
- Инкапсулирует создание объектов
- Возвращает интерфейс Exercise
- Клиент не знает конкретный класс
```

### 3. Builder Layer (Builder Pattern)

```
┌─────────────────────────────────────────┐
│        WorkoutBuilder                   │
│                                         │
│ - workoutName                           │
│ - workoutDescription                    │
│ - goal                                  │
│ - exercises: List                       │
│ - factory: ExerciseFactory              │
│                                         │
│ + setName(name): this       ◄───┐      │
│ + setGoal(goal): this           │      │
│ + addExercise(ex): this         │ Fluent│
│ + autoFillByGoal(): this        │Interface
│ + addWarmup(): this             │      │
│ + build(): Workout          ◄───┘      │
└────────────────────┬────────────────────┘
                     │
                     │ создает
                     ▼
            ┌─────────────────┐
            │     Workout     │
            └─────────────────┘

Builder Pattern:
- Пошаговое создание сложного объекта
- Fluent interface (цепочка вызовов)
- Валидация перед build()
```

### 4. Database Layer (Singleton Pattern)

```
┌─────────────────────────────────────────┐
│       WorkoutDatabase                   │
│                                         │
│ - static instance ◄─────┐ Singleton    │
│ - connection            │              │
│                         │              │
│ - WorkoutDatabase()     │ Private!     │
│   (private constructor) │              │
│                         │              │
│ + static getInstance(): WorkoutDatabase│
│                         └──────────────┤
│ + saveWorkout(workout)                 │
│ + getAllWorkouts()                     │
│ + getStatistics()                      │
└────────────────────────────────────────┘

Singleton Pattern:
- Только один экземпляр
- Глобальная точка доступа
- Lazy initialization
- Thread-safe (synchronized)
```

### 5. UI Layer (Presentation)

```
┌─────────────────────────────────────────┐
│           MainWindow                    │
│                                         │
│ - database: WorkoutDatabase             │
│                                         │
│ + openWorkoutBuilder()                  │
│ + openExerciseLibrary()                 │
│ + openWorkoutHistory()                  │
└────────────────────┬────────────────────┘
                     │
         ┌───────────┼───────────┬────────────┐
         │           │           │            │
         ▼           ▼           ▼            ▼
┌────────────┐ ┌──────────┐ ┌────────┐ ┌──────────┐
│WorkoutBuilder│ExerciseLib│WorkoutHist│Prototype │
│   Window   │ │  Window  │ │  Window │ │  Window  │
└────────────┘ └──────────┘ └────────┘ └──────────┘
     │              │            │           │
     │              │            │           │
     └──────────────┴────────────┴───────────┘
                     │
                     │ использует
                     ▼
         ┌───────────────────────┐
         │  Factory, Builder,    │
         │  Singleton, Prototype │
         └───────────────────────┘
```

---

## 🔄 Диаграмма взаимодействия паттернов

```
┌─────────────────────────────────────────────────────────┐
│                    User Action                          │
└────────────────────┬────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────┐
│  UI запрашивает создание упражнения                     │
└────────────────────┬────────────────────────────────────┘
                     │
                     ▼
           ┌─────────────────────┐
           │  ExerciseFactory    │ ◄──── Factory Method
           │  создает Exercise   │
           └──────────┬──────────┘
                      │
                      ▼
           ┌─────────────────────┐
           │  Exercise.clone()   │ ◄──── Prototype
           │  клонирует объект   │
           └──────────┬──────────┘
                      │
                      ▼
           ┌─────────────────────┐
           │  WorkoutBuilder     │ ◄──── Builder
           │  собирает Workout   │
           └──────────┬──────────┘
                      │
                      ▼
           ┌─────────────────────┐
           │ WorkoutDatabase     │ ◄──── Singleton
           │ сохраняет в БД      │
           └─────────────────────┘
```

---

## 📊 Таблица применения паттернов

| Паттерн        | Класс                | Когда применяется                    | Проблема, которую решает                  |
|----------------|----------------------|--------------------------------------|-------------------------------------------|
| Factory Method | ExerciseFactory      | Создание упражнений                  | Сложное создание с множеством параметров  |
| Singleton      | WorkoutDatabase      | Доступ к БД                          | Множественные соединения, конфликты       |
| Builder        | WorkoutBuilder       | Создание тренировок                  | Сложный объект с множеством настроек      |
| Prototype      | Exercise, Workout    | Клонирование готовых объектов        | Дорогое создание с нуля                   |

---

## 🎯 Последовательность вызовов (Sequence Diagram)

### Сценарий: Создание и сохранение тренировки

```
User → MainWindow → WorkoutBuilderWindow → WorkoutBuilder → ExerciseFactory → WorkoutDatabase

1. User: нажимает "Создать тренировку"
   │
2. MainWindow: открывает WorkoutBuilderWindow
   │
3. WorkoutBuilderWindow: создает WorkoutBuilder
   │
4. User: заполняет форму и нажимает "Генерация"
   │
5. WorkoutBuilder:
   │  ├─ вызывает ExerciseFactory.createPresetExercise()
   │  ├─ ExerciseFactory возвращает Exercise
   │  ├─ Exercise.clone() создает копии (Prototype)
   │  └─ WorkoutBuilder.build() создает Workout
   │
6. User: нажимает "Сохранить"
   │
7. WorkoutBuilderWindow:
   │  └─ вызывает WorkoutDatabase.getInstance()
   │     └─ WorkoutDatabase.saveWorkout(workout)
   │
8. WorkoutDatabase: сохраняет в SQLite
```

---

## 💡 Расширяемость для будущих паттернов

### Структурные паттерны (следующая часть):

```
Adapter:
┌──────────────────┐
│ FitnessTracker   │◄── интерфейс
└────────▲─────────┘
         │
    ┌────┴────┬────────────┐
    │         │            │
AppleWatch  Fitbit    GoogleFit
  Adapter   Adapter    Adapter
```

### Поведенческие паттерны (следующая часть):

```
Observer:
┌──────────────┐
│   Workout    │
└──────┬───────┘
       │ уведомляет
       ▼
┌──────────────┐
│  Observer    │◄── NotificationObserver
└──────────────┘    ProgressObserver

Strategy:
┌──────────────┐
│ DifficultyStrategy │◄── EasyStrategy
└──────────────┘       MediumStrategy
                       HardStrategy
```

---

## ✅ Чек-лист понимания архитектуры

- [ ] Понимаю, как Factory создает упражнения
- [ ] Понимаю, почему Database - Singleton
- [ ] Понимаю fluent interface в Builder
- [ ] Понимаю, как работает clone() в Prototype
- [ ] Могу объяснить связь между паттернами
- [ ] Понимаю, куда добавить новый функционал
- [ ] Могу нарисовать диаграмму на доске

---

**Готов к защите! 🎓**
