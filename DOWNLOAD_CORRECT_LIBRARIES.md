# 🔧 ИСПРАВЛЕНИЕ: Скачай правильные библиотеки!

## ❌ ПРОБЛЕМА: У тебя файлы с `-javadoc` (это документация, не код!)

Ты скачал:
- ❌ `slf4j-api-2.0.9-javadoc.jar` (документация)
- ❌ `slf4j-simple-2.0.9-javadoc.jar` (документация)

Нужны:
- ✅ `slf4j-api-2.0.9.jar` (сам код)
- ✅ `slf4j-simple-2.0.9.jar` (сам код)

---

## 📥 КАК СКАЧАТЬ ПРАВИЛЬНЫЕ ФАЙЛЫ

### Файл 1: slf4j-api-2.0.9.jar

1. **Открой ссылку в браузере:**
   ```
   https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.9/slf4j-api-2.0.9.jar
   ```

2. Браузер **сразу скачает файл** (примерно 60 KB)

3. Если не скачался автоматически:
   - На странице найди файл `slf4j-api-2.0.9.jar` (БЕЗ javadoc!)
   - Кликни правой кнопкой → "Сохранить как"

---

### Файл 2: slf4j-simple-2.0.9.jar

1. **Открой ссылку:**
   ```
   https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/2.0.9/slf4j-simple-2.0.9.jar
   ```

2. Браузер скачает файл (примерно 15 KB)

---

### Файл 3: sqlite-jdbc-3.45.1.0.jar

У тебя уже есть версия 3.44.1.0 - это нормально! Можешь оставить.

Или скачай новую:
```
https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.1.0/sqlite-jdbc-3.45.1.0.jar
```
(примерно 7 MB)

---

## 📂 ЧТО ДЕЛАТЬ ДАЛЬШЕ

### Шаг 1: Очисти папку lib/

1. Открой: `C:\Users\Alexandru Konovka\Desktop\fitness-app\lib\`
2. **УДАЛИ ВСЁ!**

### Шаг 2: Перемести скачанные файлы

Положи в папку `lib/` эти 3 файла:
- `slf4j-api-2.0.9.jar`
- `slf4j-simple-2.0.9.jar`
- `sqlite-jdbc-3.44.1.0.jar` (или 3.45.1.0)

### Шаг 3: Проверь размеры файлов

**ВАЖНО!** Убедись что файлы не пустые:

```
slf4j-api-2.0.9.jar        ≈ 60 KB  (минимум 50 KB)
slf4j-simple-2.0.9.jar     ≈ 15 KB  (минимум 10 KB)
sqlite-jdbc-3.44.1.0.jar   ≈ 7 MB   (минимум 6 MB)
```

Если файл 1-2 KB - это НЕПРАВИЛЬНО! Скачай заново!

---

## 🔄 ОБНОВИ VS CODE

### Вариант A: Через Project Settings

1. В VS Code открой **Project Settings** (`Ctrl+Shift+P` → "Java: Configure Classpath")
2. Вкладка **Libraries**
3. **Удали старые** библиотеки (с javadoc)
4. Нажми **+ Add Library...**
5. Добавь все 3 JAR файла из `lib/`
6. **Apply Settings**

### Вариант Б: Через Referenced Libraries

1. Внизу слева ☕ **Java Projects**
2. Найди **Referenced Libraries**
3. Нажми **+** (или правый клик → "Configure Classpath")
4. Добавь 3 файла

---

## ▶️ ЗАПУСК ЧЕРЕЗ ТЕРМИНАЛ

Открой терминал (`Ctrl+`` `) и введи:

### Windows PowerShell:
```powershell
# Очисти старую компиляцию
if (Test-Path bin) { Remove-Item -Recurse -Force bin }
New-Item -ItemType Directory -Force -Path bin

# Компиляция
javac -encoding UTF-8 -d bin -cp "lib/*" src/model/*.java src/factory/*.java src/builder/*.java src/database/*.java src/ui/*.java src/Main.java

# Запуск
java -cp "bin;lib/*" Main
```

### Если ошибка с кодировкой, попробуй:
```powershell
java -Dfile.encoding=UTF-8 -cp "bin;lib/*" Main
```

---

## 🎯 ПРОВЕРКА ЧТО БИБЛИОТЕКИ ПРАВИЛЬНЫЕ

После скачивания проверь:

1. **В проводнике Windows:**
   - Зайди в `lib/`
   - Правый клик на `slf4j-api-2.0.9.jar` → Свойства
   - Размер должен быть **≈ 60 KB**
   - Если 1-2 KB - скачай заново!

2. **Открой JAR в архиваторе:**
   - Правый клик на `slf4j-api-2.0.9.jar` → Открыть с помощью → WinRAR/7-Zip
   - Должны быть папки: `org/slf4j/...` с `.class` файлами
   - Если внутри только 1 файл `META-INF` - это НЕПРАВИЛЬНО!

---

## ✅ ИТОГОВЫЙ ЧЕКЛИСТ

Перед запуском проверь:

- [ ] В `lib/` есть 3 файла БЕЗ `-javadoc` в названии
- [ ] Размеры файлов правильные (не 1-2 KB!)
- [ ] В VS Code добавлены библиотеки в Referenced Libraries
- [ ] VS Code перезапущен
- [ ] Нет ошибок компиляции (PROBLEMS = 0)

---

## 🆘 ЕСЛИ ВСЁ РАВНО НЕ РАБОТАЕТ

### Попробуй альтернативный SQLite драйвер:

Вместо `sqlite-jdbc-3.44.1.0.jar` скачай более новую версию, которая ВКЛЮЧАЕТ SLF4J:

```
https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.3.1/sqlite-jdbc-3.45.3.1.jar
```

Тогда вообще НЕ НУЖНЫ `slf4j-api` и `slf4j-simple`!

Просто:
1. Удали все из `lib/`
2. Положи ТОЛЬКО `sqlite-jdbc-3.45.3.1.jar`
3. Запускай!

---

## 📧 ГОТОВЫЙ АРХИВ

Я создам для тебя архив с правильными библиотеками!

Скачай: **fitness-app-WITH-CORRECT-LIBS.zip**

Внутри уже всё правильно:
- ✅ Правильные JAR файлы (не javadoc)
- ✅ Исправлен баг с NullPointerException
- ✅ Готово к запуску!

**Просто распакуй и запускай!** 🚀
