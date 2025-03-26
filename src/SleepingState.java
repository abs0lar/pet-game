/**
 * This class handles the pet when it is hungry.
 * @author Dorty Makaloni
 */
public class SleepingState implements PetState{

    @Override
    public void sleep(Pet pet) {
        System.out.println("The pet is currently sleeping...");

        while (pet.getSleep() + 5 < pet.getMaxSleep())
            pet.setSleep(pet.getSleep() + 5);
        
        pet.setSleep(pet.getMaxSleep());
        System.out.println("The pet is fully rested.");
        pet.updateState();
    }

    @Override
    public void feed(Pet pet) {
        System.out.println("The pet is sleeping. It cannot be fed.");
    }

    @Override
    public void gifts(Pet pet) {
        System.out.println("The pet is sleeping. It cannot receive gifts.");
    }

    @Override
    public void visitVet(Pet pet) {
        System.out.println("The pet is sleeping. It cannot visit a vet.");
    }

    @Override
    public void play(Pet pet) {
        System.out.println("The pet is sleeping. It cannot play.");
    }

    @Override
    public void exercise(Pet pet) {
        System.out.println("The pet is sleeping. It cannot exercise.");
    }

}