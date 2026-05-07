package ui;

import observer.*;
import model.Workout;
import builder.WorkoutBuilder;
import factory.ExerciseFactory;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ObserverPanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_YELLOW = new Color(234, 179, 8);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private Runnable backToMenuAction;
    private ProgressTracker tracker;
    private JCheckBox achievementCheckBox, statsCheckBox, motivationCheckBox, loggerCheckBox;
    private JTextArea notificationsArea;
    private JLabel workoutsLabel, caloriesLabel;
    
    public ObserverPanel(Runnable backToMenuAction) {
        this.backToMenuAction = backToMenuAction;
        this.tracker = new ProgressTracker();
        
        setLayout(new BorderLayout(20, 20));
        setBackground(BG_DARK);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel title = new JLabel("🔔 Observer - Система уведомлений");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Наблюдатели автоматически реагируют на события");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(TEXT_GRAY);
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);
        
        panel.add(textPanel, BorderLayout.WEST);
        panel.add(createBackButton(), BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0));
        panel.setOpaque(false);
        
        panel.add(createLeftPanel());
        panel.add(createRightPanel());
        
        return panel;
    }
    
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("Подписчики (Observers):");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        JPanel observersPanel = createObserversPanel();
        JPanel statsPanel = createStatsPanel();
        JButton completeButton = createStyledButton("✅ Завершить тренировку");
        completeButton.addActionListener(e -> completeWorkout());
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(observersPanel, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.add(statsPanel, BorderLayout.NORTH);
        bottomPanel.add(completeButton, BorderLayout.SOUTH);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createObserversPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        achievementCheckBox = createCheckBox("🏆 Отслеживание достижений");
        statsCheckBox = createCheckBox("📊 Обновление статистики");
        motivationCheckBox = createCheckBox("💪 Мотивационные сообщения");
        loggerCheckBox = createCheckBox("📝 Журнал тренировок");
        
        achievementCheckBox.setSelected(true);
        statsCheckBox.setSelected(true);
        
        panel.add(achievementCheckBox);
        panel.add(statsCheckBox);
        panel.add(motivationCheckBox);
        panel.add(loggerCheckBox);
        
        return panel;
    }
    
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT_YELLOW, 2),
            "Статистика:",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT_WHITE
        ));
        
        workoutsLabel = new JLabel("Тренировок: 0");
        workoutsLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        workoutsLabel.setForeground(TEXT_WHITE);
        
        caloriesLabel = new JLabel("Калорий: 0 ккал");
        caloriesLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        caloriesLabel.setForeground(TEXT_WHITE);
        
        panel.add(workoutsLabel);
        panel.add(caloriesLabel);
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("🔔 Уведомления:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        notificationsArea = new JTextArea();
        notificationsArea.setEditable(false);
        notificationsArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        notificationsArea.setBackground(BG_DARK);
        notificationsArea.setForeground(TEXT_WHITE);
        notificationsArea.setLineWrap(true);
        notificationsArea.setWrapStyleWord(true);
        notificationsArea.setText(
            "🔔 ПАТТЕРН OBSERVER\n\n" +
            "Выбери наблюдателей и нажми 'Завершить тренировку'\n\n" +
            "Все подписанные наблюдатели получат уведомление автоматически!"
        );
        
        JScrollPane scrollPane = new JScrollPane(notificationsArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_YELLOW, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void completeWorkout() {
        // Подписываем выбранных наблюдателей
        tracker = new ProgressTracker();
        
        if (achievementCheckBox.isSelected()) {
            tracker.attach(new AchievementNotifier());
        }
        if (statsCheckBox.isSelected()) {
            tracker.attach(new StatisticsUpdater());
        }
        if (motivationCheckBox.isSelected()) {
            tracker.attach(new MotivationMessenger());
        }
        if (loggerCheckBox.isSelected()) {
            tracker.attach(new WorkoutLogger());
        }
        
        // Создаём тестовую тренировку
        ExerciseFactory factory = new ExerciseFactory();
        WorkoutBuilder builder = new WorkoutBuilder();
        builder.setName("Тренировка #" + (tracker.getTotalWorkouts() + 1));
        builder.setDescription("Тестовая тренировка");
        builder.setGoal("Тест Observer");
        builder.addExercise(factory.createCardioExercise("Бег", "Кардио", 30, 6.0));
        Workout workout = builder.build();
        
        // Завершаем тренировку - наблюдатели получат уведомления!
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream old = System.out;
        System.setOut(ps);
        
        tracker.workoutCompleted(workout);
        
        System.out.flush();
        System.setOut(old);
        
        String output = baos.toString();
        notificationsArea.setText(output);
        
        workoutsLabel.setText("Тренировок: " + tracker.getTotalWorkouts());
        caloriesLabel.setText("Калорий: " + tracker.getTotalCalories() + " ккал");
    }
    
    private JCheckBox createCheckBox(String text) {
        JCheckBox checkBox = new JCheckBox(text);
        checkBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        checkBox.setForeground(TEXT_WHITE);
        checkBox.setOpaque(false);
        checkBox.setFocusPainted(false);
        return checkBox;
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_YELLOW);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 40));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_YELLOW.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_YELLOW);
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
            if (backToMenuAction != null) {
                backToMenuAction.run();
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
