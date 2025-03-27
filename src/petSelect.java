import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Davit Najaryan
 * @author Gabriel Rovis-Palmer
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

    private Pet redPetDefault;
    private Pet bluePetDefault;
    private Pet pinkPetDefault;


    /**
     * Constructor
     */
    public petSelect()
    {
        redPetDefault = new Pet1("Sung Jinwoo", "images/petIcons/pet1/normal_Red.png", 100, 100, 100, 100, 100, 1);
        bluePetDefault = new Pet2("Sung Jinwoo", "images/petIcons/pet2/normal_Blue.png", 100, 100, 100, 100, 100, 2);
        pinkPetDefault = new Pet3("Sung Jinwoo", "images/petIcons/pet3/normal_Pink.png", 100, 100, 100, 100, 100, 3);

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

        ImageIcon petIcon1 = this.redPet;
        Image petImage1 = petIcon1.getImage();
        Image scaledImage = petImage1.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon newIcon = new ImageIcon(scaledImage);
        JLabel petImage = new JLabel(newIcon);
        petImage.setBounds(100, 300, 250, 250);
        petSelectPanel.add(petImage);

        JLabel petImageLabel1 = new JLabel(new ImageIcon(petImage1));
        petImageLabel1.setBounds(100, 300, 250, 250);
        petImageLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent e) {

            String petName = JOptionPane.showInputDialog(this, "Enter a name for your new pet:");
            if (petName == null || petName.trim().isEmpty()) {
                petName = "Sung Jinwoo";
            }
            redPetDefault.setName(petName);

            if (isCSVEmpty("src/csvFiles/stats1.csv")){
                loadSave.saveGame(redPetDefault, "src/csvFiles/stats1.csv");
                new gameScreen("src/csvFiles/stats1.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && isCSVEmpty("src/csvFiles/stats2.csv")){
                loadSave.saveGame(redPetDefault, "src/csvFiles/stats2.csv");
                new gameScreen("src/csvFiles/stats2.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && !isCSVEmpty("src/csvFiles/stats2.csv") && isCSVEmpty("src/csvFiles/stats3.csv")){
                loadSave.saveGame(redPetDefault, "src/csvFiles/stats3.csv");
                new gameScreen("src/csvFiles/stats3.csv");
                dispose();
            } else{
                JOptionPane.showMessageDialog(petSelectPanel, "All save files are currently used, either delete one or load an existing game.");
            }
        }
        });
        petSelectPanel.add(petImageLabel1);


        ImageIcon petIcon2 = this.bluePet;
        Image petImage2 = petIcon2.getImage();
        Image scaledImage2 = petImage2.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon newIcon2 = new ImageIcon(scaledImage2);
        JLabel petImag = new JLabel(newIcon2);
        petImag.setBounds(450, 300, 250, 250);
        petSelectPanel.add(petImag);

        JLabel petImageLabel2 = new JLabel(new ImageIcon(petImage2));
        petImageLabel2.setBounds(450, 300, 250, 250);
        petImageLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent e) {

            String petName = JOptionPane.showInputDialog(this, "Enter a name for your new pet:");
            if (petName == null || petName.trim().isEmpty()) {
                petName = "Sung Jinwoo";
            }
            bluePetDefault.setName(petName);

            if (isCSVEmpty("src/csvFiles/stats1.csv")){
                loadSave.saveGame(bluePetDefault, "src/csvFiles/stats1.csv");
                new gameScreen("src/csvFiles/stats1.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && isCSVEmpty("src/csvFiles/stats2.csv")){
                loadSave.saveGame(bluePetDefault, "src/csvFiles/stats2.csv");
                new gameScreen("src/csvFiles/stats2.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && !isCSVEmpty("src/csvFiles/stats2.csv") && isCSVEmpty("src/csvFiles/stats3.csv")){
                loadSave.saveGame(bluePetDefault, "src/csvFiles/stats3.csv");
                new gameScreen("src/csvFiles/stats3.csv");
                dispose();
            } else{
                JOptionPane.showMessageDialog(petSelectPanel, "All save files are currently used, either delete one or load an existing game.");
            }
        }
        });
        petSelectPanel.add(petImageLabel2);

        ImageIcon petIcon3 = this.pinkPet;
        Image petImage3 = petIcon3.getImage();
        Image scaledImage3 = petImage3.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon newIcon3 = new ImageIcon(scaledImage3);
        JLabel petIma = new JLabel(newIcon3);
        petIma.setBounds(800, 300, 250, 250);
        petSelectPanel.add(petIma);

        JLabel petImageLabel3 = new JLabel(new ImageIcon(petImage3));
        petImageLabel3.setBounds(800, 300, 250, 250);
        petImageLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent e) {

            String petName = JOptionPane.showInputDialog(this, "Enter a name for your new pet:");
            if (petName == null || petName.trim().isEmpty()) {
                petName = "Sung Jinwoo";
            }
            pinkPetDefault.setName(petName);

            if (isCSVEmpty("src/csvFiles/stats1.csv")){
                loadSave.saveGame(pinkPetDefault, "src/csvFiles/stats1.csv");
                new gameScreen("src/csvFiles/stats1.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && isCSVEmpty("src/csvFiles/stats2.csv")){
                loadSave.saveGame(pinkPetDefault, "src/csvFiles/stats2.csv");
                new gameScreen("src/csvFiles/stats2.csv");
                dispose();
            } else if (!isCSVEmpty("src/csvFiles/stats1.csv") && !isCSVEmpty("src/csvFiles/stats2.csv") && isCSVEmpty("src/csvFiles/stats3.csv")){
                loadSave.saveGame(pinkPetDefault, "src/csvFiles/stats3.csv");
                new gameScreen("src/csvFiles/stats3.csv");
                dispose();
            } else{
                JOptionPane.showMessageDialog(petSelectPanel, "All save files are currently used, either delete one or load an existing game.");
            }
        }
        });
        petSelectPanel.add(petImageLabel3);

        JButton returnButton = new JButton("Return to Main Menu");
        returnButton.setBounds(750, 720, 300, 60);
        returnButton.setBackground(Color.GREEN);
        returnButton.setForeground(Color.BLACK);
        returnButton.setFont(new Font("Arial", Font.BOLD, 18));
        petSelectPanel.add(returnButton);
        
    
        JButton deleteButton = new JButton("Delete a Saved Game");
        deleteButton.setBounds(750, 600, 300, 60);
        deleteButton.setBackground(Color.GREEN);
        deleteButton.setForeground(Color.BLACK);
        deleteButton.setFont(new Font("Arial", Font.BOLD, 18));
        petSelectPanel.add(deleteButton);
    
    
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String saveDeleteChoice = JOptionPane.showInputDialog(this, "Which save to delete 1,2, or 3:");
                try {
                    int choice = Integer.parseInt(saveDeleteChoice);
        
                    if (choice == 1 || choice == 2 || choice == 3) {
                        clearCSVFile("src/csvFiles/stats" + choice + ".csv");
                    } else {
                        JOptionPane.showMessageDialog(petSelectPanel, "Please enter 1, 2, or 3.");
                    }
                } catch (NumberFormatException ex) {
                }
            }
        });
        
        
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MainMenu(); 
            }
        });

        // add all attributes to the main panel
        petSelectPanel.add(this.rectangleLabel, BorderLayout.CENTER);
    

        //add panel to frame
        this.add(petSelectPanel);

        this.setVisible(true);

    }
    public boolean isCSVEmpty(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            return br.readLine() == null;
        } catch (IOException exception) {
            return true;
        }
    }
    public static void clearCSVFile(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(""); 
        } catch (IOException e) {
        }
    }
    public static void main(String[] args){
        new petSelect();
    }

}
