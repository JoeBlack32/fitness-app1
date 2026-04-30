package ui;

import proxy.*;
import model.Exercise;
import factory.ExerciseFactory;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import database.WorkoutDatabase;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * GUI панель для демонстрации паттерна PROXY
 * 
 * Показывает контроль доступа к Premium контенту.
 * Proxy блокирует доступ без подписки и делегирует с подпиской.
 */
public class ProxyPanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_PINK = new Color(236, 72, 153);
    private static final Color ACCENT_GREEN = new Color(34, 197, 94);
    private static final Color ACCENT_RED = new Color(239, 68, 68);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private List<ExerciseProxy> proxyExercises;
    private boolean hasPremium = false;
    
    private JList<String> exerciseList;
    private DefaultListModel<String> exerciseListModel;
    private JTextArea detailsArea;
    private JLabel statusLabel;
    private JButton togglePremiumButton;
    private JButton viewDetailsButton;
    private JButton viewVideoButton;
    private JButton viewRecommendationsButton;

    private WorkoutDatabase database;
    
    public ProxyPanel() {

        this.database = WorkoutDatabase.getInstance();

        proxyExercises = new ArrayList<>();
        createProxyExercises();
        
        setLayout(new BorderLayout(20, 20));
        setBackground(BG_DARK);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
    }
    
    private void createProxyExercises() {
        ExerciseFactory factory = new ExerciseFactory();
        
        // Создаем упражнения и оборачиваем их в Proxy
        Exercise hiit = factory.createCardioExercise("HIIT тренировка", "Интенсивная", 25, 10.0);
        Exercise yoga = factory.createYogaExercise("Йога продвинутая", "Для опытных", 60, "Продвинутый", "Баланс");
        Exercise crossfit = factory.createStrengthExercise("CrossFit комплекс", "Функциональная", 5, 12, 60.0, "FULL_BODY");
        
        proxyExercises.add(new ExerciseProxy(hiit, hasPremium));
        proxyExercises.add(new ExerciseProxy(yoga, hasPremium));
        proxyExercises.add(new ExerciseProxy(crossfit, hasPremium));
    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel title = new JLabel("🔒 Proxy - Контроль доступа");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Proxy проверяет права доступа перед вызовом методов");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(TEXT_GRAY);
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);
        
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setOpaque(false);
        rightPanel.add(createStatusPanel(), BorderLayout.CENTER);
        rightPanel.add(createBackButton(), BorderLayout.EAST);

        panel.add(textPanel, BorderLayout.WEST);
        panel.add(rightPanel, BorderLayout.EAST);

        return panel;
    }
    
    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        
        statusLabel = new JLabel("🆓 FREE аккаунт");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        statusLabel.setForeground(ACCENT_RED);
        
        togglePremiumButton = createStyledButton("⭐ Активировать Premium");
        togglePremiumButton.setBackground(ACCENT_GREEN);
        togglePremiumButton.addActionListener(e -> togglePremium());
        
        panel.add(statusLabel, BorderLayout.NORTH);
        panel.add(togglePremiumButton, BorderLayout.SOUTH);
        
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
        
        JLabel label = new JLabel("📚 Premium упражнения:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        exerciseListModel = new DefaultListModel<>();
        updateExerciseList();
        
        exerciseList = new JList<>(exerciseListModel);
        exerciseList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        exerciseList.setBackground(BG_DARK);
        exerciseList.setForeground(TEXT_WHITE);
        exerciseList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(exerciseList);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_PINK, 2));
        
        JPanel buttonsPanel = createButtonsPanel();
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonsPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 10));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        viewDetailsButton = createStyledButton("📖 Детальное описание");
        viewDetailsButton.setBackground(ACCENT_PINK);
        viewDetailsButton.addActionListener(e -> viewDetails());
        
        viewVideoButton = createStyledButton("🎥 Видео-инструкция");
        viewVideoButton.setBackground(ACCENT_PINK);
        viewVideoButton.addActionListener(e -> viewVideo());
        
        viewRecommendationsButton = createStyledButton("💡 Персональные советы");
        viewRecommendationsButton.setBackground(ACCENT_PINK);
        viewRecommendationsButton.addActionListener(e -> viewRecommendations());
        
        panel.add(viewDetailsButton);
        panel.add(viewVideoButton);
        panel.add(viewRecommendationsButton);
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("ℹ️ Информация:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        detailsArea.setBackground(BG_DARK);
        detailsArea.setForeground(TEXT_WHITE);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setText(
            "🔒 ПАТТЕРН PROXY\n\n" +
            "Proxy контролирует доступ к объектам:\n\n" +
            "• БЕЗ Premium: блокирует вызовы\n" +
            "• С Premium: делегирует реальному объекту\n\n" +
            "Попробуй:\n" +
            "1. Выбери упражнение из списка\n" +
            "2. Попробуй открыть детали (будет заблокировано)\n" +
            "3. Активируй Premium\n" +
            "4. Попробуй снова - теперь работает!\n\n" +
            "Выбери упражнение чтобы начать..."
        );
        
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_PINK, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void updateExerciseList() {
        exerciseListModel.clear();
        for (ExerciseProxy proxy : proxyExercises) {
            String icon = proxy.isAvailable() ? "✅" : "🔒";
            String level = proxy.getAccessLevel();
            exerciseListModel.addElement(icon + " " + proxy.getExercise().getName() + " [" + level + "]");
        }
    }
    
    private void togglePremium() {
        hasPremium = !hasPremium;
        
        // Обновляем все прокси
        for (ExerciseProxy proxy : proxyExercises) {
            if (hasPremium) {
                proxy.activatePremium();
            } else {
                proxy.deactivatePremium();
            }
        }
        
        // Обновляем UI
        if (hasPremium) {
            statusLabel.setText("⭐ PREMIUM аккаунт");
            statusLabel.setForeground(ACCENT_GREEN);
            togglePremiumButton.setText("🔒 Деактивировать Premium");
            togglePremiumButton.setBackground(ACCENT_RED);
            
            detailsArea.setText(
                "✅ PREMIUM АКТИВИРОВАН!\n\n" +
                "Теперь Proxy пропускает все запросы к реальным объектам.\n\n" +
                "Попробуй:\n" +
                "• Открыть детальное описание\n" +
                "• Посмотреть видео\n" +
                "• Получить персональные советы\n\n" +
                "Всё работает! 🎉"
            );
        } else {
            statusLabel.setText("🆓 FREE аккаунт");
            statusLabel.setForeground(ACCENT_RED);
            togglePremiumButton.setText("⭐ Активировать Premium");
            togglePremiumButton.setBackground(ACCENT_GREEN);
            
            detailsArea.setText(
                "🔒 PREMIUM ДЕАКТИВИРОВАН\n\n" +
                "Proxy снова блокирует доступ к Premium функциям.\n\n" +
                "Попробуй нажать на кнопки - увидишь сообщения об ограничении."
            );
        }
        
        updateExerciseList();
        System.out.println("\n🔄 PROXY: Статус изменен на " + (hasPremium ? "PREMIUM" : "FREE"));
    }
    
    private void viewDetails() {
        ExerciseProxy proxy = getSelectedProxy();
        if (proxy == null) {
            JOptionPane.showMessageDialog(this, "Выбери упражнение из списка!");
            return;
        }
        
        System.out.println("\n🔍 Попытка просмотра деталей...");
        String details = proxy.getDetailedDescription();
        detailsArea.setText(details);
        
        if (!proxy.isAvailable()) {
            showPremiumRequired();
        }
    }
    
    private void viewVideo() {
        ExerciseProxy proxy = getSelectedProxy();
        if (proxy == null) {
            JOptionPane.showMessageDialog(this, "Выбери упражнение из списка!");
            return;
        }
        
        System.out.println("\n🎥 Попытка просмотра видео...");
        String videoUrl = proxy.getVideoUrl();
        
        if (videoUrl != null) {
            detailsArea.setText(
                "🎥 ВИДЕО-ИНСТРУКЦИЯ\n\n" +
                "URL: " + videoUrl + "\n\n" +
                "✅ Premium активен - видео доступно!\n\n" +
                "В реальном приложении здесь бы открылся\n" +
                "видео-плеер с HD инструкцией."
            );
        } else {
            showPremiumRequired();
        }
    }
    
    private void viewRecommendations() {
        ExerciseProxy proxy = getSelectedProxy();
        if (proxy == null) {
            JOptionPane.showMessageDialog(this, "Выбери упражнение из списка!");
            return;
        }
        
        System.out.println("\n💡 Попытка получения рекомендаций...");
        String recommendations = proxy.getPersonalRecommendations();
        detailsArea.setText(recommendations);
        
        if (!proxy.isAvailable()) {
            showPremiumRequired();
        }
    }
    
    private ExerciseProxy getSelectedProxy() {
        int index = exerciseList.getSelectedIndex();
        if (index == -1 || index >= proxyExercises.size()) {
            return null;
        }
        return proxyExercises.get(index);
    }
    
    private void showPremiumRequired() {
        JOptionPane.showMessageDialog(this,
            "🔒 ДОСТУП ОГРАНИЧЕН!\n\n" +
            "Эта функция доступна только для Premium подписчиков.\n\n" +
            "Паттерн Proxy заблокировал запрос!\n\n" +
            "Активируй Premium чтобы получить доступ.",
            "Требуется Premium",
            JOptionPane.WARNING_MESSAGE);
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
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
