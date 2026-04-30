package ui;

import database.WorkoutDatabase;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Окно истории тренировок
 * Демонстрирует паттерн Singleton для работы с единственным экземпляром БД
 */
public class WorkoutHistoryWindow extends JFrame {
    
    private WorkoutDatabase database;
    private JList<String> historyList;
    private DefaultListModel<String> listModel;
    private JTextArea statsArea;
    
    public WorkoutHistoryWindow() {
        // Получаем единственный экземпляр базы данных (Singleton)
        database = WorkoutDatabase.getInstance();
        
        initializeUI();
        loadHistory();
    }
    
    private void initializeUI() {
        setTitle("📊 История тренировок (Singleton Pattern)");
        setSize(900, 600);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Заголовок с пояснением Singleton
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Панель со списком тренировок
        JPanel listPanel = createListPanel();
        mainPanel.add(listPanel, BorderLayout.CENTER);
        
        // Панель статистики
        JPanel statsPanel = createStatsPanel();
        mainPanel.add(statsPanel, BorderLayout.EAST);
        
        // Панель кнопок
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Создание панели заголовка
     */
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        JLabel titleLabel = new JLabel("📊 История ваших тренировок");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel patternLabel = new JLabel("💡 Singleton Pattern: Единственный экземпляр базы данных для всего приложения");
        patternLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        patternLabel.setForeground(Color.GRAY);
        patternLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(patternLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        return panel;
    }
    
    /**
     * Создание панели со списком
     */
    private JPanel createListPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Выполненные тренировки"));
        
        listModel = new DefaultListModel<>();
        historyList = new JList<>(listModel);
        historyList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(historyList);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Создание панели статистики
     */
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Общая статистика"));
        panel.setPreferredSize(new Dimension(300, 0));
        
        statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setFont(new Font("Arial", Font.PLAIN, 13));
        
        JScrollPane scrollPane = new JScrollPane(statsArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Создание панели кнопок
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton refreshBtn = new JButton("🔄 Обновить");
        refreshBtn.setBackground(new Color(100, 149, 237));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.addActionListener(e -> loadHistory());
        panel.add(refreshBtn);
        
        JButton demonstrateBtn = new JButton("💡 Продемонстрировать Singleton");
        demonstrateBtn.setBackground(new Color(255, 140, 0));
        demonstrateBtn.setForeground(Color.WHITE);
        demonstrateBtn.addActionListener(e -> demonstrateSingleton());
        panel.add(demonstrateBtn);
        
        JButton closeBtn = new JButton("❌ Закрыть");
        closeBtn.addActionListener(e -> dispose());
        panel.add(closeBtn);
        
        return panel;
    }
    
    /**
     * Загрузка истории тренировок из БД
     */
    private void loadHistory() {
        listModel.clear();
        
        // Получаем данные из Singleton БД
        List<String> workouts = database.getAllWorkoutsInfo();
        
        if (workouts.isEmpty()) {
            listModel.addElement("📭 История пуста. Создайте первую тренировку!");
        } else {
            for (String workout : workouts) {
                listModel.addElement(workout);
            }
        }
        
        // Загружаем статистику
        String stats = database.getUserStatistics();
        statsArea.setText(stats + "\n\n" +
                         "💾 Данные хранятся в единственном\n" +
                         "экземпляре базы данных (Singleton)\n\n" +
                         "Файл: fitness_app.db");
    }
    
    /**
     * Демонстрация паттерна Singleton
     */
    private void demonstrateSingleton() {
        // Получаем "новый" экземпляр - на самом деле тот же самый
        WorkoutDatabase db1 = WorkoutDatabase.getInstance();
        WorkoutDatabase db2 = WorkoutDatabase.getInstance();
        WorkoutDatabase db3 = database;
        
        // Проверяем, что все ссылки указывают на один объект
        boolean isSame = (db1 == db2) && (db2 == db3);
        
        String message = String.format(
            "🔍 Демонстрация Singleton Pattern:\n\n" +
            "WorkoutDatabase.getInstance() вызван 3 раза\n\n" +
            "Результат:\n" +
            "db1 == db2: %s\n" +
            "db2 == db3: %s\n" +
            "db1 == db3: %s\n\n" +
            "✅ Все три переменные указывают на\n" +
            "ОДИН И ТОТ ЖЕ объект в памяти!\n\n" +
            "Это гарантирует:\n" +
            "- Единую точку доступа к данным\n" +
            "- Отсутствие конфликтов при записи\n" +
            "- Экономию ресурсов (одно соединение с БД)",
            db1 == db2,
            db2 == db3,
            db1 == db3
        );
        
        JOptionPane.showMessageDialog(this, message, 
            "Singleton Pattern", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}
