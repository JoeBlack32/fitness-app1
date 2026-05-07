package ui;

import command.*;
import model.Exercise;
import factory.ExerciseFactory;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class CommandPanel extends JPanel {
    
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color ACCENT_INDIGO = new Color(99, 102, 241);
    private static final Color TEXT_WHITE = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);
    
    private Runnable backToMenuAction;
    private WorkoutEditor editor;
    private CommandHistory history;
    private ExerciseFactory factory;
    private DefaultListModel<String> exerciseListModel;
    private JList<String> exerciseList;
    private JTextArea historyArea;
    private JButton undoButton, redoButton;
    
    public CommandPanel(Runnable backToMenuAction) {
        this.backToMenuAction = backToMenuAction;
        this.editor = new WorkoutEditor();
        this.history = new CommandHistory();
        this.factory = new ExerciseFactory();
        
        setLayout(new BorderLayout(20, 20));
        setBackground(BG_DARK);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
    }
    
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel title = new JLabel("⚡ Command - История действий");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_WHITE);
        
        JLabel subtitle = new JLabel("Undo/Redo для всех операций с тренировками");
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
        
        JLabel label = new JLabel("Текущая тренировка:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        exerciseListModel = new DefaultListModel<>();
        exerciseList = new JList<>(exerciseListModel);
        exerciseList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        exerciseList.setBackground(BG_DARK);
        exerciseList.setForeground(TEXT_WHITE);
        
        JScrollPane scrollPane = new JScrollPane(exerciseList);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_INDIGO, 2));
        
        JPanel buttonsPanel = createButtonsPanel();
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonsPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 10, 10));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        JButton addButton = createSmallButton("+ Добавить");
        addButton.addActionListener(e -> addExercise());
        
        JButton removeButton = createSmallButton("- Удалить");
        removeButton.addActionListener(e -> removeExercise());
        
        undoButton = createSmallButton("↶ Undo");
        undoButton.addActionListener(e -> undo());
        
        redoButton = createSmallButton("↷ Redo");
        redoButton.addActionListener(e -> redo());
        
        panel.add(addButton);
        panel.add(removeButton);
        panel.add(new JLabel());
        panel.add(undoButton);
        panel.add(redoButton);
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("📝 История команд:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_WHITE);
        
        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        historyArea.setBackground(BG_DARK);
        historyArea.setForeground(TEXT_WHITE);
        historyArea.setLineWrap(true);
        historyArea.setWrapStyleWord(true);
        historyArea.setText(
            "⚡ ПАТТЕРН COMMAND\n\n" +
            "Каждое действие инкапсулировано как объект-команда.\n\n" +
            "Команды можно:\n" +
            "• Выполнять (execute)\n" +
            "• Отменять (undo)\n" +
            "• Возвращать (redo)\n" +
            "• Хранить в истории\n\n" +
            "Попробуй добавить упражнения и отменить действия!"
        );
        
        JScrollPane scrollPane = new JScrollPane(historyArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(ACCENT_INDIGO, 2));
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void addExercise() {
        String[] exercises = {"Бег", "Отжимания", "Приседания", "Планка", "Скакалка"};
        String selected = (String) JOptionPane.showInputDialog(
            this, "Выбери упражнение:", "Добавить упражнение",
            JOptionPane.PLAIN_MESSAGE, null, exercises, exercises[0]
        );
        
        if (selected != null) {
            Exercise exercise = factory.createCardioExercise(selected, "Тест", 20, 5.0);
            WorkoutCommand command = new AddExerciseCommand(editor, exercise);
            
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            java.io.PrintStream ps = new java.io.PrintStream(baos);
            java.io.PrintStream old = System.out;
            System.setOut(ps);
            
            history.executeCommand(command);
            
            System.out.flush();
            System.setOut(old);
            
            updateUI();
            appendHistory(baos.toString());
        }
    }
    
    private void removeExercise() {
        int index = exerciseList.getSelectedIndex();
        if (index >= 0) {
            List<Exercise> exercises = editor.getExercises();
            Exercise exercise = exercises.get(index);
            WorkoutCommand command = new RemoveExerciseCommand(editor, exercise);
            
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            java.io.PrintStream ps = new java.io.PrintStream(baos);
            java.io.PrintStream old = System.out;
            System.setOut(ps);
            
            history.executeCommand(command);
            
            System.out.flush();
            System.setOut(old);
            
            updateUI();
            appendHistory(baos.toString());
        } else {
            JOptionPane.showMessageDialog(this, "Выбери упражнение для удаления!");
        }
    }
    
    private void undo() {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream old = System.out;
        System.setOut(ps);
        
        history.undo();
        
        System.out.flush();
        System.setOut(old);
        
        updateUI();
        appendHistory(baos.toString());
    }
    
    private void redo() {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream old = System.out;
        System.setOut(ps);
        
        history.redo();
        
        System.out.flush();
        System.setOut(old);
        
        updateUI();
        appendHistory(baos.toString());
    }
    
    private void updateUI() {
        exerciseListModel.clear();
        List<Exercise> exercises = editor.getExercises();
        for (int i = 0; i < exercises.size(); i++) {
            exerciseListModel.addElement((i + 1) + ". " + exercises.get(i).getName());
        }
        
        undoButton.setEnabled(history.canUndo());
        redoButton.setEnabled(history.canRedo());
    }
    
    private void appendHistory(String text) {
        historyArea.append("\n" + text);
        historyArea.setCaretPosition(historyArea.getDocument().getLength());
    }
    
    private JButton createSmallButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_INDIGO);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_INDIGO.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_INDIGO);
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
