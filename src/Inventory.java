import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

/**
 * The Inventory class provides a interface to manage the pet's inventory.
 * It allows users to view and modify quantities of food, gifts, medicines, and
 * insulin items.
 * 
 * @author Elvis Thai
 */
public class Inventory extends JFrame {

    // create an instance of the Items class to get items
    private Items items;

    // inventories for different categories of items
    private HashMap<String, Integer> foodInventory;
    private HashMap<String, Integer> giftInventory;
    private HashMap<String, Integer> medInventory;
    private HashMap<String, Integer> insulinInventory;

    // ui components for category selection, item selection, and quantity input
    private JComboBox<String> categoryComboBox;
    private JComboBox<String> itemComboBox;
    private JTextArea inventoryArea;
    private JButton useItemButton;

    /**
     * Constructor to initialize the Inventory window and set up UI components
     */
    public Inventory() {
        items = new Items();

        // initialize the inventories
        foodInventory = new HashMap<>();
        giftInventory = new HashMap<>();
        medInventory = new HashMap<>();
        insulinInventory = new HashMap<>();

        // add random amount of items to inventory
        for (String food : items.getFoods()) {
            foodInventory.put(food, (int) (Math.random() * 5) + 1);
        }

        for (String gift : items.getGifts()) {
            giftInventory.put(gift, (int) (Math.random() * 3) + 1);
        }

        for (String med : items.getMeds()) {
            medInventory.put(med, (int) (Math.random() * 2) + 1);
        }

        for (String insulin : items.getInsulins()) {
            insulinInventory.put(insulin, 2);
        }

        // set up the window
        setTitle("Inventory Management");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout()); // layout setup

        // category Selection
        String[] categories = { "Food", "Gift", "Med", "Insulin" };
        categoryComboBox = new JComboBox<>(categories);
        categoryComboBox.addActionListener(new CategorySelectionListener());

        // item Selection
        itemComboBox = new JComboBox<>();
        updateItemComboBox();

        // Use item button
        useItemButton = new JButton("Use Item");
        useItemButton.addActionListener(new UseItemListener());

        // display inventory
        inventoryArea = new JTextArea(10, 30);
        inventoryArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(inventoryArea);

        // set up the UI panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        panel.add(new JLabel("Category:"));
        panel.add(categoryComboBox);
        panel.add(new JLabel("Item:"));
        panel.add(itemComboBox);
        panel.add(new JLabel("Quantity:"));
        panel.add(useItemButton);

        // add components to the window
        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // update inventory display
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
     * Updates the inventory display area to show the current quantities of each
     * item.
     */
    private void updateInventoryDisplay() {
        StringBuilder inventoryText = new StringBuilder("Current Inventory:\n\n");

        // food inventory
        inventoryText.append("Food:\n");
        for (String food : items.getFoods()) {
            inventoryText.append(food).append(": ").append(foodInventory.getOrDefault(food, 0)).append("\n");
        }

        // gift inventory
        inventoryText.append("\nGifts:\n");
        for (String gift : items.getGifts()) {
            inventoryText.append(gift).append(": ").append(giftInventory.getOrDefault(gift, 0)).append("\n");
        }

        // med inventory
        inventoryText.append("\nMeds:\n");
        for (String med : items.getMeds()) {
            inventoryText.append(med).append(": ").append(medInventory.getOrDefault(med, 0)).append("\n");
        }

        // insulin inventory
        inventoryText.append("\nInsulins:\n");
        for (String insulin : items.getInsulins()) {
            inventoryText.append(insulin).append(": ").append(insulinInventory.getOrDefault(insulin, 0)).append("\n");
        }

        inventoryArea.setText(inventoryText.toString());
    }

    /**
     * Listener for category selection. It updates the item list based on the
     * selected category.
     */
    private class CategorySelectionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            updateItemComboBox();
        }
    }

    /**
     * Listener for using an item. It decreases the quantity of the selected item.
     */
    private class UseItemListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            // get the selected category from the dropdown menu and item
            String category = (String) categoryComboBox.getSelectedItem();
            String item = (String) itemComboBox.getSelectedItem();

            // determine which inventory to use based on the selected category
            HashMap<String, Integer> inventory = switch (category) {
                case "Food" -> foodInventory;
                case "Gift" -> giftInventory;
                case "Med" -> medInventory;
                case "Insulin" -> insulinInventory;
                default -> null;
            };

            // if the inventory exists and the item has at least one quantity left
            if (inventory != null && inventory.getOrDefault(item, 0) > 0) {
                // reduce the item's quantity by 1 and update the UI
                inventory.put(item, inventory.get(item) - 1);
                updateInventoryDisplay();
            } else {
                // if no more of the item show message
                JOptionPane.showMessageDialog(null, "No more " + item + " left!");
            }
        }
    }
}
