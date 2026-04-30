package ui;

import decorator.*;
import model.Workout;
import database.WorkoutDatabase;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/**
 * GUI панель для демонстрации паттерна DECORATOR
 * 
 * Показывает как можно динамически добавлять функциональность
 * к объектам с помощью декораторов.
 */
public class DecoratorPanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_BLUE = new Color(59, 130, 246);
    private static final Color ACCENT_GREEN = new Color(34, 197, 94);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private WorkoutDatabase database;
    private JComboBox<String> workoutComboBox;
    private JCheckBox warmupCheckBox;
    private JCheckBox cooldownCheckBox;
    private JCheckBox premiumCheckBox;
    private JCheckBox musicCheckBox;
    private JTextArea resultArea;
    private JLabel durationLabel;
    private JLabel caloriesLabel;
    private JLabel costLabel;
    
    private WorkoutComponent currentWorkout;
    
    public DecoratorPanel() {
        this.database = WorkoutDatabase.getInstance();
        
        
        setLayout(new BorderLayout(20, 20));
        setBackground(BG_DARK);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel title = new JLabel("🎨 Decorator - Улучшения тренировок");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Динамически добавляй функциональность к тренировкам!");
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
        
        JLabel label = new JLabel("Выбери базовую тренировку:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        // Выбор тренировки
        workoutComboBox = new JComboBox<>();
        workoutComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loadWorkouts();
        
        // Чекбоксы для декораторов
        JPanel decoratorsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        decoratorsPanel.setOpaque(false);
        decoratorsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 2),
            "Добавить улучшения:",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT_WHITE
        ));
        
        warmupCheckBox = createStyledCheckBox("🔥 Разминка (+10 мин, +50 ккал)");
        cooldownCheckBox = createStyledCheckBox("❄️ Заминка (+5 мин, +30 ккал)");
        premiumCheckBox = createStyledCheckBox("⭐ Premium (+50% эффект, $9.99)");
        musicCheckBox = createStyledCheckBox("🎵 Музыка (+10% мотивация, $2.99)");
        
        decoratorsPanel.add(warmupCheckBox);
        decoratorsPanel.add(cooldownCheckBox);
        decoratorsPanel.add(premiumCheckBox);
        decoratorsPanel.add(musicCheckBox);
        
        // Кнопка применения
        JButton applyButton = createStyledButton("✨ Применить улучшения");
        applyButton.addActionListener(e -> applyDecorators());
        
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);
        topPanel.add(label, BorderLayout.NORTH);
        topPanel.add(workoutComboBox, BorderLayout.CENTER);
        
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setOpaque(false);
        centerPanel.add(decoratorsPanel, BorderLayout.CENTER);
        centerPanel.add(applyButton, BorderLayout.SOUTH);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(createMetricsPanel(), BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createMetricsPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT_GREEN, 2),
            "Итоговые характеристики:",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT_WHITE
        ));
        
        durationLabel = createMetricLabel("⏱️ Длительность: 0 мин");
        caloriesLabel = createMetricLabel("🔥 Калории: 0 ккал");
        costLabel = createMetricLabel("💰 Стоимость: $0.00");
        
        panel.add(durationLabel);
        panel.add(caloriesLabel);
        panel.add(costLabel);
        
        return panel;
    }
    
    private JLabel createMetricLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Consolas", Font.BOLD, 14));
        label.setForeground(TEXT_WHITE);
        return label;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("📋 Полная информация:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        resultArea.setBackground(new Color(15, 23, 42));
        resultArea.setForeground(TEXT_WHITE);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setText("Выбери тренировку и добавь улучшения чтобы увидеть результат!");
        
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_BLUE, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void loadWorkouts() {
        workoutComboBox.removeAllItems();
        List<String> workouts = database.getAllWorkoutsInfo();
        
        if (workouts.isEmpty()) {
            workoutComboBox.addItem("(Нет тренировок - создайте в Конструкторе)");
        } else {
            for (String workout : workouts) {
                // Извлекаем только название
                String name = workout.split("\\|")[0].trim();
                workoutComboBox.addItem(name);
            }
        }
    }
    
    private void applyDecorators() {
        String selectedName = (String) workoutComboBox.getSelectedItem();
        if (selectedName == null || selectedName.contains("Нет тренировок")) {
            JOptionPane.showMessageDialog(this, 
                "Сначала создайте тренировку в Конструкторе!",
                "Нет тренировок", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Получаем базовую тренировку из БД
        Workout baseWorkout = findWorkoutByName(selectedName);
        if (baseWorkout == null) {
            JOptionPane.showMessageDialog(this, "Тренировка не найдена!");
            return;
        }
        
        // Создаем базовый компонент
        currentWorkout = new BasicWorkout(baseWorkout);
        
        // Применяем декораторы (паттерн Decorator в действии!)
        if (warmupCheckBox.isSelected()) {
            currentWorkout = new WarmupDecorator(currentWorkout);
        }
        
        if (cooldownCheckBox.isSelected()) {
            currentWorkout = new CooldownDecorator(currentWorkout);
        }
        
        if (premiumCheckBox.isSelected()) {
            currentWorkout = new PremiumDecorator(currentWorkout);
        }
        
        if (musicCheckBox.isSelected()) {
            currentWorkout = new MusicDecorator(currentWorkout);
        }
        
        // Показываем результат
        displayResult();
    }
    
    private void displayResult() {
        if (currentWorkout == null) return;
        
        // Обновляем метрики
        durationLabel.setText("⏱️ Длительность: " + currentWorkout.getDuration() + " мин");
        caloriesLabel.setText("🔥 Калории: " + currentWorkout.getCalories() + " ккал");
        costLabel.setText("💰 Стоимость: $" + String.format("%.2f", currentWorkout.getCost()));
        
        // Показываем полную информацию
        resultArea.setText(currentWorkout.getFullInfo());
        
        // Демонстрационное сообщение для защиты
        showPatternDemo();
    }
    
    private void showPatternDemo() {
        StringBuilder demo = new StringBuilder();
        demo.append("✨ ПАТТЕРН DECORATOR В ДЕЙСТВИИ!\n\n");
        demo.append("Базовая тренировка динамически обернута декораторами:\n\n");
        
        if (warmupCheckBox.isSelected()) {
            demo.append("🔥 WarmupDecorator\n");
        }
        if (cooldownCheckBox.isSelected()) {
            demo.append("❄️ CooldownDecorator\n");
        }
        if (premiumCheckBox.isSelected()) {
            demo.append("⭐ PremiumDecorator\n");
        }
        if (musicCheckBox.isSelected()) {
            demo.append("🎵 MusicDecorator\n");
        }
        
        demo.append("\nКаждый декоратор добавляет свою функциональность,\n");
        demo.append("не меняя базовый объект!");
        
        System.out.println(demo.toString());
    }
    
    private Workout findWorkoutByName(String name) {
        // Простой поиск - в реальном приложении сделать через БД
        try {
            List<Workout> workouts = database.getAllWorkouts();
            for (Workout w : workouts) {
                if (w.getName().equals(name)) {
                    return w;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private JCheckBox createStyledCheckBox(String text) {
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
        button.setBackground(ACCENT_BLUE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 40));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_BLUE.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_BLUE);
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
