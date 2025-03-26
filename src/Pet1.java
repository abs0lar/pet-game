/**
 * Represents the pet "Achiatchi" from the Spriters-Resource website.
 * Attributes:
 * - Needs 8 hours of sleep
 * - Requires a normal amount of food but has less health
 * - Schizophrenic behavior (can be implemented with special interactions)
 *
 * @author Elvis Thai
 */
public class Pet1 extends Pet {

    /**
     * Creates a new instance of Pet1 with predefined attributes.
     *
     * @param name        The pet's name.
     * @param imgName     The image filename for the pet.
     * @param maxHealth   Maximum health of the pet.
     * @param maxSleep    Maximum sleep value.
     * @param maxFullness Maximum food level.
     * @param maxHappiness Maximum happiness level.
     * @param maxSpecialStat Special stat related to the pet.
     * @param type        Type of pet.
     */
    public Pet1(String name, String imgName, int maxHealth, int maxSleep, int maxFullness, int maxHappiness, int maxSpecialStat, int type) {
        // Create Pet1 based on set attributes
        super(name, imgName, 70, 100, 100, 100, 100, 1);
    }

    /**
     * Feeds the pet, increasing fullness but decreasing happiness if overfed.
     */
    public void feed() {
        if (getFullness() < getMaxFullness()) {
            setFullness(getFullness() + 10);
        } else {
            setHappiness(getHappiness() - 5); 
        }
    }

    /**
     * Puts the pet to sleep, restoring sleep but reducing hunger.
     */
    public void sleep() {
        if (getSleep() < getMaxSleep()) {
            setSleep(getSleep() + 15);
            setFullness(getFullness() - 5); // sleeping makes the pet a bit hungrier
        }
    }

    /**
     * Plays with the pet, increasing happiness but decreasing sleep and fullness.
     */
    public void play() {
        if (getHappiness() < getMaxHappiness()) {
            setHappiness(getHappiness() + 15);
            setSleep(getSleep() - 10);
            setFullness(getFullness() - 10);
        }
    }

    public void giveMed(){
        
    }
}
