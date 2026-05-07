package command;

public interface WorkoutCommand {
    void execute();
    void undo();
    String getDescription();
}
