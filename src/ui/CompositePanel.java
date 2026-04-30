package ui;

import composite.*;
import model.*;
import builder.WorkoutBuilder;
import factory.ExerciseFactory;
import database.WorkoutDatabase;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.*;
import java.awt.*;
import java.util.List;

/**
 * GUI панель для демонстрации паттерна COMPOSITE
 * 
 * Показывает иерархическую структуру:
 * Курс → Недели → Тренировки → Упражнения
 */
public class CompositePanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_BLUE = new Color(59, 130, 246);
    private static final Color ACCENT_PURPLE = new Color(168, 85, 247);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private JTree courseTree;
    private DefaultMutableTreeNode rootNode;
    private JTextArea infoArea;
    private JLabel totalWorkoutsLabel;
    private JLabel totalDurationLabel;
    private JLabel totalCaloriesLabel;
    
    private MonthlyCourse currentCourse;
    private WorkoutDatabase database;
    private ExerciseFactory factory;
    private WorkoutBuilder builder;
    
    public CompositePanel() {
        this.database = WorkoutDatabase.getInstance();
        this.factory = new ExerciseFactory();
        this.builder = new WorkoutBuilder();
        
        
        setLayout(new BorderLayout(20, 20));
        setBackground(BG_DARK);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel title = new JLabel("📚 Composite - Программы и курсы");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Иерархическая структура: Курс → Недели → Тренировки");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(TEXT_GRAY);
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);
        
        JButton createButton = createStyledButton("✨ Создать пример курса");
        createButton.addActionListener(e -> createSampleCourse());
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);
        rightPanel.add(createButton);
        rightPanel.add(createBackButton());

        panel.add(textPanel, BorderLayout.WEST);
        panel.add(rightPanel, BorderLayout.EAST);

return panel;
    }
    
    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0));
        panel.setOpaque(false);
        
        panel.add(createTreePanel());
        panel.add(createInfoPanel());
        
        return panel;
    }
    
    private JPanel createTreePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("🌳 Структура курса:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        // Дерево для отображения иерархии
        rootNode = new DefaultMutableTreeNode("Нажми 'Создать пример курса'");
        courseTree = new JTree(rootNode);
        courseTree.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        courseTree.setBackground(BG_DARK);
        courseTree.setForeground(TEXT_WHITE);
        courseTree.addTreeSelectionListener(e -> onNodeSelected());
        
        JScrollPane scrollPane = new JScrollPane(courseTree);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_BLUE, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(createStatsPanel(), BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT_PURPLE, 2),
            "Статистика курса:",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT_WHITE
        ));
        
        totalWorkoutsLabel = createMetricLabel("📝 Тренировок: 0");
        totalDurationLabel = createMetricLabel("⏱️ Время: 0 мин");
        totalCaloriesLabel = createMetricLabel("🔥 Калории: 0 ккал");
        
        panel.add(totalWorkoutsLabel);
        panel.add(totalDurationLabel);
        panel.add(totalCaloriesLabel);
        
        return panel;
    }
    
    private JLabel createMetricLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Consolas", Font.BOLD, 13));
        label.setForeground(TEXT_WHITE);
        return label;
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("ℹ️ Подробная информация:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        infoArea.setBackground(BG_DARK);
        infoArea.setForeground(TEXT_WHITE);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setText("Создайте курс или выберите элемент в дереве!");
        
        JScrollPane scrollPane = new JScrollPane(infoArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_PURPLE, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void createSampleCourse() {
        System.out.println("🎨 ДЕМОНСТРАЦИЯ ПАТТЕРНА COMPOSITE");
        System.out.println("Создаю иерархическую структуру...\n");
        
        // Создаем курс (Composite верхнего уровня)
        currentCourse = new MonthlyCourse(
            "Похудение за месяц",
            "4-недельная программа для эффективного снижения веса",
            "Похудение"
        );
        
        // Создаем 4 недели
        for (int week = 1; week <= 4; week++) {
            WeeklyProgram weekProgram = createWeekProgram(week);
            currentCourse.add(weekProgram); // Паттерн Composite: добавляем дочерний элемент!
        }
        
        // Отображаем структуру
        currentCourse.display(0); // Рекурсивный обход!
        
        updateTree();
        updateStats();
        showCourseInfo();
        
        JOptionPane.showMessageDialog(this,
            "✅ Курс создан!\n\n" +
            "Паттерн Composite позволяет:\n" +
            "• Работать с иерархией объектов\n" +
            "• Единообразно обрабатывать листья и контейнеры\n" +
            "• Рекурсивно вычислять характеристики\n\n" +
            "Попробуй кликнуть на разные элементы дерева!",
            "Composite Pattern",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private WeeklyProgram createWeekProgram(int weekNum) {
        String description = getWeekDescription(weekNum);
        WeeklyProgram week = new WeeklyProgram(weekNum, description);
        
        // Добавляем 3 тренировки в неделю
        for (int day = 1; day <= 3; day++) {
            Workout workout = createSampleWorkout(weekNum, day);
            WorkoutItem item = new WorkoutItem(workout, day);
            week.add(item); // Паттерн Composite: добавляем лист!
        }
        
        return week;
    }
    
    private String getWeekDescription(int week) {
        switch (week) {
            case 1: return "Адаптация - легкая нагрузка";
            case 2: return "Прогресс - средняя нагрузка";
            case 3: return "Интенсив - высокая нагрузка";
            case 4: return "Закрепление - умеренная нагрузка";
            default: return "Тренировочная неделя";
        }
    }
    
    private Workout createSampleWorkout(int week, int day) {
        builder.reset();
        builder.setName("Неделя " + week + " - День " + day);
        builder.setDescription("Тренировка по программе похудения");
        builder.setGoal("Похудение");
        
        // Разные упражнения для разнообразия
        switch (day) {
            case 1: // Кардио
                builder.addExercise(factory.createCardioExercise(
                    "Бег", "Кардио-сессия", 30, 6.0));
                builder.addExercise(factory.createCardioExercise(
                    "Велосипед", "Кардио", 20, 5.0));
                break;
            case 2: // Силовая
                builder.addExercise(factory.createStrengthExercise(
                    "Приседания", "Силовая", 3, 15, 40.0, "LEGS"));
                builder.addExercise(factory.createStrengthExercise(
                    "Отжимания", "Силовая", 3, 12, 0.0, "CHEST"));
                break;
            case 3: // Микс
                builder.addExercise(factory.createCardioExercise(
                    "Скакалка", "Кардио", 15, 8.0));
                builder.addExercise(factory.createYogaExercise(
                    "Растяжка", "Восстановление", 20, "Легкий", "Релаксация"));
                break;
        }
        
        return builder.build();
    }
    
    private void updateTree() {
        rootNode.removeAllChildren();
        
        if (currentCourse == null) {
            rootNode.setUserObject("Нажми 'Создать пример курса'");
        } else {
            // Создаем узел курса
            DefaultMutableTreeNode courseNode = new DefaultMutableTreeNode(
                "📘 " + currentCourse.getName());
            courseNode.setUserObject(currentCourse);
            
            // Добавляем недели
            for (WorkoutProgramComponent week : currentCourse.getChildren()) {
                DefaultMutableTreeNode weekNode = new DefaultMutableTreeNode(
                    "📗 " + week.getName());
                weekNode.setUserObject(week);
                
                // Добавляем дни
                for (WorkoutProgramComponent day : week.getChildren()) {
                    DefaultMutableTreeNode dayNode = new DefaultMutableTreeNode(
                        "📝 " + day.getName());
                    dayNode.setUserObject(day);
                    weekNode.add(dayNode);
                }
                
                courseNode.add(weekNode);
            }
            
            rootNode.add(courseNode);
        }
        
        ((DefaultTreeModel) courseTree.getModel()).reload();
        expandAllNodes();
    }
    
    private void expandAllNodes() {
        for (int i = 0; i < courseTree.getRowCount(); i++) {
            courseTree.expandRow(i);
        }
    }
    
    private void updateStats() {
        if (currentCourse == null) {
            totalWorkoutsLabel.setText("📝 Тренировок: 0");
            totalDurationLabel.setText("⏱️ Время: 0 мин");
            totalCaloriesLabel.setText("🔥 Калории: 0 ккал");
        } else {
            // Паттерн Composite: рекурсивное вычисление!
            totalWorkoutsLabel.setText("📝 Тренировок: " + currentCourse.getWorkoutCount());
            totalDurationLabel.setText("⏱️ Время: " + currentCourse.getTotalDuration() + 
                                      " мин (" + currentCourse.getTotalDuration() / 60 + "ч)");
            totalCaloriesLabel.setText("🔥 Калории: " + currentCourse.getTotalCalories() + " ккал");
        }
    }
    
    private void showCourseInfo() {
        if (currentCourse != null) {
            infoArea.setText(currentCourse.getInfo());
        }
    }
    
    private void onNodeSelected() {
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) 
            courseTree.getLastSelectedPathComponent();
        
        if (node == null || node.getUserObject() == null) return;
        
        Object obj = node.getUserObject();
        if (obj instanceof WorkoutProgramComponent) {
            WorkoutProgramComponent component = (WorkoutProgramComponent) obj;
            infoArea.setText(component.getInfo());
            
            System.out.println("\n🔍 Выбран элемент: " + component.getName());
            System.out.println("   Тренировок: " + component.getWorkoutCount());
            System.out.println("   Время: " + component.getTotalDuration() + " мин");
            System.out.println("   Калории: " + component.getTotalCalories() + " ккал");
        }
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_PURPLE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_PURPLE.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_PURPLE);
            }
        });
        
        return button;
    }

    private JButton createBackButton() {
    JButton backButton = new JButton("← Назад");
    backButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
    backButton.setForeground(Color.WHITE);
    backButton.setBackground(new Color(100, 116, 139));
    backButton.setFocusPainted(false);
    backButton.setBorderPainted(false);
    backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    backButton.setPreferredSize(new Dimension(120, 40));
    
    backButton.addActionListener(e -> {
        // Находим MainWindow
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window instanceof MainWindow) {
            MainWindow mainWindow = (MainWindow) window;
            mainWindow.showPanel("MAIN_MENU");
        }
    });
    
    backButton.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            backButton.setBackground(new Color(71, 85, 105));
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            backButton.setBackground(new Color(100, 116, 139));
        }
    });
    
    return backButton;
}
}
