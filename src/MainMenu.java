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

        //create labels for the images
        JLabel rectangleLabel = new JLabel(rectangleIcon);
        JLabel welcomeTextLabel = new JLabel(welcomeText);  
        JLabel bluePetLabel = new JLabel(bluePet);  
        JLabel redPetLabel = new JLabel(redPet); 
        JLabel pinkPetLabel = new JLabel(pinkPet); 

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
        bluePetLabel.setBorder(new EmptyBorder(50, 0, 0, 0));
        redPetLabel.setBorder(new EmptyBorder(50, 00, 0, 0));
        pinkPetLabel.setBorder(new EmptyBorder(0, 0, 50, 900));

        //make a seperate top panel for the text and 2 pet icons
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); //make it transperent
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        //add to sperate top panel
        panelForTop.add(bluePetLabel);
        panelForTop.add(welcomeTextLabel);
        panelForTop.add(redPetLabel);

        //add to panel
        mainMenuPanel.add(rectangleLabel, BorderLayout.CENTER);

        //add to the rectangle asset
        rectangleLabel.add(panelForTop, BorderLayout.NORTH);
        rectangleLabel.add(pinkPetLabel, BorderLayout.SOUTH);

        //add panel to frame
        this.add(mainMenuPanel);


        this.setVisible(true);
    }

}
