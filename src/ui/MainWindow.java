package ui;

import database.WorkoutDatabase;
import builder.WorkoutBuilder;
import factory.ExerciseFactory;
import model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Главное окно с продвинутым конструктором тренировок
 * Все паттерны и SOLID соблюдены!
 */
public class MainWindow extends JFrame {
    
    private WorkoutDatabase database;
    private CardLayout cardLayout;
    private JPanel mainContentPanel;
    
    private static final String MAIN_MENU = "MAIN_MENU";
    private static final String WORKOUT_BUILDER = "WORKOUT_BUILDER";
    private static final String EXERCISE_LIBRARY = "EXERCISE_LIBRARY";
    private static final String WORKOUT_HISTORY = "WORKOUT_HISTORY";
    private static final String PROTOTYPE_PANEL = "PROTOTYPE_PANEL";
    
        // Структурные паттерны
    private static final String DECORATOR_PANEL = "DECORATOR_PANEL";
    private static final String COMPOSITE_PANEL = "COMPOSITE_PANEL";
    private static final String FACADE_PANEL = "FACADE_PANEL";
    private static final String PROXY_PANEL = "PROXY_PANEL";
    private static final String ADAPTER_PANEL = "ADAPTER_PANEL";
    // Поведенческие паттерны
    private static final String STRATEGY_PANEL = "STRATEGY_PANEL";
    private static final String OBSERVER_PANEL = "OBSERVER_PANEL";
    private static final String COMMAND_PANEL = "COMMAND_PANEL";
    private static final String TEMPLATE_PANEL = "TEMPLATE_PANEL";
    private static final String STATE_PANEL = "STATE_PANEL";

    // Цвета
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_BLUE = new Color(59, 130, 246);
    private static final Color ACCENT_GREEN = new Color(34, 197, 94);
    private static final Color ACCENT_PURPLE = new Color(168, 85, 247);
    private static final Color ACCENT_ORANGE = new Color(251, 146, 60);
    private static final Color ACCENT_PINK = new Color(236, 72, 153);
    private static final Color ACCENT_CYAN = new Color(6, 182, 212);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    // Для Builder
    private WorkoutBuilder builder;
    private JTextArea historyTextArea;  // Для обновления истории тренировок
    
    // Для демонстрации Prototype
    private JTextArea prototypeOriginalArea;
    private JTextArea prototypeClonedArea;
    private ExerciseFactory factory;
    
    // UI компоненты Builder
    private JComboBox<WorkoutGoal> goalComboBox;
    private JComboBox<MuscleGroup> muscleGroupComboBox;
    private JPanel muscleGroupPanel;
    private JPanel exercisesPanel;
    private java.util.List<JCheckBox> exerciseCheckboxes;
    private java.util.List<Exercise> availableExercises;
    private JTextArea previewArea;
    private JLabel levelLabel;
    private JLabel timeLabel;
    
    // Для Exercise Library
    private JList<String> exerciseList;
    private DefaultListModel<String> exerciseListModel;
    private JTextArea exerciseDetailsArea;
    
    public MainWindow() {
        database = WorkoutDatabase.getInstance();
        builder = new WorkoutBuilder();
        factory = new ExerciseFactory();
        exerciseCheckboxes = new ArrayList<>();
        availableExercises = new ArrayList<>();
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("💪 FitPro - Персональный тренер");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        
        mainContentPanel.add(createMainMenuPanel(), MAIN_MENU);
        mainContentPanel.add(createAdvancedBuilderPanel(), WORKOUT_BUILDER);
        mainContentPanel.add(createExerciseLibraryPan(), EXERCISE_LIBRARY);
        mainContentPanel.add(createWorkoutHistoryPan(), WORKOUT_HISTORY);
        mainContentPanel.add(createPrototypePan(), PROTOTYPE_PANEL);
        
            // Добавляем панели структурных паттернов
        mainContentPanel.add(new DecoratorPanel(), DECORATOR_PANEL);
        mainContentPanel.add(new CompositePanel(), COMPOSITE_PANEL);
        mainContentPanel.add(new FacadePanel(), FACADE_PANEL);
        mainContentPanel.add(new ProxyPanel(), PROXY_PANEL);
        mainContentPanel.add(new AdapterPanel(), ADAPTER_PANEL);

        // Добавляем панели поведенческих паттернов
        mainContentPanel.add(new StrategyPanel(() -> showPanel(MAIN_MENU)), STRATEGY_PANEL);
        mainContentPanel.add(new ObserverPanel(() -> showPanel(MAIN_MENU)), OBSERVER_PANEL);
        mainContentPanel.add(new CommandPanel(() -> showPanel(MAIN_MENU)), COMMAND_PANEL);
        mainContentPanel.add(new TemplatePanel(() -> showPanel(MAIN_MENU)), TEMPLATE_PANEL);
        mainContentPanel.add(new StatePanel(() -> showPanel(MAIN_MENU)), STATE_PANEL);

        add(mainContentPanel);
        
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                database.close();
            }
        });
    }
    
    public  void showPanel(String panel) {
        // СНАЧАЛА обновляем данные
        if (panel.equals(WORKOUT_HISTORY)) {
            refreshWorkoutHistory();
        }
        
        // ПОТОМ переключаем панель
        cardLayout.show(mainContentPanel, panel);
    }

       public static MainWindow getInstance(Component component) {
          Window window = SwingUtilities.getWindowAncestor(component);
        if (window instanceof JFrame) {
         return (MainWindow) window;
      }
        return null;
        }
    
    /**
     * Обновление панели истории тренировок (для Singleton демонстрации)
     */
    private void refreshWorkoutHistory() {
        if (historyTextArea == null) {
            System.out.println("⚠️ historyTextArea is null!");
            return;
        }
        
        // Получаем актуальные данные из БД (через Singleton!)
        List<String> workouts = database.getAllWorkoutsInfo();
        
        System.out.println("🔄 Обновление истории: " + workouts.size() + " тренировок");
        
        // ОБНОВЛЯЕМ В EDT (Event Dispatch Thread) для корректного обновления GUI
        SwingUtilities.invokeLater(() -> {
            if (workouts.isEmpty()) {
                historyTextArea.setText("📭 Пока нет тренировок\n\nСоздай первую! 💪");
            } else {
                historyTextArea.setText("📋 Твои тренировки:\n\n" + String.join("\n", workouts));
            }
            
            // Принудительное обновление UI
            historyTextArea.revalidate();
            historyTextArea.repaint();
        });
    }
    
    private class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            GradientPaint gradient = new GradientPaint(0, 0, BG_DARK, 0, getHeight(), new Color(30, 41, 59));
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
    
    // ========== ГЛАВНОЕ МЕНЮ ==========
    private JPanel createMainMenuPanel() {
        GradientPanel panel = new GradientPanel();
        panel.setLayout(new BorderLayout(0, 20));
        panel.setBorder(new EmptyBorder(30, 40, 30, 40));
        
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        
        JLabel title = new JLabel("💪 FitPro");
        title.setFont(new Font("Segoe UI", Font.BOLD, 48));
        title.setForeground(TEXT_WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitle = new JLabel("Твой персональный фитнес-помощник");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitle.setForeground(TEXT_GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        header.add(Box.createVerticalStrut(20));
        header.add(title);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);
        
        // Меняем с 3x3 на 5x3 для 14 карточек (+ 1 пустая)
        JPanel cards = new JPanel(new GridLayout(5, 3, 20, 20));
        cards.setOpaque(false);
        cards.setBorder(new EmptyBorder(30, 0, 30, 0));
        
        // === ПОРОЖДАЮЩИЕ ПАТТЕРНЫ ===
        cards.add(createCard("🏗️", "Создать тренировку", "Builder Pattern", ACCENT_BLUE, e -> showPanel(WORKOUT_BUILDER)));
        cards.add(createCard("📚", "Библиотека упражнений", "Factory Method", ACCENT_GREEN, e -> showPanel(EXERCISE_LIBRARY)));
        cards.add(createCard("📊", "История тренировок", "Singleton", ACCENT_ORANGE, e -> showPanel(WORKOUT_HISTORY)));
        
        cards.add(createCard("🔄", "Шаблоны тренировок", "Prototype", ACCENT_PURPLE, e -> showPanel(PROTOTYPE_PANEL)));
        
        // === СТРУКТУРНЫЕ ПАТТЕРНЫ ===
        cards.add(createCard("🎨", "Decorator", "Динамически добавляет поведение", ACCENT_BLUE, e -> showPanel(DECORATOR_PANEL)));
        cards.add(createCard("📚", "Composite", "Дерево: курс → недели → тренировки", ACCENT_PURPLE, e -> showPanel(COMPOSITE_PANEL)));
        
        cards.add(createCard("🧙", "Facade", "Программа одной кнопкой", ACCENT_ORANGE, e -> showPanel(FACADE_PANEL)));
        cards.add(createCard("🔒", "Proxy", "Контроль доступа Premium", ACCENT_PINK, e -> showPanel(PROXY_PANEL)));
        cards.add(createCard("🔄", "Adapter", "Импорт CSV / JSON / FitBit", ACCENT_CYAN, e -> showPanel(ADAPTER_PANEL)));
        
        // === ПОВЕДЕНЧЕСКИЕ ПАТТЕРНЫ ===
        cards.add(createCard("🎯", "Strategy", "Алгоритмы тренировок", new Color(20, 184, 166), e -> showPanel(STRATEGY_PANEL)));
        cards.add(createCard("🔔", "Observer", "Система уведомлений", new Color(234, 179, 8), e -> showPanel(OBSERVER_PANEL)));
        cards.add(createCard("⚡", "Command", "История с Undo/Redo", new Color(99, 102, 241), e -> showPanel(COMMAND_PANEL)));
        
        cards.add(createCard("📋", "Template Method", "Шаблоны тренировок", new Color(244, 63, 94), e -> showPanel(TEMPLATE_PANEL)));
        cards.add(createCard("🎭", "State", "Уровень пользователя", new Color(132, 204, 22), e -> showPanel(STATE_PANEL)));
        
        // ✅ ДОБАВЛЯЕМ СКРОЛЛИНГ!
        JScrollPane scrollPane = new JScrollPane(cards);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        footer.setOpaque(false);
        
        JButton statsBtn = createWhiteButton("📈 Статистика");
        statsBtn.addActionListener(e -> showStats());
        JButton aboutBtn = createWhiteButton("ℹ️ О паттернах");
        aboutBtn.addActionListener(e -> showAbout());
        
        footer.add(statsBtn);
        footer.add(aboutBtn);
        
        panel.add(header, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);  // ← ИЗМЕНЕНО! Теперь scrollPane вместо cards
        panel.add(footer, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createCard(String emoji, String title, String desc, Color color, java.awt.event.ActionListener action) {
        JPanel card = new JPanel(new BorderLayout(15, 15));
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(45, 55, 72));
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(color.brighter(), 3, true),
                    new EmptyBorder(24, 24, 24, 24)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(BG_CARD);
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(color, 2, true),
                    new EmptyBorder(25, 25, 25, 25)
                ));
            }
            public void mouseClicked(java.awt.event.MouseEvent e) {
                action.actionPerformed(null);
            }
        });
        
        JLabel icon = new JLabel(emoji);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        
        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLbl.setForeground(TEXT_WHITE);
        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel descLbl = new JLabel("<html><center>" + desc + "</center></html>");
        descLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLbl.setForeground(TEXT_GRAY);
        descLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        content.add(titleLbl);
        content.add(Box.createVerticalStrut(10));
        content.add(descLbl);
        
        card.add(icon, BorderLayout.NORTH);
        card.add(content, BorderLayout.CENTER);
        
        return card;
    }
    
    private JButton createWhiteButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.BLACK);
        btn.setBackground(Color.WHITE);
        btn.setBorder(new EmptyBorder(12, 30, 12, 30));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(240, 240, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(Color.WHITE);
            }
        });
        
        return btn;
    }
    
    private JButton createBackButton() {
        JButton btn = new JButton("← Назад");
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setForeground(TEXT_WHITE);
        btn.setBackground(new Color(55, 65, 81));
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> showPanel(MAIN_MENU));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(75, 85, 99));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(55, 65, 81));
            }
        });
        
        return btn;
    }
    
    // ========== ПРОДВИНУТЫЙ КОНСТРУКТОР ТРЕНИРОВОК ==========
    private JPanel createAdvancedBuilderPanel() {
        GradientPanel panel = new GradientPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Топ бар с кнопкой назад
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.add(createBackButton(), BorderLayout.WEST);
        
        JLabel title = new JLabel("🏗️ Продвинутый конструктор тренировок");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title, BorderLayout.CENTER);
        
        // Контент - форма выбора и предпросмотр
        JPanel content = new JPanel(new GridLayout(1, 2, 20, 0));
        content.setOpaque(false);
        content.add(createBuilderSelectionPanel());
        content.add(createBuilderPreviewPanel());
        
        // Кнопки внизу
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.setOpaque(false);
        JButton createBtn = createWhiteButton("✅ Создать и сохранить");
        createBtn.addActionListener(e -> saveAdvancedWorkout());
        buttons.add(createBtn);
        
        panel.add(topBar, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createBuilderSelectionPanel() {
        JPanel card = new JPanel();
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        
        // Шаг 1: Выбор цели тренировки
        JLabel step1 = createLabel("Шаг 1: Выбери цель тренировки");
        step1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        card.add(step1);
        card.add(Box.createVerticalStrut(10));
        
        goalComboBox = new JComboBox<>(WorkoutGoal.values());
        goalComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        goalComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        goalComboBox.addActionListener(e -> onGoalSelected());
        card.add(goalComboBox);
        card.add(Box.createVerticalStrut(20));
        
        // Панель для выбора группы мышц (показывается для силовых)
        muscleGroupPanel = new JPanel();
        muscleGroupPanel.setLayout(new BoxLayout(muscleGroupPanel, BoxLayout.Y_AXIS));
        muscleGroupPanel.setOpaque(false);
        muscleGroupPanel.setVisible(false);
        
        JLabel step2 = createLabel("Шаг 2: Выбери группу мышц");
        step2.setFont(new Font("Segoe UI", Font.BOLD, 16));
        muscleGroupPanel.add(step2);
        muscleGroupPanel.add(Box.createVerticalStrut(10));
        
        muscleGroupComboBox = new JComboBox<>(MuscleGroup.values());
        muscleGroupComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        muscleGroupComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        muscleGroupComboBox.addActionListener(e -> onMuscleGroupSelected());
        muscleGroupPanel.add(muscleGroupComboBox);
        muscleGroupPanel.add(Box.createVerticalStrut(20));
        
        card.add(muscleGroupPanel);
        
        // Панель для выбора упражнений
        JLabel step3 = createLabel("Выбери упражнения:");
        step3.setFont(new Font("Segoe UI", Font.BOLD, 16));
        card.add(step3);
        card.add(Box.createVerticalStrut(10));
        
        exercisesPanel = new JPanel();
        exercisesPanel.setLayout(new BoxLayout(exercisesPanel, BoxLayout.Y_AXIS));
        exercisesPanel.setOpaque(false);
        
        JScrollPane exercisesScroll = new JScrollPane(exercisesPanel);
        exercisesScroll.setOpaque(false);
        exercisesScroll.getViewport().setOpaque(false);
        exercisesScroll.setBorder(null);
        exercisesScroll.setPreferredSize(new Dimension(400, 300));
        card.add(exercisesScroll);
        
        // Инициализируем первую загрузку
        onGoalSelected();
        
        return card;
    }
    
    private JPanel createBuilderPreviewPanel() {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_ORANGE, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel title = new JLabel("👁️ Предпросмотр тренировки");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_WHITE);
        
        // Панель с метриками
        JPanel metricsPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        metricsPanel.setOpaque(false);
        
        levelLabel = createMetricLabel("0", "Уровень: Легкий");
        timeLabel = createMetricLabel("0", "Время: 0 мин");
        
        metricsPanel.add(levelLabel);
        metricsPanel.add(timeLabel);
        
        previewArea = new JTextArea();
        previewArea.setEditable(false);
        previewArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        previewArea.setBackground(new Color(17, 24, 39));
        previewArea.setForeground(TEXT_WHITE);
        previewArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        previewArea.setLineWrap(true);
        previewArea.setText("⚡ Выбери упражнения\n\n✨ Builder создаст программу!");
        
        JScrollPane scroll = new JScrollPane(previewArea);
        scroll.setBorder(null);
        
        JPanel topPanel = new JPanel(new BorderLayout(10, 15));
        topPanel.setOpaque(false);
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(metricsPanel, BorderLayout.SOUTH);
        
        card.add(topPanel, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        
        return card;
    }
    
    private JLabel createMetricLabel(String value, String label) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLbl.setForeground(ACCENT_ORANGE);
        valueLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel textLbl = new JLabel(label);
        textLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textLbl.setForeground(TEXT_GRAY);
        textLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(valueLbl);
        panel.add(textLbl);
        
        return valueLbl;
    }
    
    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(TEXT_WHITE);
        return lbl;
    }
    
    /**
     * Обработчик выбора цели - загружает соответствующие упражнения
     * Демонстрирует Factory Method в действии
     */
    private void onGoalSelected() {
        WorkoutGoal goal = (WorkoutGoal) goalComboBox.getSelectedItem();
        
        // Показываем/скрываем выбор группы мышц
        boolean needsMuscleGroup = (goal == WorkoutGoal.MUSCLE_GAIN || goal == WorkoutGoal.MAINTENANCE);
        muscleGroupPanel.setVisible(needsMuscleGroup);
        
        if (needsMuscleGroup) {
            onMuscleGroupSelected();
        } else {
            // Для похудения загружаем кардио упражнения
            loadWeightLossExercises();
        }
        
        revalidate();
        repaint();
    }
    
    /**
     * Обработчик выбора группы мышц
     */
    private void onMuscleGroupSelected() {
        WorkoutGoal goal = (WorkoutGoal) goalComboBox.getSelectedItem();
        MuscleGroup muscle = (MuscleGroup) muscleGroupComboBox.getSelectedItem();
        
        boolean isForMassGain = (goal == WorkoutGoal.MUSCLE_GAIN);
        loadStrengthExercises(muscle, isForMassGain);
    }
    
    /**
     * Загрузить кардио упражнения для похудения
     * Factory Method создает список упражнений
     */
    private void loadWeightLossExercises() {
        availableExercises = factory.getWeightLossExercises();
        displayExerciseCheckboxes();
    }
    
    /**
     * Загрузить силовые упражнения для группы мышц
     * Factory Method создает упражнения в зависимости от цели
     */
    private void loadStrengthExercises(MuscleGroup muscleGroup, boolean isForMassGain) {
        availableExercises = factory.getStrengthExercises(muscleGroup, isForMassGain);
        displayExerciseCheckboxes();
    }
    
    /**
     * Отобразить чекбоксы упражнений
     */
    private void displayExerciseCheckboxes() {
        exercisesPanel.removeAll();
        exerciseCheckboxes.clear();
        
        for (Exercise ex : availableExercises) {
            JCheckBox checkbox = new JCheckBox(ex.getName() + " (" + ex.getDurationMinutes() + " мин)");
            checkbox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            checkbox.setForeground(TEXT_WHITE);
            checkbox.setOpaque(false);
            checkbox.setFocusPainted(false);
            checkbox.addActionListener(e -> updatePreview());
            
            exerciseCheckboxes.add(checkbox);
            exercisesPanel.add(checkbox);
            exercisesPanel.add(Box.createVerticalStrut(5));
        }
        
        exercisesPanel.revalidate();
        exercisesPanel.repaint();
        
        updatePreview();
    }
    
    /**
     * Обновить предпросмотр тренировки
     * Builder собирает тренировку на основе выбора
     */
    private void updatePreview() {
         if (previewArea == null) return;
        List<Exercise> selected = new ArrayList<>();
        
        for (int i = 0; i < exerciseCheckboxes.size(); i++) {
            if (exerciseCheckboxes.get(i).isSelected()) {
                selected.add(availableExercises.get(i));
            }
        }
        
        int count = selected.size();
        int totalTime = selected.stream().mapToInt(Exercise::getDurationMinutes).sum();
        
        // Определяем уровень по количеству упражнений
        String level;
        if (count <= 2) level = "Легкий 🌱";
        else if (count <= 4) level = "Средний 🔥";
        else level = "Сложный ⚡";
        
        // Обновляем метрики (с проверкой на null)
        if (levelLabel != null) {
            levelLabel.setText(level);
        }
        if (timeLabel != null) {
            timeLabel.setText(totalTime + " мин");
        }
        
        // Обновляем текст предпросмотра
        StringBuilder preview = new StringBuilder();
        preview.append("📋 Программа тренировки\n\n");
        preview.append("🎯 Цель: ").append(((WorkoutGoal)goalComboBox.getSelectedItem()).getDisplayName()).append("\n");
        
        if (muscleGroupPanel.isVisible()) {
            preview.append("💪 Группа: ").append(((MuscleGroup)muscleGroupComboBox.getSelectedItem()).getDisplayName()).append("\n");
        }
        
        preview.append("📊 Уровень: ").append(level).append("\n");
        preview.append("⏱️ Время: ").append(totalTime).append(" мин\n");
        preview.append("🔥 Упражнений: ").append(count).append("\n\n");
        
        if (count > 0) {
            preview.append("Выбранные упражнения:\n");
            for (int i = 0; i < selected.size(); i++) {
                preview.append((i + 1)).append(". ").append(selected.get(i).getName()).append("\n");
            }
        } else {
            preview.append("⚠️ Выбери хотя бы одно\nупражнение!");
        }
        
        previewArea.setText(preview.toString());
    }
    
    /**
     * Сохранить тренировку через Builder паттерн
     */
    private void saveAdvancedWorkout() {
        try {
            List<Exercise> selected = new ArrayList<>();
            
            for (int i = 0; i < exerciseCheckboxes.size(); i++) {
                if (exerciseCheckboxes.get(i).isSelected()) {
                    selected.add(availableExercises.get(i));
                }
            }
            
            if (selected.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Выбери хотя бы одно упражнение!", "Внимание", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Используем Builder для создания тренировки
            builder.reset();
            
            WorkoutGoal goal = (WorkoutGoal) goalComboBox.getSelectedItem();
            String workoutName = goal.getEmoji() + " " + goal.getDisplayName();
            
            if (muscleGroupPanel.isVisible()) {
                MuscleGroup muscle = (MuscleGroup) muscleGroupComboBox.getSelectedItem();
                workoutName += " - " + muscle.getDisplayName();
            }
            
            builder.setName(workoutName)
                   .setDescription(goal.getDescription())
                   .setGoal(goal.getDisplayName());
            
            // Добавляем выбранные упражнения через Builder
            for (Exercise ex : selected) {
                builder.addExercise(ex);
            }
            
            Workout workout = builder.build();
            database.saveWorkout(workout);
            
            JOptionPane.showMessageDialog(this, 
                "✅ Тренировка создана!\n\n" + workout.toString(), 
                "Успех", JOptionPane.INFORMATION_MESSAGE);
            
            showPanel(MAIN_MENU);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "❌ Ошибка: " + ex.getMessage(), 
                "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // ========== БИБЛИОТЕКА УПРАЖНЕНИЙ (без изменений) ==========
    private JPanel createExerciseLibraryPan() {
        GradientPanel panel = new GradientPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.add(createBackButton(), BorderLayout.WEST);
        
        JLabel title = new JLabel("📚 Библиотека упражнений");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title, BorderLayout.CENTER);
        
        JPanel content = new JPanel(new GridLayout(1, 2, 20, 0));
        content.setOpaque(false);
        content.add(createExerciseList());
        content.add(createExerciseDetails());
        
        panel.add(topBar, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createExerciseList() {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_PINK, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel title = new JLabel("💪 Упражнения");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_WHITE);
        
        exerciseListModel = new DefaultListModel<>();
        String[] exercises = {"🏃 Бег", "🚴 Велосипед", "🏊 Плавание", 
            "🏋️ Приседания", "💪 Жим лежа", "🤸 Подтягивания",
            "🧘 Хатха йога", "🌊 Виньяса", "😌 Йога релакс"};
        for (String ex : exercises) exerciseListModel.addElement(ex);
        
        exerciseList = new JList<>(exerciseListModel);
        exerciseList.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        exerciseList.setBackground(new Color(17, 24, 39));
        exerciseList.setForeground(TEXT_WHITE);
        exerciseList.setSelectionBackground(ACCENT_PINK);
        exerciseList.setBorder(new EmptyBorder(10, 10, 10, 10));
        exerciseList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) showExerciseDetails();
        });
        
        card.add(title, BorderLayout.NORTH);
        card.add(new JScrollPane(exerciseList), BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createExerciseDetails() {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_CYAN, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel title = new JLabel("ℹ️ Детали");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_WHITE);
        
        exerciseDetailsArea = new JTextArea();
        exerciseDetailsArea.setEditable(false);
        exerciseDetailsArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        exerciseDetailsArea.setBackground(new Color(17, 24, 39));
        exerciseDetailsArea.setForeground(TEXT_WHITE);
        exerciseDetailsArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        exerciseDetailsArea.setLineWrap(true);
        exerciseDetailsArea.setText("👈 Выбери упражнение");
        
        card.add(title, BorderLayout.NORTH);
        card.add(new JScrollPane(exerciseDetailsArea), BorderLayout.CENTER);
        
        return card;
    }
    
    private void showExerciseDetails() {
        String sel = exerciseList.getSelectedValue();
        if (sel != null) {
            try {
                String name = sel.split(" ", 2)[1].toLowerCase();
                Exercise ex = factory.createPresetExercise(name);
                exerciseDetailsArea.setText(ex.getDetailedInfo() + "\n\n✨ Factory Method!");
            } catch (Exception e) {
                exerciseDetailsArea.setText("❌ Ошибка");
            }
        }
    }
    
    // ========== ИСТОРИЯ ТРЕНИРОВОК ==========
    private JPanel createWorkoutHistoryPan() {
        GradientPanel panel = new GradientPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.add(createBackButton(), BorderLayout.WEST);
        
        JLabel title = new JLabel("📊 История тренировок");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title, BorderLayout.CENTER);
        
        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setOpaque(false);
        
        JTextArea historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        historyArea.setBackground(BG_CARD);
        historyArea.setForeground(TEXT_WHITE);
        historyArea.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Сохраняем ссылку для последующих обновлений
        this.historyTextArea = historyArea;
        
        List<String> workouts = database.getAllWorkoutsInfo();
        if (workouts.isEmpty()) {
            historyArea.setText("📭 Пока нет тренировок\n\nСоздай первую! 💪");
        } else {
            historyArea.setText("📋 Твои тренировки:\n\n" + String.join("\n", workouts));
        }
        
        JScrollPane scroll = new JScrollPane(historyArea);
        scroll.setBorder(BorderFactory.createLineBorder(ACCENT_ORANGE, 2, true));
        
        content.add(scroll, BorderLayout.CENTER);
        
        panel.add(topBar, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ========== PROTOTYPE PANEL ==========
    private JPanel createPrototypePan() {
        GradientPanel panel = new GradientPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.add(createBackButton(), BorderLayout.WEST);
        
        JLabel title = new JLabel("🔄 Прототип упражнений");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(title, BorderLayout.CENTER);
        
        // Главный контент - две колонки
        JPanel content = new JPanel(new GridLayout(1, 2, 20, 20));
        content.setOpaque(false);
        
        // === ЛЕВАЯ КОЛОНКА: Оригинальные упражнения ===
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setOpaque(false);
        
        JLabel leftTitle = new JLabel("📋 Исходные упражнения");
        leftTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        leftTitle.setForeground(TEXT_WHITE);
        leftTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        prototypeOriginalArea = new JTextArea();
        prototypeOriginalArea.setEditable(false);
        prototypeOriginalArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        prototypeOriginalArea.setBackground(BG_CARD);
        prototypeOriginalArea.setForeground(TEXT_WHITE);
        prototypeOriginalArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        prototypeOriginalArea.setText(
            "1️⃣ Бег (Кардио)\n" +
            "   • Время: 30 мин\n" +
            "   • Калории: 300 ккал\n" +
            "   • Интенсивность: 7/10\n\n" +
            "2️⃣ Жим лежа (Силовое)\n" +
            "   • Подходы: 4x8\n" +
            "   • Вес: 80 кг\n" +
            "   • Группа: Грудь\n\n" +
            "3️⃣ Йога (Гибкость)\n" +
            "   • Время: 45 мин\n" +
            "   • Уровень: Средний"
        );
        
        JScrollPane leftScroll = new JScrollPane(prototypeOriginalArea);
        leftScroll.setBorder(BorderFactory.createLineBorder(ACCENT_BLUE, 2, true));
        
        JButton cloneBtn = createStyledButton("🔄 Клонировать", ACCENT_BLUE);
        cloneBtn.addActionListener(e -> cloneExercises());
        
        leftPanel.add(leftTitle, BorderLayout.NORTH);
        leftPanel.add(leftScroll, BorderLayout.CENTER);
        leftPanel.add(cloneBtn, BorderLayout.SOUTH);
        
        // === ПРАВАЯ КОЛОНКА: Клонированные упражнения ===
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setOpaque(false);
        
        JLabel rightTitle = new JLabel("✨ Клонированные копии");
        rightTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        rightTitle.setForeground(TEXT_WHITE);
        rightTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        prototypeClonedArea = new JTextArea();
        prototypeClonedArea.setEditable(false);
        prototypeClonedArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        prototypeClonedArea.setBackground(BG_CARD);
        prototypeClonedArea.setForeground(TEXT_WHITE);
        prototypeClonedArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        prototypeClonedArea.setText("Нажми 'Клонировать' →");
        
        JScrollPane rightScroll = new JScrollPane(prototypeClonedArea);
        rightScroll.setBorder(BorderFactory.createLineBorder(ACCENT_GREEN, 2, true));
        
        rightPanel.add(rightTitle, BorderLayout.NORTH);
        rightPanel.add(rightScroll, BorderLayout.CENTER);
        
        content.add(leftPanel);
        content.add(rightPanel);
        
        panel.add(topBar, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Демонстрация Prototype паттерна - клонирование упражнений
     */
    private void cloneExercises() {
        // Создаем оригинальные упражнения
        Exercise cardio = factory.createCardioExercise("Бег", "Кардио тренировка", 30, 5.0);
        Exercise strength = factory.createStrengthExercise("Жим лежа", "Силовая", 4, 8, 80.0, "CHEST");
        
        // КЛОНИРУЕМ через Prototype паттерн!
        Exercise cardioClone = cardio.clone();
        Exercise strengthClone = strength.clone();
        
        // Показываем результат клонирования
        StringBuilder result = new StringBuilder();
        result.append("✅ КЛОНИРОВАНИЕ ЗАВЕРШЕНО!\n\n");
        result.append("Оригинал и клон - РАЗНЫЕ объекты:\n\n");
        
        result.append("1️⃣ Бег (КОПИЯ)\n");
        result.append("   • ").append(cardio != cardioClone ? "✅" : "❌").append(" original != clone\n");
        result.append("   • Время: ").append(cardioClone.getDurationMinutes()).append(" мин\n");
        result.append("   • Калории: ").append(cardioClone.getCaloriesBurned()).append(" ккал\n\n");
        
        result.append("2️⃣ Жим лежа (КОПИЯ)\n");
        result.append("   • ").append(strength != strengthClone ? "✅" : "❌").append(" original != clone\n");
        result.append("   • Время: ").append(strengthClone.getDurationMinutes()).append(" мин\n");
        result.append("   • Калории: ").append(strengthClone.getCaloriesBurned()).append(" ккал\n\n");
        
        result.append("💡 Prototype Pattern:\n");
        result.append("Создали копии без привязки\n");
        result.append("к конкретным классам!");
        
        // ОБНОВЛЕНИЕ ТЕКСТА В EDT
        final String resultText = result.toString();
        SwingUtilities.invokeLater(() -> {
            prototypeClonedArea.setText(resultText);
            prototypeClonedArea.revalidate();
            prototypeClonedArea.repaint();
        });
        
        // Предлагаем сохранить клонированные упражнения как тренировку
        int choice = JOptionPane.showConfirmDialog(this, 
            "✅ Упражнения клонированы!\n\n" +
            "original != clone = true\n" +
            "Это разные объекты в памяти!\n\n" +
            "💾 Сохранить как тренировку?", 
            "Prototype Pattern", 
            JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            // Создаем тренировку из клонированных упражнений через Builder
            builder.reset()
                   .setName("🔄 Клонированная тренировка")
                   .setDescription("Создана из клонов упражнений")
                   .setGoal("Демонстрация Prototype")
                   .addExercise(cardioClone)
                   .addExercise(strengthClone);
            
            Workout workout = builder.build();
            database.saveWorkout(workout);
            
            // Обновляем историю
            refreshWorkoutHistory();
            
            JOptionPane.showMessageDialog(this,
                "✅ Тренировка сохранена!\n\n" +
                "📋 Использованы паттерны:\n" +
                "🔄 Prototype - клонирование\n" +
                "🏗️ Builder - создание Workout\n" +
                "🔒 Singleton - сохранение в БД",
                "Успех",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    // ========== ДИАЛОГИ ==========
    private void showStats() {
        String stats = database.getUserStatistics();
        JTextArea area = new JTextArea(stats);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setEditable(false);
        area.setBackground(BG_CARD);
        area.setForeground(TEXT_WHITE);
        area.setBorder(new EmptyBorder(15, 15, 15, 15));
        JOptionPane.showMessageDialog(this, area, "📊 Статистика", JOptionPane.PLAIN_MESSAGE);
    }
    
    private void showAbout() {
        String info = "🎯 Паттерны:\n\n" +
            "🏭 Factory Method - Создание упражнений\n" +
            "🔒 Singleton - База данных\n" +
            "🏗️ Builder - Конструктор тренировок\n" +
            "🔄 Prototype - Клонирование\n\n" +
            "✨ Все в одном окне!";
        
        JTextArea area = new JTextArea(info);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setEditable(false);
        area.setBackground(BG_CARD);
        area.setForeground(TEXT_WHITE);
        area.setBorder(new EmptyBorder(15, 15, 15, 15));
        JOptionPane.showMessageDialog(this, area, "О приложении", JOptionPane.INFORMATION_MESSAGE);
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
}
