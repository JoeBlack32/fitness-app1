package command;

import model.Exercise;

public class RemoveExerciseCommand implements WorkoutCommand {
    private WorkoutEditor editor;
    private Exercise exercise;
    
    public RemoveExerciseCommand(WorkoutEditor editor, Exercise exercise) {
        this.editor = editor;
        this.exercise = exercise;
    }
    
    @Override
    public void execute() {
        editor.removeExercise(exercise);
    }
    
    @Override
    public void undo() {
        editor.addExercise(exercise);
    }
    
    @Override
    public String getDescription() {
        return "Удалено: " + exercise.getName();
    }
}
