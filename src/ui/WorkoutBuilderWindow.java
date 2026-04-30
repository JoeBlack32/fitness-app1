package ui;

import builder.WorkoutBuilder;
import model.Workout;
import database.WorkoutDatabase;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Окно конструктора тренировок с современным дизайном
 * Демонстрирует паттерн Builder для создания персональных программ
 */
public class WorkoutBuilderWindow extends JFrame {
    
    private WorkoutBuilder builder;
    private WorkoutDatabase database;
    
    // Современная цветовая палитра
    private static final Color BG_DARK = new Color(17, 24, 39);
    private static final Color BG_CARD = new Color(31, 41, 55);
    private static final Color ACCENT_PRIMARY = new Color(99, 102, 241);    // Индиго
    private static final Color ACCENT_SUCCESS = new Color(16, 185, 129);    // Зеленый
    private static final Color ACCENT_WARNING = new Color(245, 158, 11);    // Янтарный
    private static final Color TEXT_WHITE = new Color(243, 244, 246);
    private static final Color TEXT_GRAY = new Color(156, 163, 175);
    
    // Компоненты UI
    private JTextField nameField;
    private JTextArea descriptionArea;
    private JComboBox<String> goalComboBox;
    private JComboBox<String> difficultyComboBox;
    private JCheckBox warmupCheckBox;
    private JCheckBox cooldownCheckBox;
    private JTextArea previewArea;
    private JPanel exerciseCountLabel;  // Изменено на JPanel
    private JPanel durationLabel;       // Изменено на JPanel
    
    public WorkoutBuilderWindow() {
        builder = new WorkoutBuilder();
        database = WorkoutDatabase.getInstance();
        
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("🏗️ Конструктор тренировок - Builder Pattern");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        
        // Главная панель с градиентом
        JPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        // Заголовок
        JPanel headerPanel = createStyledHeader();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Контент - форма и предпросмотр
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setOpaque(false);
        
        JPanel formPanel = createStyledFormPanel();
        JPanel previewPanel = createStyledPreviewPanel();
        
        contentPanel.add(formPanel);
        contentPanel.add(previewPanel);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Панель кнопок
        JPanel buttonPanel = createStyledButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Панель с градиентным фоном
     */
    private class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            
            GradientPaint gradient = new GradientPaint(
                0, 0, BG_DARK,
                getWidth(), getHeight(), new Color(30, 41, 59)
            );
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
    
    /**
     * Создание стильного заголовка
     */
    private JPanel createStyledHeader() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("🏗️ Конструктор тренировок");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(TEXT_WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Builder Pattern - создавай идеальную программу");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(TEXT_GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtitleLabel);
        
        return panel;
    }
    
    /**
     * Создание стильной формы
     */
    private JPanel createStyledFormPanel() {
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(BG_CARD);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_PRIMARY, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        
        // Название
        cardPanel.add(createStyledLabel("📝 Название тренировки"));
        nameField = createStyledTextField("Моя супер-тренировка");
        cardPanel.add(nameField);
        cardPanel.add(Box.createVerticalStrut(15));
        
        // Описание
        cardPanel.add(createStyledLabel("✍️ Описание"));
        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setText("Персональная программа для достижения целей");
        descriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descriptionArea.setBackground(new Color(55, 65, 81));
        descriptionArea.setForeground(TEXT_WHITE);
        descriptionArea.setCaretColor(TEXT_WHITE);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        descScroll.setBorder(null);
        cardPanel.add(descScroll);
        cardPanel.add(Box.createVerticalStrut(15));
        
        // Цель
        cardPanel.add(createStyledLabel("🎯 Цель тренировки"));
        String[] goals = {"Похудение 🔥", "Набор массы 💪", "Выносливость 🏃", "Общая физподготовка ⚡"};
        goalComboBox = createStyledComboBox(goals);
        cardPanel.add(goalComboBox);
        cardPanel.add(Box.createVerticalStrut(15));
        
        // Уровень сложности
        cardPanel.add(createStyledLabel("💪 Уровень сложности"));
        String[] difficulties = {"Легкий 🌱", "Средний 🔥", "Тяжелый ⚡"};
        difficultyComboBox = createStyledComboBox(difficulties);
        difficultyComboBox.setSelectedIndex(1);
        cardPanel.add(difficultyComboBox);
        cardPanel.add(Box.createVerticalStrut(20));
        
        // Чекбоксы
        warmupCheckBox = createStyledCheckBox("🧘 Добавить разминку (10 мин)", true);
        cardPanel.add(warmupCheckBox);
        cardPanel.add(Box.createVerticalStrut(10));
        
        cooldownCheckBox = createStyledCheckBox("😌 Добавить заминку (10 мин)", true);
        cardPanel.add(cooldownCheckBox);
        cardPanel.add(Box.createVerticalStrut(20));
        
        // Кнопка генерации
        JButton generateBtn = createGradientButton("🎲 Сгенерировать тренировку", 
            ACCENT_SUCCESS, new Color(5, 150, 105));
        generateBtn.addActionListener(e -> autoGenerate());
        cardPanel.add(generateBtn);
        
        return cardPanel;
    }
    
    /**
     * Создание стильного превью
     */
    private JPanel createStyledPreviewPanel() {
        JPanel cardPanel = new JPanel(new BorderLayout(10, 10));
        cardPanel.setBackground(BG_CARD);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_WARNING, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        // Заголовок превью
        JLabel previewTitle = new JLabel("👁️ Предпросмотр");
        previewTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        previewTitle.setForeground(TEXT_WHITE);
        
        // Информационная панель
        JPanel infoPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        infoPanel.setOpaque(false);
        
        exerciseCountLabel = createInfoLabel("0", "упражнений");
        durationLabel = createInfoLabel("0", "минут");
        
        infoPanel.add(exerciseCountLabel);
        infoPanel.add(durationLabel);
        
        // Область превью
        previewArea = new JTextArea();
        previewArea.setEditable(false);
        previewArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        previewArea.setBackground(new Color(17, 24, 39));
        previewArea.setForeground(TEXT_WHITE);
        previewArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        previewArea.setText("⚡ Настрой параметры и нажми\n'Сгенерировать тренировку'\n\n✨ Builder Pattern создаст\nперсональную программу!");
        
        JScrollPane scrollPane = new JScrollPane(previewArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_WARNING, 1, true));
        
        JPanel topPanel = new JPanel(new BorderLayout(10, 15));
        topPanel.setOpaque(false);
        topPanel.add(previewTitle, BorderLayout.NORTH);
        topPanel.add(infoPanel, BorderLayout.SOUTH);
        
        cardPanel.add(topPanel, BorderLayout.NORTH);
        cardPanel.add(scrollPane, BorderLayout.CENTER);
        
        return cardPanel;
    }
    
    /**
     * Создание информационной метки
     */
    private JPanel createInfoLabel(String value, String label) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(ACCENT_WARNING);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel textLabel = new JLabel(label);
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textLabel.setForeground(TEXT_GRAY);
        textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(valueLabel);
        panel.add(textLabel);
        
        return panel;
    }
    
    /**
     * Вспомогательные методы для создания стильных компонентов
     */
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(TEXT_WHITE);
        label.setBorder(new EmptyBorder(0, 0, 8, 0));
        return label;
    }
    
    private JTextField createStyledTextField(String text) {
        JTextField field = new JTextField(text);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(new Color(55, 65, 81));
        field.setForeground(TEXT_WHITE);
        field.setCaretColor(TEXT_WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_PRIMARY, 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
        return field;
    }
    
    private JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setBackground(new Color(55, 65, 81));
        combo.setForeground(TEXT_WHITE);
        combo.setBorder(new EmptyBorder(5, 10, 5, 10));
        return combo;
    }
    
    private JCheckBox createStyledCheckBox(String text, boolean selected) {
        JCheckBox check = new JCheckBox(text, selected);
        check.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        check.setForeground(TEXT_WHITE);
        check.setOpaque(false);
        check.setFocusPainted(false);
        return check;
    }
    
    private JButton createGradientButton(String text, Color color1, Color color2) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                    0, 0, color1,
                    getWidth(), 0, color2
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(300, 45));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    /**
     * Создание панели кнопок
     */
    private JPanel createStyledButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panel.setOpaque(false);
        
        JButton createBtn = createGradientButton("✅ Создать и сохранить", 
            ACCENT_PRIMARY, new Color(79, 70, 229));
        createBtn.setPreferredSize(new Dimension(250, 50));
        createBtn.addActionListener(e -> createWorkout());
        
        JButton cancelBtn = new JButton("❌ Отмена");
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelBtn.setForeground(TEXT_GRAY);
        cancelBtn.setBackground(BG_CARD);
        cancelBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(TEXT_GRAY, 2, true),
            new EmptyBorder(12, 30, 12, 30)
        ));
        cancelBtn.setFocusPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelBtn.addActionListener(e -> dispose());
        
        panel.add(createBtn);
        panel.add(cancelBtn);
        
        return panel;
    }
    
    /**
     * Автоматическая генерация тренировки
     */
    private void autoGenerate() {
        try {
            builder.reset();
            
            // Извлекаем текст без эмодзи
            String goal = ((String) goalComboBox.getSelectedItem()).split(" ")[0];
            String difficulty = ((String) difficultyComboBox.getSelectedItem()).split(" ")[0];
            
            builder.setName(nameField.getText())
                   .setDescription(descriptionArea.getText())
                   .setGoal(goal)
                   .setDifficultyLevel(difficulty);
            
            builder.autoFillByGoal();
            
            if (warmupCheckBox.isSelected()) {
                builder.addWarmup();
            }
            if (cooldownCheckBox.isSelected()) {
                builder.addCooldown();
            }
            
            updatePreview();
            
            // Успешное уведомление
            showSuccessMessage("✅ Тренировка сгенерирована!\n\nПроверь предпросмотр →");
            
        } catch (Exception ex) {
            showErrorMessage("Ошибка генерации: " + ex.getMessage());
        }
    }
    
    /**
     * Создание финальной тренировки
     */
    private void createWorkout() {
        try {
            if (builder.getExerciseCount() == 0) {
                autoGenerate();
            }
            
            Workout workout = builder.build();
            database.saveWorkout(workout);
            
            showSuccessMessage(
                "🎉 Отличная работа!\n\n" +
                "Тренировка создана и сохранена:\n" +
                "• " + workout.getName() + "\n" +
                "• " + workout.getTotalDuration() + " минут\n" +
                "• " + workout.getTotalCalories() + " ккал\n\n" +
                "✨ Builder Pattern в действии!"
            );
            
            dispose();
            
        } catch (Exception ex) {
            showErrorMessage("Ошибка создания: " + ex.getMessage());
        }
    }
    
    /**
     * Обновление предпросмотра
     */
    private void updatePreview() {
        // Обновляем метки
        ((JLabel)exerciseCountLabel.getComponent(0)).setText(String.valueOf(builder.getExerciseCount()));
        ((JLabel)durationLabel.getComponent(0)).setText(String.valueOf(builder.getCurrentDuration()));
        
        // Обновляем текст
        StringBuilder preview = new StringBuilder();
        preview.append("✨ ").append(nameField.getText()).append("\n\n");
        preview.append("🎯 Цель: ").append(((String)goalComboBox.getSelectedItem()).split(" ")[0]).append("\n");
        preview.append("💪 Сложность: ").append(((String)difficultyComboBox.getSelectedItem()).split(" ")[0]).append("\n\n");
        preview.append("📊 Упражнений: ").append(builder.getExerciseCount()).append("\n");
        preview.append("⏱️ Длительность: ").append(builder.getCurrentDuration()).append(" мин\n\n");
        preview.append("━━━━━━━━━━━━━━━━━━━\n\n");
        preview.append("🏗️ Builder Pattern собирает\nтвою идеальную программу\nпошагово!");
        
        previewArea.setText(preview.toString());
    }
    
    /**
     * Показать сообщение об успехе
     */
    private void showSuccessMessage(String message) {
        JTextArea textArea = new JTextArea(message);
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textArea.setEditable(false);
        textArea.setBackground(BG_CARD);
        textArea.setForeground(TEXT_WHITE);
        textArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JOptionPane.showMessageDialog(this, textArea, "Успех!", JOptionPane.PLAIN_MESSAGE);
    }
    
    /**
     * Показать сообщение об ошибке
     */
    private void showErrorMessage(String message) {
        JTextArea textArea = new JTextArea(message);
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textArea.setEditable(false);
        textArea.setBackground(BG_CARD);
        textArea.setForeground(new Color(239, 68, 68));
        textArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JOptionPane.showMessageDialog(this, textArea, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
