import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;

/**
 * @author Davit Najaryan
 * @date March 18, 2025
 * @description This class will implement the main menu functionality; it uses java swing to create GUI
 */

public class MainMenu extends JFrame
{
    
    //constructor
    public MainMenu()
    {

        //set window title
        super("Main Menu - PixelPal");

        //load the images and convert to labels
        ImageIcon rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        ImageIcon welcomeText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/welcomeText.png"));
        ImageIcon bluePet = new ImageIcon(getClass().getResource("/images/petIcons/mainMenuPetAssets/bluePet.png"));
        ImageIcon redPet = new ImageIcon(getClass().getResource("/images/petIcons/mainMenuPetAssets/redPet.png"));
        ImageIcon pinkPet = new ImageIcon(getClass().getResource("/images/petIcons/mainMenuPetAssets/pinkPet.png"));

        JLabel rectangleLabel = new JLabel(rectangleIcon);
        JLabel welcomeTextLabel = new JLabel(welcomeText);  

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //set window size
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);

        //make a new panel
        JPanel mainMenuPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        
        //set the layout
        mainMenuPanel.setLayout(myLayout);

        //set the rectangle to be centred
        rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        //make a new layout so we can add components on it
        rectangleLabel.setLayout(new BorderLayout());

        welcomeTextLabel.setHorizontalAlignment(SwingConstants.CENTER);
        //add a border to the label so it fits inside the rectangle
        welcomeTextLabel.setBorder(new EmptyBorder(50, 0, 0, 0));

        //add to panel
        mainMenuPanel.add(rectangleLabel, BorderLayout.CENTER);

        //add to the rectangle asset
        rectangleLabel.add(welcomeTextLabel, BorderLayout.NORTH);

        //add panel to frame
        this.add(mainMenuPanel);


        this.setVisible(true);
    }

}
