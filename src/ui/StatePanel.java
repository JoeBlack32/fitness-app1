package ui;

import state.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StatePanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_LIME = new Color(132, 204, 22);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private Runnable backToMenuAction;
    private UserProfile userProfile;
    private JLabel levelLabel, workoutsLabel, progressLabel, adviceLabel;
    private JTextArea recommendationsArea;
    private JProgressBar progressBar;
    
    public StatePanel(Runnable backToMenuAction) {
        this.backToMenuAction = backToMenuAction;
        this.userProfile = new UserProfile("Пользователь");
        
        setLayout(new BorderLayout(20, 20));
        setBackground(BG_DARK);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
        
     updateStateUI();
    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel title = new JLabel("🎭 State - Уровень пользователя");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Поведение меняется в зависимости от состояния");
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
        
        JLabel label = new JLabel("👤 Профиль:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        JPanel profilePanel = createProfilePanel();
        JPanel progressPanel = createProgressPanel();
        
        JButton completeButton = createStyledButton("✅ Завершить тренировку");
        completeButton.addActionListener(e -> completeWorkout());
        
        JButton resetButton = createStyledButton("🔄 Сбросить прогресс");
        resetButton.setBackground(new Color(239, 68, 68));
        resetButton.addActionListener(e -> resetProgress());
        
        JPanel buttonsPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        buttonsPanel.setOpaque(false);
        buttonsPanel.add(completeButton);
        buttonsPanel.add(resetButton);
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(profilePanel, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.add(progressPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonsPanel, BorderLayout.SOUTH);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createProfilePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        levelLabel = new JLabel("Уровень: 🌱 Новичок");
        levelLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        levelLabel.setForeground(ACCENT_LIME);
        
        workoutsLabel = new JLabel("Тренировок: 0");
        workoutsLabel.setFont(new Font("Consolas", Font.BOLD, 14));
        workoutsLabel.setForeground(TEXT_WHITE);
        
        adviceLabel = new JLabel("Совет: Начни с малого!");
        adviceLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        adviceLabel.setForeground(TEXT_GRAY);
        
        panel.add(levelLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(workoutsLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(adviceLabel);
        
        return panel;
    }
    
    private JPanel createProgressPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT_LIME, 2),
            "Прогресс до повышения:",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT_WHITE
        ));
        
        progressLabel = new JLabel("0/10 (0%)");
        progressLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        progressLabel.setForeground(TEXT_WHITE);
        
        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setForeground(ACCENT_LIME);
        
        panel.add(progressLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(progressBar);
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("📊 Рекомендации:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        recommendationsArea = new JTextArea();
        recommendationsArea.setEditable(false);
        recommendationsArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        recommendationsArea.setBackground(BG_DARK);
        recommendationsArea.setForeground(TEXT_WHITE);
        recommendationsArea.setLineWrap(true);
        recommendationsArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(recommendationsArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_LIME, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void completeWorkout() {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream old = System.out;
        System.setOut(ps);
        
        userProfile.completeWorkout();
        userProfile.getRecommendations();
        
        System.out.flush();
        System.setOut(old);
        
     updateStateUI();
        recommendationsArea.setText(baos.toString());
        recommendationsArea.setCaretPosition(0);
    }
    
    private void resetProgress() {
        userProfile = new UserProfile("Пользователь");
     updateStateUI();
        recommendationsArea.setText(
            "🎭 ПАТТЕРН STATE\n\n" +
            "Прогресс сброшен!\n" +
            "Начинаем с уровня 'Новичок'.\n\n" +
            "Завершай тренировки чтобы повышать уровень!"
        );
    }
    
    private void updateStateUI() {
        UserState state = userProfile.getCurrentState();
        int completed = userProfile.getCompletedWorkouts();
        
        levelLabel.setText("Уровень: " + state.getStateName());
        workoutsLabel.setText("Тренировок: " + completed);
        adviceLabel.setText("💡 " + state.getAdvice());
        
        // Обновляем прогресс-бар
        int target = 10; // Для новичка
        if (state instanceof IntermediateState) {
            target = 30;
        } else if (state instanceof AdvancedState) {
            target = 100;
        }
        
        int progress = Math.min(100, (completed * 100) / target);
        progressBar.setValue(progress);
        progressLabel.setText(completed + "/" + target + " (" + progress + "%)");
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_LIME);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 40));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.getBackground().equals(ACCENT_LIME)) {
                    button.setBackground(ACCENT_LIME.brighter());
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (!button.getBackground().equals(new Color(239, 68, 68))) {
                    button.setBackground(ACCENT_LIME);
                }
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
