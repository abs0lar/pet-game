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
    private ImageIcon rectangleIcon;
    private ImageIcon pcText;
    private ImageIcon setRestrictionsIcon;
    private ImageIcon viewStatsIcon;
    private ImageIcon resetStatsIcon;
    private ImageIcon revivePetIcon;

    private JLabel pcTextLabel;
    private JLabel rectangleLabel;

    private JButton setRestrictionsButton;
    private JButton viewStatsButton;
    private JButton resetStatsButton;
    private JButton revivePetButton;

    //Construcor
    public parentalControls()
    {

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);

        //load the images
        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        this.pcText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/pcText.png"));
        this.setRestrictionsIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/setRestrictionsButton.png"));
        this.viewStatsIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/viewStatsButton.png"));
        this.resetStatsIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/resetStatsButton.png"));
        this.revivePetIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/parentalControlAssets/revivePetButton.png"));

        this.rectangleLabel = new JLabel(rectangleIcon);
        this.pcTextLabel = new JLabel(pcText);

        this.setRestrictionsButton = new JButton(this.setRestrictionsIcon);
        this.viewStatsButton = new JButton(this.viewStatsIcon);
        this.resetStatsButton = new JButton(this.resetStatsIcon);
        this.revivePetButton = new JButton(this.revivePetIcon);

            // --- MAIN PANEL ---

        //make a new panel
        JPanel parentalControlsPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        //set the layout
        parentalControlsPanel.setLayout(myLayout);


            // --- RECTANGLE LABEL ---

        //set the rectangle to be centred
        this.rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //make a new layout (we well add components to the rectangle label)javac -d bin src/main.java src/MainMenu.java src/parentalControls.java
        this.rectangleLabel.setLayout(new BorderLayout());

        this.pcTextLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //add a border to the label so it fits inside the rectangle
        this.pcTextLabel.setBorder(new EmptyBorder(50, 0, 0, 410));

            // --- TOP PANEL ---

        //make a seperate top panel for the parental controls text
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); 

        //set the layout
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        panelForTop.add(this.pcTextLabel);
        
        //add it to the rectangle label
        this.rectangleLabel.add(panelForTop, BorderLayout.NORTH);



        // add all attributes to the main panel
        parentalControlsPanel.add(this.rectangleLabel, BorderLayout.CENTER);

        //add panel to frame
        this.add(parentalControlsPanel);
        this.setVisible(true);



    }

}
