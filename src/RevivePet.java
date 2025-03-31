/**
 * @author Davit Najaryan
 * @date March 30, 2025
 * @description This class will implment the screen and functionality for when the user slects revive pet form the parental controls menu
 *  
 */

import java.awt.*;
import javax.swing.*;

public class RevivePet extends JFrame
{

    //Instance Variables
    private ImageIcon rectangleIcon;



    /**
     * Constructor that will build and display the gui for when the pet revive button is pressed
     */
    public RevivePet()
    {

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);

            /// --- Load Images ---
                    
        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));

        
            /// --- MAIN PANEL ---

        //make a new panel
        JPanel parentalControlsPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        //set the layout
        parentalControlsPanel.setLayout(myLayout);


    }

}
