/**
 * This class handles the pet when it is hungry.
 * @author Dorty Makaloni
 */
public class HungryState implements PetState{

    @Override
    public void sleep(Pet pet) {
        System.out.println("The pet is sleeping while hungry...");

        while (pet.getSleep() + 5 < pet.getMaxSleep())
            pet.setSleep(pet.getSleep() + 5);
        
        pet.setSleep(pet.getMaxSleep());
        System.out.println("The pet is fully rested.");
        pet.updateState();
    }

    @Override
    public void feed(Pet pet) {
        System.out.println("The pet eagerly eats it food!");

        if (pet.getFullness() + 10 > pet.getMaxFullness())
            pet.setFullness(pet.getMaxFullness());
        else
            pet.setFullness(pet.getFullness() + 10);

        if (pet.getFullness() == pet.getMaxFullness())
            System.out.println("The pet is full.");

        pet.updateState();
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
        System.out.println("You take the pet to a vet.");
        if (pet.getHealth() + 30 > pet.getHealth()) {
            pet.setHealth(pet.getHealth());
        }
        else
            pet.setHealth(pet.getHealth() + 30);
    }

    @Override
    public void play(Pet pet){
        System.out.println("You play with the pet.");
        if (pet.getHappiness() + 30 > pet.getHappiness()) {
            pet.setHappiness(pet.getHappiness());
        }
        else
            pet.setHappiness(pet.getHappiness() + 30);
    }

    @Override
    public void exercise(Pet pet) {
        System.out.println("The pet is exercised while hungry!");

        // Decrease sleep
        if (pet.getSleep() - 10 < 0)
            pet.setSleep(0);
        else
            pet.setSleep(pet.getSleep() - 10);

        // Decrease fullness
        if (pet.getFullness() - 10 < 0)
            pet.setFullness(0);
        else
            pet.setFullness(pet.getFullness() - 10);
        
        // Increase health
        if (pet.getHealth() + 10 > pet.getMaxHealth())
            pet.setHealth(pet.getMaxHealth());
        else
            pet.setHealth(pet.getHealth() + 10);


        pet.updateState();
    }


}
