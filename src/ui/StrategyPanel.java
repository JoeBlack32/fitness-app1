package ui;

import strategy.*;
import model.Exercise;
import factory.ExerciseFactory;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class StrategyPanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_TEAL = new Color(20, 184, 166);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private Runnable backToMenuAction;
    private WorkoutPlanner planner;
    private JComboBox<String> strategyComboBox;
    private JComboBox<String> levelComboBox;
    private JSlider durationSlider;
    private JTextArea resultArea;
    private JLabel frequencyLabel;
    
    public StrategyPanel(Runnable backToMenuAction) {
        this.backToMenuAction = backToMenuAction;
        this.planner = new WorkoutPlanner();
        
        setLayout(new BorderLayout(20, 20));
        setBackground(BG_DARK);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel title = new JLabel("🎯 Strategy - Стратегии тренировок");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Взаимозаменяемые алгоритмы для разных целей");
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
        
        JLabel label = new JLabel("Выбери стратегию:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        JPanel formPanel = createFormPanel();
        
        JButton createButton = createStyledButton("✨ Создать тренировку");
        createButton.addActionListener(e -> createWorkout());
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(createButton, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        // Выбор стратегии
        JLabel strategyLabel = new JLabel("Цель тренировки:");
        strategyLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        strategyLabel.setForeground(TEXT_WHITE);
        
        strategyComboBox = new JComboBox<>(new String[] {
            "Похудение (5 раз/неделю)",
            "Набор массы (4 раза/неделю)",
            "Выносливость (6 раз/неделю)",
            "Гибкость (3 раза/неделю)"
        });
        strategyComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        strategyComboBox.setMaximumSize(new Dimension(400, 30));
        strategyComboBox.addActionListener(e -> updateFrequency());
        
        // Уровень
        JLabel levelLabel = new JLabel("Твой уровень:");
        levelLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        levelLabel.setForeground(TEXT_WHITE);
        levelLabel.setBorder(new EmptyBorder(15, 0, 5, 0));
        
        levelComboBox = new JComboBox<>(new String[] {
            "Начинающий", "Средний", "Продвинутый"
        });
        levelComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        levelComboBox.setMaximumSize(new Dimension(400, 30));
        
        // Длительность
        JLabel durationLabel = new JLabel("Длительность: 30 мин");
        durationLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        durationLabel.setForeground(TEXT_WHITE);
        durationLabel.setBorder(new EmptyBorder(15, 0, 5, 0));
        
        durationSlider = new JSlider(20, 90, 30);
        durationSlider.setMajorTickSpacing(10);
        durationSlider.setPaintTicks(true);
        durationSlider.setOpaque(false);
        durationSlider.setForeground(TEXT_WHITE);
        durationSlider.addChangeListener(e -> {
            durationLabel.setText("Длительность: " + durationSlider.getValue() + " мин");
        });
        
        // Частота
        frequencyLabel = new JLabel("Рекомендуется: 5 раз в неделю");
        frequencyLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        frequencyLabel.setForeground(ACCENT_TEAL);
        frequencyLabel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        panel.add(strategyLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(strategyComboBox);
        panel.add(levelLabel);
        panel.add(levelComboBox);
        panel.add(durationLabel);
        panel.add(durationSlider);
        panel.add(frequencyLabel);
        
        return panel;
    }
    
    private void updateFrequency() {
        String selected = (String) strategyComboBox.getSelectedItem();
        if (selected.contains("5 раз")) {
            frequencyLabel.setText("Рекомендуется: 5 раз в неделю");
        } else if (selected.contains("4 раза")) {
            frequencyLabel.setText("Рекомендуется: 4 раза в неделю");
        } else if (selected.contains("6 раз")) {
            frequencyLabel.setText("Рекомендуется: 6 раз в неделю");
        } else if (selected.contains("3 раза")) {
            frequencyLabel.setText("Рекомендуется: 3 раза в неделю");
        }
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("📋 Результат:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        resultArea.setBackground(BG_DARK);
        resultArea.setForeground(TEXT_WHITE);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setText(
            "🎯 ПАТТЕРН STRATEGY\n\n" +
            "Выбери цель и нажми 'Создать тренировку'\n\n" +
            "Strategy позволяет выбирать алгоритм во время выполнения!\n\n" +
            "Одинаковые параметры, разные стратегии = разные тренировки!"
        );
        
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_TEAL, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void createWorkout() {
        String selected = (String) strategyComboBox.getSelectedItem();
        String level = (String) levelComboBox.getSelectedItem();
        int duration = durationSlider.getValue();
        
        // Выбираем стратегию
        WorkoutStrategy strategy = null;
        if (selected.contains("Похудение")) {
            strategy = new WeightLossStrategy();
        } else if (selected.contains("Набор массы")) {
            strategy = new MuscleGainStrategy();
        } else if (selected.contains("Выносливость")) {
            strategy = new EnduranceStrategy();
        } else if (selected.contains("Гибкость")) {
            strategy = new FlexibilityStrategy();
        }
        
        planner.setStrategy(strategy);
        List<Exercise> exercises = planner.createWorkout(duration, level);
        
        // Показываем результат
        displayResult(strategy, exercises, duration);
    }
    
    private void displayResult(WorkoutStrategy strategy, List<Exercise> exercises, int duration) {
        StringBuilder result = new StringBuilder();
        result.append("✅ ТРЕНИРОВКА СОЗДАНА!\n\n");
        result.append("Стратегия: ").append(strategy.getStrategyName()).append("\n");
        result.append("Описание: ").append(strategy.getDescription()).append("\n");
        result.append("Частота: ").append(strategy.getRecommendedFrequency()).append(" раз/неделю\n");
        result.append("=".repeat(40)).append("\n\n");
        
        int totalCalories = 0;
        for (int i = 0; i < exercises.size(); i++) {
            Exercise ex = exercises.get(i);
            result.append((i + 1)).append(". ").append(ex.getName()).append("\n");
            result.append("   Длительность: ").append(ex.getDurationMinutes()).append(" мин\n");
            result.append("   Калории: ").append(ex.getCaloriesBurned()).append(" ккал\n\n");
            totalCalories += ex.getCaloriesBurned();
        }
        
        result.append("=".repeat(40)).append("\n");
        result.append("ИТОГО: ").append(duration).append(" мин | ").append(totalCalories).append(" ккал\n\n");
        result.append("💡 Паттерн Strategy выбрал алгоритм на основе цели!");
        
        resultArea.setText(result.toString());
        resultArea.setCaretPosition(0);
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_TEAL);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 40));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_TEAL.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_TEAL);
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
