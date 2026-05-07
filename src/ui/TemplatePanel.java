package ui;

import template.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TemplatePanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_ROSE = new Color(244, 63, 94);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private Runnable backToMenuAction;
    private JComboBox<String> templateComboBox;
    private JTextArea resultArea;
    
    public TemplatePanel(Runnable backToMenuAction) {
        this.backToMenuAction = backToMenuAction;
        
        setLayout(new BorderLayout(20, 20));
        setBackground(BG_DARK);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel title = new JLabel("📋 Template Method - Шаблоны тренировок");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Общий алгоритм с вариативными шагами");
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
        
        JLabel label = new JLabel("Выбери тип тренировки:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        templateComboBox = new JComboBox<>(new String[] {
            "☀️ Утренняя (лёгкая)",
            "🌙 Вечерняя (средняя)",
            "💪 Интенсивная (тяжёлая)",
            "🌿 Восстановительная"
        });
        templateComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JButton executeButton = createStyledButton("▶️ Выполнить тренировку");
        executeButton.addActionListener(e -> executeWorkout());
        
        JPanel infoPanel = createInfoPanel();
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(templateComboBox, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.add(infoPanel, BorderLayout.NORTH);
        bottomPanel.add(executeButton, BorderLayout.SOUTH);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT_ROSE, 2),
            "Шаблонный метод:",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT_WHITE
        ));
        
        String[] steps = {
            "1. Разминка (общая)",
            "2. Основная часть (переопределяется)",
            "3. Заминка (общая)",
            "4. Растяжка (общая)",
            "5. Отдых? (hook метод)"
        };
        
        for (String step : steps) {
            JLabel stepLabel = new JLabel(step);
            stepLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            stepLabel.setForeground(TEXT_WHITE);
            panel.add(stepLabel);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("📋 Ход выполнения:");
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
            "📋 ПАТТЕРН TEMPLATE METHOD\n\n" +
            "Определяет скелет алгоритма в методе,\n" +
            "оставляя подклассам реализацию некоторых шагов.\n\n" +
            "Общие шаги (разминка, заминка, растяжка) - одинаковые.\n" +
            "Основная часть - переопределяется в подклассах.\n\n" +
            "Выбери тип и нажми 'Выполнить тренировку'!"
        );
        
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_ROSE, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void executeWorkout() {
        String selected = (String) templateComboBox.getSelectedItem();
        
        WorkoutTemplate template = null;
        if (selected.contains("Утренняя")) {
            template = new MorningWorkout();
        } else if (selected.contains("Вечерняя")) {
            template = new EveningWorkout();
        } else if (selected.contains("Интенсивная")) {
            template = new IntensiveWorkout();
        } else if (selected.contains("Восстановительная")) {
            template = new RecoveryWorkout();
        }
        
        if (template != null) {
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            java.io.PrintStream ps = new java.io.PrintStream(baos);
            java.io.PrintStream old = System.out;
            System.setOut(ps);
            
            template.performWorkout();
            
            System.out.flush();
            System.setOut(old);
            
            resultArea.setText(baos.toString());
            resultArea.setCaretPosition(0);
        }
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_ROSE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 40));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_ROSE.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_ROSE);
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
