/**
 * The command class to feed the pet
 * @author Dorty Makaloni
 */
public class FeedCommand implements Command {
    private final Pet1 pet;

    public FeedCommand(Pet1 pet) {
        this.pet = pet;
    }

    @Override
    public void execute() {
        pet.feed();
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("Unimplemented method 'undo'");
    }
}