package command;

import model.Exercise;

public class AddExerciseCommand implements WorkoutCommand {
    private WorkoutEditor editor;
    private Exercise exercise;
    
    public AddExerciseCommand(WorkoutEditor editor, Exercise exercise) {
        this.editor = editor;
        this.exercise = exercise;
    }
    
    @Override
    public void execute() {
        editor.addExercise(exercise);
    }
    
    @Override
    public void undo() {
        editor.removeExercise(exercise);
    }
    
    @Override
    public String getDescription() {
        return "Добавлено: " + exercise.getName();
    }
}
