/**
 * The command class to visit the vet with your pet
 */
public class VetCommand implements Command {
    private final Pet1 pet;

    public VetCommand(Pet1 pet) {
        this.pet = pet;
    }

    @Override
    public void execute() {
        pet.visitVet();
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("Unimplemented method 'undo'");
    } 

}
