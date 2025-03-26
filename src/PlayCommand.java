/**
 * The command class to play with the pet
 * @author Dorty Makaloni
 */
public class PlayCommand implements Command {
    private final Pet1 pet;

    public PlayCommand(Pet1 pet) {
        this.pet = pet;
    }

    @Override
    public void execute() {
        pet.play();
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("Unimplemented method 'undo'");
    } 
}
