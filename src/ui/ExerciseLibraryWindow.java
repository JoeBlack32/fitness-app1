package ui;

import factory.ExerciseFactory;
import model.Exercise;
import model.ExerciseType;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Окно библиотеки упражнений с ярким дизайном
 * Демонстрирует паттерн Factory Method
 */
public class ExerciseLibraryWindow extends JFrame {
    
    private ExerciseFactory factory;
    private JList<String> exerciseList;
    private DefaultListModel<String> listModel;
    private JTextArea detailsArea;
    
    // Цветовая палитра
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_PINK = new Color(236, 72, 153);
    private static final Color ACCENT_CYAN = new Color(6, 182, 212);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private final String[] PRESET_EXERCISES = {
        "🏃 Бег", "🚴 Велосипед", "🏊 Плавание",
        "🏋️ Приседания", "💪 Жим лежа", "🤸 Подтягивания",
        "🧘 Хатха йога", "🌊 Виньяса", "😌 Йога для релаксации"
    };
    
    public ExerciseLibraryWindow() {
        factory = new ExerciseFactory();
        initializeUI();
        loadPresetExercises();
    }
    
    private void initializeUI() {
        setTitle("📚 Библиотека упражнений - Factory Method");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        // Заголовок
        mainPanel.add(createHeader(), BorderLayout.NORTH);
        
        // Контент
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setOpaque(false);
        contentPanel.add(createListPanel());
        contentPanel.add(createDetailsPanel());
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Панель создания
        mainPanel.add(createCreationPanel(), BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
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
    
    private JPanel createHeader() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("📚 Библиотека упражнений");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(TEXT_WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Factory Method - создаем разнообразие");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(TEXT_GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtitleLabel);
        
        return panel;
    }
    
    private JPanel createListPanel() {
        JPanel cardPanel = new JPanel(new BorderLayout(10, 10));
        cardPanel.setBackground(BG_CARD);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_PINK, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel title = new JLabel("💪 Упражнения");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_WHITE);
        
        listModel = new DefaultListModel<>();
        exerciseList = new JList<>(listModel);
        exerciseList.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        exerciseList.setBackground(new Color(17, 24, 39));
        exerciseList.setForeground(TEXT_WHITE);
        exerciseList.setSelectionBackground(ACCENT_PINK);
        exerciseList.setSelectionForeground(Color.WHITE);
        exerciseList.setBorder(new EmptyBorder(10, 10, 10, 10));
        exerciseList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) showExerciseDetails();
        });
        
        JScrollPane scrollPane = new JScrollPane(exerciseList);
        scrollPane.setBorder(null);
        
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        buttonPanel.setOpaque(false);
        
        JButton cloneBtn = createStyledButton("🔄 Клонировать (Prototype)", ACCENT_CYAN);
        cloneBtn.addActionListener(e -> cloneSelectedExercise());
        
        JButton refreshBtn = createStyledButton("🔄 Обновить список", ACCENT_PINK);
        refreshBtn.addActionListener(e -> loadPresetExercises());
        
        buttonPanel.add(cloneBtn);
        buttonPanel.add(refreshBtn);
        
        cardPanel.add(title, BorderLayout.NORTH);
        cardPanel.add(scrollPane, BorderLayout.CENTER);
        cardPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return cardPanel;
    }
    
    private JPanel createDetailsPanel() {
        JPanel cardPanel = new JPanel(new BorderLayout(10, 10));
        cardPanel.setBackground(BG_CARD);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_CYAN, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel title = new JLabel("ℹ️ Детали");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_WHITE);
        
        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        detailsArea.setBackground(new Color(17, 24, 39));
        detailsArea.setForeground(TEXT_WHITE);
        detailsArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        detailsArea.setLineWrap(true);
        detailsArea.setText("👈 Выбери упражнение\nиз списка для просмотра\nдетальной информации\n\n✨ Factory Method создает\nкаждое упражнение!");
        
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setBorder(null);
        
        cardPanel.add(title, BorderLayout.NORTH);
        cardPanel.add(scrollPane, BorderLayout.CENTER);
        
        return cardPanel;
    }
    
    private JPanel createCreationPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panel.setOpaque(false);
        
        JLabel typeLabel = new JLabel("Тип:");
        typeLabel.setForeground(TEXT_WHITE);
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"CARDIO", "STRENGTH", "YOGA"});
        typeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JTextField nameField = new JTextField(12);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JTextField descField = new JTextField(15);
        descField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JButton createBtn = createStyledButton("✨ Создать через Factory", ACCENT_PINK);
        createBtn.addActionListener(e -> {
            ExerciseType type = ExerciseType.valueOf((String)typeCombo.getSelectedItem());
            createExerciseViaFactory(type, nameField.getText(), descField.getText());
        });
        
        panel.add(typeLabel);
        panel.add(typeCombo);
        panel.add(nameField);
        panel.add(descField);
        panel.add(createBtn);
        
        return panel;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(new EmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void loadPresetExercises() {
        listModel.clear();
        for (String exercise : PRESET_EXERCISES) {
            listModel.addElement(exercise);
        }
    }
    
    private void showExerciseDetails() {
        String selected = exerciseList.getSelectedValue();
        if (selected != null) {
            try {
                String cleanName = selected.split(" ", 2)[1];
                Exercise exercise = factory.createPresetExercise(cleanName.toLowerCase());
                detailsArea.setText(exercise.getDetailedInfo() + 
                    "\n\n━━━━━━━━━━━━━━━━\n\n✨ Создано с помощью\nFactory Method!");
            } catch (Exception ex) {
                detailsArea.setText("❌ Ошибка: " + ex.getMessage());
            }
        }
    }
    
    private void cloneSelectedExercise() {
        String selected = exerciseList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Выбери упражнение!", "Внимание", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            String cleanName = selected.split(" ", 2)[1];
            Exercise original = factory.createPresetExercise(cleanName.toLowerCase());
            Exercise cloned = original.clone();
            
            JOptionPane.showMessageDialog(this,
                "🔄 Клонировано!\n\n" + "Original: " + original.toString() + "\n" +
                "Clone: " + cloned.toString() + "\n\n✨ Prototype Pattern!",
                "Успех", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage(), 
                "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void createExerciseViaFactory(ExerciseType type, String name, String desc) {
        if (name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Введи название!", "Внимание", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Exercise exercise = factory.createExercise(type, name, desc);
            JOptionPane.showMessageDialog(this,
                "✅ Создано через Factory!\n\n" + exercise.getDetailedInfo(),
                "Factory Method", JOptionPane.INFORMATION_MESSAGE);
            listModel.addElement("⭐ " + name);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage(),
                "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}
