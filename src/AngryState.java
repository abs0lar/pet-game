/**
 * This class handles the pet when it is angry.
 * @author Dorty Makaloni
 */
public class AngryState implements PetState{

    @Override
    public void sleep(Pet pet) {
        System.out.println("The pet is too angry to sleep!");
    }

    @Override
    public void feed(Pet pet) {
        System.out.println("The pet is too angry to eat!");
    }

    @Override
    public void gifts(Pet pet) {
        System.out.println("You give a gift to your pet and it enjoys the gift!");
        if (pet.getHappiness() + 25 > pet.getHappiness()) {
            pet.setHappiness(pet.getHappiness());
        }
        else
            pet.setHappiness(pet.getHappiness() + 25);
    }

    @Override
    public void visitVet(Pet pet) {
        System.out.println("The pet is too angry to go with you to a vet!");
    }

    @Override
    public void play(Pet pet){
        System.out.println("You play with the pet and it is satisfied!");
        if (pet.getHappiness() + 30 > pet.getHappiness()) {
            pet.setHappiness(pet.getHappiness());
        }
        else
            pet.setHappiness(pet.getHappiness() + 30);
    }

    @Override
    public void exercise(Pet pet) {
        System.out.println("The pet is too angry to exercise!");
        pet.updateState();
    }

}