package ui;

import adapter.*;
import model.Workout;
import database.WorkoutDatabase;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/**
 * GUI панель для демонстрации паттерна ADAPTER
 * 
 * Показывает как адаптеры преобразуют данные из разных форматов
 * (CSV, JSON, FitBit) в единый формат приложения.
 */
public class AdapterPanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_CYAN = new Color(6, 182, 212);
    private static final Color ACCENT_GREEN = new Color(34, 197, 94);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private WorkoutDatabase database;
    
    private JComboBox<String> formatComboBox;
    private JTextArea sourceArea;
    private JTextArea resultArea;
    private JLabel formatLabel;
    
    public AdapterPanel() {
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
        
        JLabel title = new JLabel("🔄 Adapter - Импорт из разных форматов");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Адаптеры преобразуют внешние форматы в наш внутренний формат");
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
        
        JLabel label = new JLabel("📥 Исходные данные:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        // Выбор формата
        JPanel formatPanel = createFormatPanel();
        
        // Область с исходными данными
        sourceArea = new JTextArea();
        sourceArea.setFont(new Font("Consolas", Font.PLAIN, 11));
        sourceArea.setBackground(BG_DARK);
        sourceArea.setForeground(TEXT_WHITE);
        sourceArea.setLineWrap(false);
        sourceArea.setText("Выбери формат чтобы увидеть пример данных...");
        
        JScrollPane scrollPane = new JScrollPane(sourceArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_CYAN, 2));
        
        // Кнопки
        JPanel buttonsPanel = createButtonsPanel();
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(formatPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonsPanel, BorderLayout.SOUTH);
        
        JPanel wrapper = new JPanel(new BorderLayout(0, 10));
        wrapper.setOpaque(false);
        wrapper.add(label, BorderLayout.NORTH);
        wrapper.add(formatPanel, BorderLayout.CENTER);
        
        JPanel centerWrapper = new JPanel(new BorderLayout(0, 10));
        centerWrapper.setOpaque(false);
        centerWrapper.add(wrapper, BorderLayout.NORTH);
        centerWrapper.add(scrollPane, BorderLayout.CENTER);
        centerWrapper.add(buttonsPanel, BorderLayout.SOUTH);
        
        panel.add(centerWrapper);
        
        return panel;
    }
    
    private JPanel createFormatPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        formatLabel = new JLabel("Формат данных:");
        formatLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formatLabel.setForeground(TEXT_WHITE);
        
        formatComboBox = new JComboBox<>(new String[] {
            "CSV (Comma-Separated Values)",
            "JSON (JavaScript Object Notation)",
            "FitBit Activity Export"
        });
        formatComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formatComboBox.addActionListener(e -> loadSampleData());
        
        panel.add(formatLabel, BorderLayout.WEST);
        panel.add(formatComboBox, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 0));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        JButton loadButton = createStyledButton("📄 Загрузить пример");
        loadButton.addActionListener(e -> loadSampleData());
        
        JButton importButton = createStyledButton("🔄 Импортировать");
        importButton.setBackground(ACCENT_GREEN);
        importButton.addActionListener(e -> importData());
        
        panel.add(loadButton);
        panel.add(importButton);
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("✅ Результат импорта:");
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
            "🔄 ПАТТЕРН ADAPTER\n\n" +
            "Адаптеры преобразуют данные из разных\n" +
            "внешних форматов в единый внутренний формат\n" +
            "приложения (класс Workout).\n\n" +
            "Попробуй:\n" +
            "1. Выбери формат (CSV, JSON или FitBit)\n" +
            "2. Нажми 'Загрузить пример'\n" +
            "3. Нажми 'Импортировать'\n\n" +
            "Адаптер автоматически преобразует данные!"
        );
        
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_GREEN, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void loadSampleData() {
        String format = (String) formatComboBox.getSelectedItem();
        
        if (format.startsWith("CSV")) {
            sourceArea.setText(CSVWorkoutAdapter.generateSampleCSV());
        } else if (format.startsWith("JSON")) {
            sourceArea.setText(JSONWorkoutAdapter.generateSampleJSON());
        } else if (format.startsWith("FitBit")) {
            sourceArea.setText(FitBitAdapter.generateSampleFitBit());
        }
        
        sourceArea.setCaretPosition(0);
    }
    
    private void importData() {
        String format = (String) formatComboBox.getSelectedItem();
        String data = sourceArea.getText();
        
        if (data == null || data.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Сначала загрузи пример данных!");
            return;
        }
        
        try {
            WorkoutImporter adapter = getAdapter(format);
            
            System.out.println("\n🔄 ADAPTER PATTERN - Импорт из " + adapter.getFormatName());
            System.out.println("=".repeat(60));
            
            // Паттерн Adapter в действии!
            List<Workout> workouts = adapter.importWorkouts(data);
            
            // Показываем результат
            displayImportResults(workouts, adapter.getFormatName());
            
            // Опционально сохраняем в БД
            int choice = JOptionPane.showConfirmDialog(this,
                "Импортировано: " + workouts.size() + " тренировок\n\n" +
                "Сохранить в базу данных?",
                "Сохранение",
                JOptionPane.YES_NO_OPTION);
            
            if (choice == JOptionPane.YES_OPTION) {
                for (Workout w : workouts) {
                    database.saveWorkout(w);
                }
                JOptionPane.showMessageDialog(this, 
                    "✅ Сохранено " + workouts.size() + " тренировок!");
            }
            
            System.out.println("=".repeat(60));
            System.out.println("✅ Импорт завершен!");
            
        } catch (Exception ex) {
            resultArea.setText("❌ ОШИБКА ИМПОРТА:\n\n" + ex.getMessage());
            JOptionPane.showMessageDialog(this, 
                "Ошибка импорта: " + ex.getMessage(),
                "Ошибка",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private WorkoutImporter getAdapter(String format) {
        if (format.startsWith("CSV")) {
            return new CSVWorkoutAdapter();
        } else if (format.startsWith("JSON")) {
            return new JSONWorkoutAdapter();
        } else {
            return new FitBitAdapter();
        }
    }
    
    private void displayImportResults(List<Workout> workouts, String formatName) {
        StringBuilder result = new StringBuilder();
        result.append("✅ ИМПОРТ ЗАВЕРШЕН!\n\n");
        result.append("Формат: ").append(formatName).append("\n");
        result.append("Импортировано: ").append(workouts.size()).append(" тренировок\n");
        result.append("=".repeat(40)).append("\n\n");
        
        for (int i = 0; i < workouts.size(); i++) {
            Workout w = workouts.get(i);
            result.append(i + 1).append(". ").append(w.getName()).append("\n");
            result.append("   Упражнений: ").append(w.getExercises().size()).append("\n");
            result.append("   Длительность: ").append(w.getTotalDuration()).append(" мин\n");
            result.append("   Калории: ").append(w.getTotalCalories()).append(" ккал\n\n");
        }
        
        result.append("💡 ПАТТЕРН ADAPTER:\n");
        result.append("Адаптер автоматически преобразовал данные\n");
        result.append("из внешнего формата в наш класс Workout!\n\n");
        result.append("Все упражнения созданы через Factory,\n");
        result.append("тренировки собраны через Builder.");
        
        resultArea.setText(result.toString());
        resultArea.setCaretPosition(0);
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_CYAN);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(button.getBackground().brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(button.getBackground().darker());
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
