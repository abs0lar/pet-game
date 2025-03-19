import javax.swing.*;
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

        //load the rectangle icon which will hold the main menu
        ImageIcon rectangleIcon = new ImageIcon(getClass().getResource("src/images/balsamiqAssets/defaultRectangle.png"));
        JLabel rectangleLabel = new JLabel(rectangleIcon);

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //set window size
        this.setSize(1088, 766);  
        this.setLocationRelativeTo(null);

        //make a new panel
        JPanel mainMenuPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        
        //set the layout
        mainMenuPanel.setLayout(myLayout);

        //set the rectangle to be centred
        rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //add to panel
        mainMenuPanel.add(rectangleLabel, BorderLayout.CENTER);

        //add panel to frame
        this.add(mainMenuPanel);


        this.setVisible(true);
    }

}
