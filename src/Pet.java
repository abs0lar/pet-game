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

    public int getFullness(){
        return fullness;
    }

    public int getSleep(){
        return sleep;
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

    public void setFullness(int fullness) {
        this.fullness = fullness;
    }
    
    public void setSleep(int sleep) {
        this.sleep = sleep;
    }    

    //method that will check stats and update state if needed 
    public void updateState() {
        isHungry = fullness < (maxFullness / 4);
        isSleeping = sleep < (maxSleep / 4);
        isAngry = happiness < (maxHappiness / 4);
        isDead = health <= 0 || fullness == 0 || sleep == 0;
    }
}
