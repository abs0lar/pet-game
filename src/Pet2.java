/**
 * Pet2 class represents a specific pet, "Anotchi", with defined attributes.
 * This pet needs 4 hours of sleep, requires lots of food, has normal health, and is diabetic.
 * 
 * Author: Elvis Thai
 */
public class Pet2 extends Pet {

    /**
     * Constructor to initialize Pet2 with specific attributes.
     * Pet2 has predefined stats for health, sleep, fullness, happiness, and special stat.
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
    public Pet2(String name, String imgName, int maxHealth, int maxSleep, int maxFullness, int maxHappiness, int maxSpecialStat, int type) {
        // Create Pet2 based on set attributes
        super(name, imgName, 100, 50, 130, 100, 100, 2);
    }

    /**
     * Pet2-specific behavior for feeding. Since Pet2 requires lots of food, overfeeding will cause a decrease in happiness.
     */
    public void feed() {
        if (getFullness() < getMaxFullness()) {
            setFullness(getFullness() + 15);  // Pet2 needs lots of food
        } else {
            setHappiness(getHappiness() - 5); // Overfeeding reduces happiness
        }
    }

    /**
     * Pet2-specific behavior for sleeping. Since Pet2 only needs 4 hours of sleep, it has different sleep behavior.
     */
    public void sleep() {
        if (getSleep() < getMaxSleep()) {
            setSleep(getSleep() + 25);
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
