package command;

import java.util.Stack;

public class CommandHistory {
    private Stack<WorkoutCommand> history = new Stack<>();
    private Stack<WorkoutCommand> redoStack = new Stack<>();
    
    public void executeCommand(WorkoutCommand command) {
        command.execute();
        history.push(command);
        redoStack.clear();
        System.out.println("📝 Команда выполнена: " + command.getDescription());
    }
    
    public void undo() {
        if (!history.isEmpty()) {
            WorkoutCommand command = history.pop();
            command.undo();
            redoStack.push(command);
            System.out.println("↶ Отменено: " + command.getDescription());
        } else {
            System.out.println("⚠️ Нечего отменять!");
        }
    }
    
    public void redo() {
        if (!redoStack.isEmpty()) {
            WorkoutCommand command = redoStack.pop();
            command.execute();
            history.push(command);
            System.out.println("↷ Возвращено: " + command.getDescription());
        } else {
            System.out.println("⚠️ Нечего возвращать!");
        }
    }
    
    public boolean canUndo() {
        return !history.isEmpty();
    }
    
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
    
    public Stack<WorkoutCommand> getHistory() {
        return new Stack<WorkoutCommand>() {{
            addAll(history);
        }};
    }
}
