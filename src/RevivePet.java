/**
 * @author Davit Najaryan
 * @date March 30, 2025
 * @description This class will implment the screen and functionality for when the user slects revive pet form the parental controls menu
 *  
 */

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class RevivePet extends JFrame
{

    //Instance Variables
    private ImageIcon rectangleIcon;
    private ImageIcon backIcon;
    private ImageIcon petRevivedText;

    private JLabel rectangleLabel;
    private JLabel petRevivedLabel;

    private JButton backButton;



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
        this.backIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/backButton.png"));
        this.petRevivedText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/petRevivedText.png"));

        this.petRevivedLabel = new JLabel(this.petRevivedText);
        this.rectangleLabel = new JLabel(this.rectangleIcon);

        this.backButton = new JButton(this.backIcon);

        
            /// --- MAIN PANEL ---

        //make a new panel
        JPanel parentalControlsPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        //set the layout
        parentalControlsPanel.setLayout(myLayout);

            /// --- RECTANGLE LABEL ---

        //set the rectangle to be centred
        this.rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //make a new layout (we well add components to the rectangle label)
        this.rectangleLabel.setLayout(new BorderLayout());

        this.petRevivedLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //add a border to the label so it fits inside the rectangle
        this.petRevivedLabel.setBorder(new EmptyBorder(60, 0, 0, 530));

            /// --- TOP PANEL ---

        //make a seperate top panel for the parental controls text
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); 

        //set the layout
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        panelForTop.add(this.petRevivedLabel);
        
        //add it to the rectangle label
        this.rectangleLabel.add(panelForTop, BorderLayout.NORTH);

           /// --- BUTTONS PANEL ---

        JPanel panelForButtons = new JPanel();
        panelForButtons.setOpaque(false);
        //make a new box layout for the buttons
        BoxLayout centeredButtonLayout = new BoxLayout(panelForButtons, BoxLayout.Y_AXIS);
        panelForButtons.setLayout(centeredButtonLayout);

        this.backButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        //move the panel so it fits within the rectangle
        panelForButtons.setBorder(BorderFactory.createEmptyBorder(50, 100, 0, 0));

        panelForButtons.add(this.backButton);

        //add button panel to rectangle label
        this.rectangleLabel.add(panelForButtons, BorderLayout.CENTER);

                    /// --- BUTTON ACTIONS ---
        
        //back button logic
        backButton.addActionListener(e -> {

            //make a new instance of the parental controls
            new parentalControls();

            //close the parental controls
            dispose();
            System.out.println("switching to parental controls");

        });

        // add all attributes to the main panel
        parentalControlsPanel.add(this.rectangleLabel, BorderLayout.CENTER);

        //add panel to frame
        this.add(parentalControlsPanel);
        this.setVisible(true);

    }

}
