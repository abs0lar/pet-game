import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

/**
 * The Inventory class provides a interface to manage the pet's inventory.
 * It allows users to view and modify quantities of food, gifts, medicines, and insulin items.
 * @author Elvis Thai
 */
public class Inventory extends JFrame {

    //create an instance of the Items class to get items
    private Items items;
    
    //inventories for different categories of items
    private HashMap<String, Integer> foodInventory;
    private HashMap<String, Integer> giftInventory;
    private HashMap<String, Integer> medInventory;
    private HashMap<String, Integer> insulinInventory;

    //ui components for category selection, item selection, and quantity input
    private JComboBox<String> categoryComboBox;
    private JComboBox<String> itemComboBox;
    private JTextField quantityField;
    private JTextArea inventoryArea;

    /**
     * Constructor to initialize the Inventory window and set up UI components
     */
    public Inventory(){
        items = new Items();

        //initialize the inventories
        foodInventory = new HashMap<>();
        giftInventory = new HashMap<>();
        medInventory = new HashMap<>();
        insulinInventory = new HashMap<>();

        //set up the window
        setTitle("Inventory Management");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
        setLayout(new BorderLayout()); //layout setup

        //category Selection
        String[] categories = {"Food", "Gift", "Med", "Insulin"};
        categoryComboBox = new JComboBox<>(categories);
        categoryComboBox.addActionListener(new CategorySelectionListener());

        //item Selection
        itemComboBox = new JComboBox<>();
        updateItemComboBox();

        //quantity Input
        quantityField = new JTextField("1");

        //display inventory
        inventoryArea = new JTextArea(10, 30);
        inventoryArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(inventoryArea);

        //set up the UI panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2));
        panel.add(new JLabel("Category:"));
        panel.add(categoryComboBox);
        panel.add(new JLabel("Item:"));
        panel.add(itemComboBox);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        //add components to the window
        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        //update inventory display
        updateInventoryDisplay();
    }

    /**
     * Updates the item combo box based on the selected category.
     * When the category changes, it updates the items list in the combo box.
     */
    private void updateItemComboBox() {
        String category = (String) categoryComboBox.getSelectedItem();
        itemComboBox.removeAllItems();

        switch (category) {
            case "Food":
                for (String food : items.getFoods()) {
                    itemComboBox.addItem(food);
                }
                break;
            case "Gift":
                for (String gift : items.getGifts()) {
                    itemComboBox.addItem(gift);
                }
                break;
            case "Med":
                for (String med : items.getMeds()) {
                    itemComboBox.addItem(med);
                }
                break;
            case "Insulin":
                for (String insulin : items.getInsulins()) {
                    itemComboBox.addItem(insulin);
                }
                break;
        }
    }

    /**
     * Updates the inventory display area to show the current quantities of each item.
     */
    private void updateInventoryDisplay() {
        StringBuilder inventoryText = new StringBuilder("Current Inventory:\n\n");

        // Display food inventory
        inventoryText.append("Food:\n");
        for (String food : items.getFoods()) {
            inventoryText.append(food).append(": ").append(foodInventory.getOrDefault(food, 0)).append("\n");
        }

        // Display gift inventory
        inventoryText.append("\nGifts:\n");
        for (String gift : items.getGifts()) {
            inventoryText.append(gift).append(": ").append(giftInventory.getOrDefault(gift, 0)).append("\n");
        }

        // Display med inventory
        inventoryText.append("\nMeds:\n");
        for (String med : items.getMeds()) {
            inventoryText.append(med).append(": ").append(medInventory.getOrDefault(med, 0)).append("\n");
        }

        // Display insulin inventory
        inventoryText.append("\nInsulins:\n");
        for (String insulin : items.getInsulins()) {
            inventoryText.append(insulin).append(": ").append(insulinInventory.getOrDefault(insulin, 0)).append("\n");
        }

        inventoryArea.setText(inventoryText.toString());
    }

    /**
     * Listener for category selection. It updates the item list based on the selected category.
     */
    private class CategorySelectionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateItemComboBox();
        }
    }
}
