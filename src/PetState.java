/**
 * This is the interface for the state classes to use
 * that will be used in child classes.
 * @author Dorty Makaloni
 */
public interface PetState {
    
    /**
     * Makes the pet sleep
     * @param pet
     */
    public abstract void sleep(Pet pet);

    /**
     * Feeds the pet
     * @param pet
     */
    public abstract void feed(Pet pet);

    /**
     * Gives a gift to the pet
     * @param pet
     */
    public abstract void gifts(Pet pet);

    /**
     * Takes the pet to the vet
     * @param pet
     */
    public abstract void visitVet(Pet pet);

    /**
     * PLays with the pet
     * @param pet
     */
    public abstract void play(Pet pet);

    /**
     * Exercises the pet
     * @param pet
     */
    public abstract void exercise(Pet pet);


}
