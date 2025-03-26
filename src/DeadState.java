/**
 * This class handles the pet when it is dead.
 * @author Dorty Makaloni
 */
public class DeadState implements PetState{

    @Override
    public void sleep(Pet pet) {
        System.out.println("The pet is dead. It does not require sleep.");
    }

    @Override
    public void feed(Pet pet) {
        System.out.println("The pet is dead. It cannot be fed.");
    }

    @Override
    public void gifts(Pet pet) {
        System.out.println("The pet is dead. It cannot receive gifts.");
    }

    @Override
    public void visitVet(Pet pet) {
        System.out.println("The pet is dead. It cannot visit a vet.");
    }
    
    @Override
    public void play(Pet pet) {
        System.out.println("The pet is dead. It cannot play.");
    }

    @Override
    public void exercise(Pet pet) {
        System.out.println("The pet is dead. It cannot exercise.");
    }

}