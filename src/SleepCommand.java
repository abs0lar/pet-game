/**
 * The command class to put the pet to sleep
 * @author Dorty Makaloni
 */
public class SleepCommand implements Command {
    private final Pet1 pet;

    public SleepCommand(Pet1 pet) {
        this.pet = pet;
    }

    @Override
    public void execute() {
        pet.sleep();
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("Unimplemented method 'undo'");
    }    
}
