/**
 * The command class to give a gift to the pet
 * @author Dorty Makaloni
 */
public class GiftCommand implements Command {
    private final Pet1 pet;

    public GiftCommand(Pet1 pet) {
        this.pet = pet;
    }

    @Override
    public void execute() {
        pet.gifts();
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("Unimplemented method 'undo'");
    } 
}
