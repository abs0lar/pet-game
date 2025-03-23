import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 * @author Davit Najaryan
 * @date March 18, 2025
 * @description This class will implement the menu for pet selection
 */

public class petSelect extends JFrame 
{
    
    //Instance Variables
    private ImageIcon rectangleIcon;
    private ImageIcon petSelectText;
    private ImageIcon bluePet;
    private ImageIcon redPet;
    private ImageIcon pinkPet;
    private ImageIcon blueAttributesIcon;
    private ImageIcon redAttributesIcon;
    private ImageIcon pinkAttributesIcon;
    private ImageIcon bottomText;

    private JLabel rectangleLabel;
    private JLabel petSelectLabel;
    private JLabel blueAttributesLabel;
    private JLabel redAttributesLabel;
    private JLabel pinkAttributesLabel;
    private JLabel bottomTextLabel;

    private JButton redButton;
    private JButton blueButton;
    private JButton pinkButton;


    /**
     * Constructor
     */
    public petSelect()
    {

        //default setup for the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);
        

            /// --- Load Images ---

        this.rectangleIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/defaultRectangle.png"));
        this.petSelectText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/petSelectText.png"));
        this.bluePet = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/blueGuy.png"));
        this.redPet = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/redGuy.png"));
        this.pinkPet = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/pinkGuy.png"));
        this.blueAttributesIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/blueAttributes.png"));
        this.redAttributesIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/redAttributes.png"));
        this.pinkAttributesIcon = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/pinkAttributes.png"));
        this.bottomText = new ImageIcon(getClass().getResource("/images/balsamiqAssets/petSelectAssets/clickText.png"));

        //make labels
        this.rectangleLabel = new JLabel(rectangleIcon);
        this.petSelectLabel = new JLabel(petSelectText);
        this.blueAttributesLabel = new JLabel(blueAttributesIcon);
        this.redAttributesLabel = new JLabel(redAttributesIcon);
        this.pinkAttributesLabel = new JLabel(pinkAttributesIcon);
        this.bottomTextLabel = new JLabel(bottomText);

        //make buttons
        this.redButton = new JButton(this.redPet);
        this.blueButton = new JButton(this.bluePet);
        this.pinkButton = new JButton(this.pinkPet);


            /// --- MAIN PANEL ---

        //make a new panel
        JPanel petSelectPanel = new JPanel();
        BorderLayout myLayout = new BorderLayout();
        //set the layout
        petSelectPanel.setLayout(myLayout);

            /// --- RECTANGLE LABEL ---

        //set the rectangle to be centred
        this.rectangleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //make a new layout (we well add components to the rectangle label)
        this.rectangleLabel.setLayout(new BorderLayout());

        this.petSelectLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //add a border to the label so it fits inside the rectangle
        this.petSelectLabel.setBorder(new EmptyBorder(60, 0, 0, 0));

            /// --- TOP PANEL ---

        //make a seperate top panel for the parental controls text
        JPanel panelForTop = new JPanel();
        panelForTop.setOpaque(false); 

        //set the layout
        FlowLayout topLayout = new FlowLayout(FlowLayout.CENTER, 20, 0);
        panelForTop.setLayout(topLayout);

        panelForTop.add(this.petSelectLabel);

        //add it to the rectangle label
        this.rectangleLabel.add(panelForTop, BorderLayout.NORTH);




        // add all attributes to the main panel
        petSelectPanel.add(this.rectangleLabel, BorderLayout.CENTER);

        //add panel to frame
        this.add(petSelectPanel);

        this.setVisible(true);

    }

}
