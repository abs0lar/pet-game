public abstract class Pet {
    //basic pet attributes
    private String name;
    private int health;
    private int sleep;
    private int fullness;
    private int happiness;

    //maximum stats for the pets
    private final int maxHealth;
    private final int maxSleep;
    private final int maxFullness;
    private final int maxHappiness;

    //different states a pet can be in
    private boolean isDead = false;
    private boolean isSleeping = false;
    private boolean isHungry = false;
    private boolean isAngry = false;

    //PetState variable
    PetState state;

    //basic constructor all pets will use
    public Pet(String name, int maxHealth, int maxSleep, int maxFullness, int maxHappiness) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.maxSleep = maxSleep;
        this.maxFullness = maxFullness;
        this.maxHappiness = maxHappiness;

        this.health = maxHealth;
        this.sleep = maxSleep;
        this.fullness = maxFullness;
        this.happiness = maxHappiness;
    }

    //getter methods
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getHappiness() {
        return happiness;
    }

    //setter methods
    public void setName(String name) {
        this.name = name;
    }


    public void setHealth(int health) {
        this.health = health;
    }

    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    public void setState(PetState state) {
        this.state = state;
    }
}
