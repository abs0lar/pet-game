/**
 * The command class to make the pet exercise
 * @author Dorty Makaloni
 */
public class ExerciseCommand implements Command {
    private final Pet1 pet;

    public ExerciseCommand(Pet1 pet) {
        this.pet = pet;
    }

    @Override
    public void execute() {
        pet.exercise();
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("Unimplemented method 'undo'");
    } 
}
