import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;


/**
 * @author Davit Najaryan
 * @date March 18, 2025
 * @description This class will implement the parental controls menu
 */

public class parentalControls extends JFrame
{
 
    //Instance variables
    ImageIcon rectangleIcon;

    //Construcor
    public parentalControls()
    {

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        //load the images
        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));


            // --- Main Panel ---

        //make a new panel
        JPanel parentalControlsPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        //set the layout
        parentalControlsPanel.setLayout(myLayout);

        //add panel to frame
        this.add(parentalControlsPanel);




    }

}
