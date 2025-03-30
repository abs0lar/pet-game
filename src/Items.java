import java.util.Hashtable;

/**
 * The class to show Items (food and gifts) to give to the pet. 
 * @author Dorty Makaloni
 */
public class Items {
    private final String[] foods = new String[5];
    private final String[] gifts = new String[5];
    private final String[] meds = new String[3];
    private Hashtable<String, Integer> foodsTable;
    private Hashtable<String, Integer> giftsTable;
    private Hashtable<String, Integer> medsTable;  

    /**
     * This constructor initialises and sets up the foods, gifts
     * and their numerical values to the arrays and hashtables
     */
    public Items() {
        foods[0] = "Treat";
        foods[1] = "Nuts";
        foods[2] = "Fruit";
        foods[3] = "Fish";
        foods[4] = "Pet Food";

        gifts[0] = "Brush";
        gifts[1] = "Ball";
        gifts[2] = "Cushion";
        gifts[3] = "Chew Toy";
        gifts[4] = "Plush Toy";

        meds[0] = "Simple Medicine";
        meds[1] = "Average Medicine";
        meds[2] = "Strong Medicine";


        foodsTable = new Hashtable<>();
        giftsTable = new Hashtable<>();
        medsTable = new Hashtable<>();

        // The values are 5, 10, 15, 20 and 25
        for (int i = 0; i < 5; i++) {
            int val = (i + 1) * 5;
            foodsTable.put(foods[i], val);
            giftsTable.put(gifts[i], val);
        }

        medsTable.put(meds[0], 15);
        medsTable.put(meds[1], 30);
        medsTable.put(meds[2], 45);

        

    }

    /**
     * Gets the list of food items to feed the pet
     * @return food - the list of food items
     */
    public String[] getFoods(){
        return foods;
    }

    /**
     * Gets the list of gifts to give to the pet
     * @return gifts - the list of gifts
     */
    public String[] getGifts(){
        return gifts;
    }

    /**
     * Gets the number of points that a specific food
     * item gives to increase fullness
     * @param food
     * @return the number of points the food item gives
     */
    public int getFoodValue(String food) {
        return foodsTable.get(food);
    }

    /**
     * Gets the number of points that a specific gift
     * gives increase happiness
     * @param gift
     * @return the number of points the gift gives
     */
    public int getGiftValue(String gift) {
        return giftsTable.get(gift);
    }    
}
