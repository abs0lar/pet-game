import javax.swing.*;

/**
 * @author Davit Najaryan
 * @date March 18, 2025
 * @description This is the main class from which the game will be launched
 */

public class main {
    
    public static void main(String[] args)
    {

        //display main menu
        SwingUtilities.invokeLater(() -> new MainMenu());
        //SwingUtilities.invokeLater(() -> new statsMenu());

    }

}
