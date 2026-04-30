package ui;

import facade.WorkoutProgramFacade;
import composite.MonthlyCourse;
import database.WorkoutDatabase;
import model.WorkoutGoal;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;



/**
 * GUI панель для демонстрации паттерна FACADE
 * 
 * Показывает как один простой интерфейс скрывает сложную работу
 * множества подсистем (Factory, Builder, Composite, Database).
 */
public class FacadePanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_ORANGE = new Color(251, 146, 60);
    private static final Color ACCENT_GREEN = new Color(34, 197, 94);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private WorkoutProgramFacade facade;
    private WorkoutDatabase database;
    
    private JComboBox<WorkoutGoal> goalComboBox;
    private JComboBox<String> levelComboBox;
    private JComboBox<Integer> daysComboBox;
    private JComboBox<Integer> weeksComboBox;
    private JTextArea resultArea;
    private JTextArea consoleArea;
    
    public FacadePanel() {
        this.facade = new WorkoutProgramFacade();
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
        
        JLabel title = new JLabel("🧙 Facade - Мастер быстрого старта");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Один метод вместо 10+ строк кода - вся сложность скрыта!");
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
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel title = new JLabel("⚙️ Простая настройка:");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_WHITE);
        
        JPanel formPanel = createFormPanel();
        
        JButton createButton = createStyledButton("✨ Создать программу за меня!");
        createButton.setPreferredSize(new Dimension(300, 50));
        createButton.addActionListener(e -> createProgramWithFacade());
        
        JPanel infoPanel = createInfoPanel();
        
        panel.add(title, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(createButton, BorderLayout.SOUTH);
        
        JPanel wrapper = new JPanel(new BorderLayout(0, 15));
        wrapper.setOpaque(false);
        wrapper.add(panel, BorderLayout.CENTER);
        wrapper.add(infoPanel, BorderLayout.SOUTH);
        
        return wrapper;
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 15));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        // Цель
        JLabel goalLabel = new JLabel("🎯 Твоя цель:");
        goalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        goalLabel.setForeground(TEXT_WHITE);
        
        goalComboBox = new JComboBox<>(WorkoutGoal.values());
        goalComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        // Уровень
        JLabel levelLabel = new JLabel("💪 Твой уровень:");
        levelLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        levelLabel.setForeground(TEXT_WHITE);
        
        levelComboBox = new JComboBox<>(new String[] {
            "Начинающий", "Средний", "Продвинутый"
        });
        levelComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        // Дней в неделю
        JLabel daysLabel = new JLabel("📅 Дней в неделю:");
        daysLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        daysLabel.setForeground(TEXT_WHITE);
        
        daysComboBox = new JComboBox<>(new Integer[] {3, 4, 5, 6});
        daysComboBox.setSelectedItem(3);
        daysComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        // Недель
        JLabel weeksLabel = new JLabel("🗓️ Длительность:");
        weeksLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        weeksLabel.setForeground(TEXT_WHITE);
        
        weeksComboBox = new JComboBox<>(new Integer[] {2, 4, 8, 12});
        weeksComboBox.setSelectedItem(4);
        weeksComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        panel.add(goalLabel);
        panel.add(goalComboBox);
        panel.add(levelLabel);
        panel.add(levelComboBox);
        panel.add(daysLabel);
        panel.add(daysComboBox);
        panel.add(weeksLabel);
        panel.add(weeksComboBox);
        
        return panel;
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(new Color(45, 55, 72));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_ORANGE, 2),
            new EmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel title = new JLabel("💡 Фасад автоматически:");
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(TEXT_WHITE);
        
        JTextArea info = new JTextArea();
        info.setEditable(false);
        info.setOpaque(false);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        info.setForeground(TEXT_GRAY);
        info.setLineWrap(true);
        info.setWrapStyleWord(true);
        info.setText(
            "• Подберет упражнения (Factory)\n" +
            "• Составит тренировки (Builder)\n" +
            "• Создаст программу (Composite)\n" +
            "• Сохранит в базу (Singleton)"
        );
        
        panel.add(title, BorderLayout.NORTH);
        panel.add(info, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 15));
        panel.setOpaque(false);
        
        panel.add(createResultPanel());
        panel.add(createConsolePanel());
        
        return panel;
    }
    
    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("📋 Созданная программа:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        resultArea.setBackground(BG_DARK);
        resultArea.setForeground(TEXT_WHITE);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setText("Нажми кнопку чтобы создать программу!");
        
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_ORANGE, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createConsolePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("🖥️ Работа Фасада (консоль):");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        consoleArea = new JTextArea();
        consoleArea.setEditable(false);
        consoleArea.setFont(new Font("Consolas", Font.PLAIN, 11));
        consoleArea.setBackground(new Color(10, 10, 10));
        consoleArea.setForeground(new Color(0, 255, 0));
        consoleArea.setText("Здесь будет показана работа Фасада...");
        
        JScrollPane scrollPane = new JScrollPane(consoleArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_GREEN, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void createProgramWithFacade() {
        WorkoutGoal goal = (WorkoutGoal) goalComboBox.getSelectedItem();
        String level = (String) levelComboBox.getSelectedItem();
        int daysPerWeek = (Integer) daysComboBox.getSelectedItem();
        int weeks = (Integer) weeksComboBox.getSelectedItem();
        
        // Очищаем консоль
        consoleArea.setText("");
        appendToConsole("=".repeat(50));
        appendToConsole("🧙 FACADE PATTERN - ОДИН МЕТОД!");
        appendToConsole("=".repeat(50));
        appendToConsole("");
        
        // Перехватываем System.out для показа в консоли
        java.io.PrintStream originalOut = System.out;
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(baos));
        
        try {
            // ⭐ ПАТТЕРН FACADE В ДЕЙСТВИИ - ОДНА СТРОКА!
            MonthlyCourse course = facade.createCompleteProgram(goal, level, daysPerWeek, weeks);
            
            // Восстанавливаем System.out
            System.setOut(originalOut);
            
            // Показываем вывод в консоли
            String output = baos.toString();
            appendToConsole(output);
            
            // Показываем результат
            resultArea.setText(course.getInfo());
            
            appendToConsole("=".repeat(50));
            appendToConsole("✅ ГОТОВО! Вся сложность скрыта в Фасаде!");
            appendToConsole("=".repeat(50));
            
            JOptionPane.showMessageDialog(this,
                "✅ Программа создана!\n\n" +
                "Фасад автоматически:\n" +
                "• Создал " + course.getWorkoutCount() + " тренировок\n" +
                "• Организовал в " + course.getWeekCount() + " недель\n" +
                "• Общая длительность: " + course.getTotalDuration() + " мин\n\n" +
                "И всё это ОДНИМ вызовом метода!",
                "Facade Pattern",
                JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception ex) {
            System.setOut(originalOut);
            appendToConsole("❌ Ошибка: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage());
        }
    }
    
    private void appendToConsole(String text) {
        consoleArea.append(text + "\n");
        consoleArea.setCaretPosition(consoleArea.getDocument().getLength());
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_ORANGE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_ORANGE.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_ORANGE);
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
