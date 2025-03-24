/**
 * Pet3 class represents a specific pet, "Ginjirotchi", with defined attributes.
 * This pet needs 6 hours of sleep, requires less food, and has lots of health.
 * 
 * Author: Elvis Thai
 */
public class Pet3 extends Pet {

    /**
     * Constructor to initialize Pet3 with specific attributes.
     * Pet3 has predefined stats for health, sleep, fullness, happiness, and special stat.
     * 
     * @param name The name of the pet.
     * @param imgName The name of the image file to load.
     * @param maxHealth The maximum health the pet can have.
     * @param maxSleep The maximum sleep the pet can have.
     * @param maxFullness The maximum fullness the pet can have.
     * @param maxHappiness The maximum happiness the pet can have.
     * @param maxSpecialStat The maximum special stat the pet can have.
     * @param type The type of pet (1, 2, or 3)
     */
    public Pet3(String name, String imgName, int maxHealth, int maxSleep, int maxFullness, int maxHappiness, int maxSpecialStat, int type) {
        //constructor for pet 3 based on its attributes
        super(name, imgName, 130, 80, 70, 100, 100, 3);  
    }

    /**
     * Pet3-specific behavior for feeding. Since Pet3 requires less food, it has different feeding behavior.
     * Overfeeding will still reduce happiness.
     */
    public void feed() {
        if (getFullness() < getMaxFullness()) {
            setFullness(getFullness() + 10);  // Pet3 requires less food
        } else {
            setHappiness(getHappiness() - 5); // Overfeeding reduces happiness
        }
    }

    /**
     * Pet3-specific behavior for sleeping. Since Pet3 requires 6 hours of sleep, it has a moderate sleep behavior.
     */
    public void sleep() {
        if (getSleep() < getMaxSleep()) {
            setSleep(getSleep() + 20);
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
}
