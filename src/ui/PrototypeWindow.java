package ui;

import builder.WorkoutBuilder;
import model.Workout;
import database.WorkoutDatabase;

import javax.swing.*;
import java.awt.*;

/**
 * Окно демонстрации паттерна Prototype
 * Показывает клонирование готовых тренировок
 */
public class PrototypeWindow extends JFrame {
    
    private WorkoutDatabase database;
    private Workout[] templates;
    private JList<String> templateList;
    private DefaultListModel<String> listModel;
    private JTextArea detailsArea;
    
    public PrototypeWindow() {
        database = WorkoutDatabase.getInstance();
        createTemplates();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("🔄 Шаблоны тренировок (Prototype Pattern)");
        setSize(900, 600);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Заголовок
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Панель со списком шаблонов
        JPanel listPanel = createListPanel();
        mainPanel.add(listPanel, BorderLayout.WEST);
        
        // Панель деталей
        JPanel detailsPanel = createDetailsPanel();
        mainPanel.add(detailsPanel, BorderLayout.CENTER);
        
        // Панель кнопок
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Создание готовых шаблонов тренировок
     */
    private void createTemplates() {
        WorkoutBuilder builder = new WorkoutBuilder();
        
        // Шаблон 1: Похудение
        Workout template1 = builder
            .setName("🔥 Жиросжигающая тренировка")
            .setDescription("Интенсивное кардио для быстрого сжигания калорий")
            .setGoal("Похудение")
            .autoFillByGoal()
            .addWarmup()
            .addCooldown()
            .build();
        
        // Шаблон 2: Набор массы
        builder.reset();
        Workout template2 = builder
            .setName("💪 Силовая программа")
            .setDescription("Тренировка для набора мышечной массы")
            .setGoal("Набор массы")
            .autoFillByGoal()
            .addWarmup()
            .build();
        
        // Шаблон 3: Выносливость
        builder.reset();
        Workout template3 = builder
            .setName("🏃 Кардио-марафон")
            .setDescription("Развитие выносливости и stamina")
            .setGoal("Выносливость")
            .autoFillByGoal()
            .addWarmup()
            .addCooldown()
            .build();
        
        templates = new Workout[] { template1, template2, template3 };
    }
    
    /**
     * Создание панели заголовка
     */
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        JLabel titleLabel = new JLabel("🔄 Шаблоны тренировок");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel patternLabel = new JLabel("💡 Prototype Pattern: Клонирование готовых объектов для создания новых");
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
        panel.setBorder(BorderFactory.createTitledBorder("Готовые шаблоны"));
        panel.setPreferredSize(new Dimension(350, 0));
        
        listModel = new DefaultListModel<>();
        for (Workout template : templates) {
            listModel.addElement(template.getName());
        }
        
        templateList = new JList<>(listModel);
        templateList.setFont(new Font("Arial", Font.PLAIN, 14));
        templateList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showTemplateDetails();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(templateList);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Создание панели деталей
     */
    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Детали шаблона"));
        
        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        detailsArea.setText("Выберите шаблон для просмотра деталей");
        
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Создание панели кнопок
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton cloneBtn = new JButton("🔄 Клонировать и использовать");
        cloneBtn.setBackground(new Color(147, 112, 219));
        cloneBtn.setForeground(Color.WHITE);
        cloneBtn.setFont(new Font("Arial", Font.BOLD, 14));
        cloneBtn.addActionListener(e -> cloneAndUseTemplate());
        panel.add(cloneBtn);
        
        JButton demonstrateBtn = new JButton("💡 Продемонстрировать Prototype");
        demonstrateBtn.setBackground(new Color(60, 179, 113));
        demonstrateBtn.setForeground(Color.WHITE);
        demonstrateBtn.addActionListener(e -> demonstratePrototype());
        panel.add(demonstrateBtn);
        
        JButton closeBtn = new JButton("❌ Закрыть");
        closeBtn.addActionListener(e -> dispose());
        panel.add(closeBtn);
        
        return panel;
    }
    
    /**
     * Показать детали выбранного шаблона
     */
    private void showTemplateDetails() {
        int index = templateList.getSelectedIndex();
        if (index >= 0 && index < templates.length) {
            Workout template = templates[index];
            detailsArea.setText(template.getDetailedInfo() + 
                               "\n\n✨ Этот шаблон можно клонировать\n" +
                               "с помощью паттерна Prototype!");
        }
    }
    
    /**
     * Клонировать и использовать шаблон
     */
    private void cloneAndUseTemplate() {
        int index = templateList.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, 
                "Выберите шаблон для клонирования", 
                "Предупреждение", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Получаем оригинальный шаблон
            Workout original = templates[index];
            
            // Клонируем с помощью Prototype
            Workout cloned = original.clone();
            
            // Сохраняем клон в БД
            database.saveWorkout(cloned);
            
            String message = String.format(
                "✅ Тренировка успешно клонирована!\n\n" +
                "Оригинал: %s\n" +
                "Клон: %s\n\n" +
                "🔄 Паттерн Prototype позволил:\n" +
                "- Быстро создать новую тренировку\n" +
                "- Скопировать все упражнения\n" +
                "- Сохранить в базу данных\n\n" +
                "Клон сохранен в вашей истории!",
                original.getName(),
                cloned.getName()
            );
            
            JOptionPane.showMessageDialog(this, message, 
                "Prototype Pattern", 
                JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Ошибка клонирования: " + ex.getMessage(), 
                "Ошибка", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Демонстрация паттерна Prototype
     */
    private void demonstratePrototype() {
        int index = templateList.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, 
                "Выберите шаблон для демонстрации", 
                "Предупреждение", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Workout original = templates[index];
            
            // Клонируем
            Workout clone1 = original.clone();
            Workout clone2 = original.clone();
            Workout clone3 = original.clone();
            
            // Проверяем, что это разные объекты
            boolean differentObjects = (clone1 != clone2) && 
                                      (clone2 != clone3) && 
                                      (clone1 != original);
            
            String message = String.format(
                "🔍 Демонстрация Prototype Pattern:\n\n" +
                "Оригинал: %s\n" +
                "Адрес в памяти: %s\n\n" +
                "Клон 1: %s\n" +
                "Адрес в памяти: %s\n\n" +
                "Клон 2: %s\n" +
                "Адрес в памяти: %s\n\n" +
                "Результат проверки:\n" +
                "Все объекты разные? %s ✅\n\n" +
                "💡 Prototype создал полные копии\n" +
                "со всеми упражнениями, но это\n" +
                "независимые объекты в памяти!\n\n" +
                "Преимущества:\n" +
                "- Быстрое создание сложных объектов\n" +
                "- Не нужно знать детали создания\n" +
                "- Независимые копии",
                original.getName(),
                Integer.toHexString(System.identityHashCode(original)),
                clone1.getName(),
                Integer.toHexString(System.identityHashCode(clone1)),
                clone2.getName(),
                Integer.toHexString(System.identityHashCode(clone2)),
                differentObjects
            );
            
            JOptionPane.showMessageDialog(this, message, 
                "Prototype Pattern - Подробности", 
                JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Ошибка: " + ex.getMessage(), 
                "Ошибка", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
