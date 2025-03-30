import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Gabriel Rovis-Palmer
 * @date March 27, 2025
 * @description This class will implement the main screen for the game
 */

public class gameScreen extends JFrame {
    private String saveFileName;
    private ImageIcon background;

    /**
     * Constructor
     */
    public gameScreen(String saveFileName) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);
        this.setLocationRelativeTo(null);

        this.saveFileName = saveFileName;
        HashMap<String, String> petStats;

        this.background = new ImageIcon(getClass().getResource("/images/bkg.png"));

        switch (saveFileName) {
            case "src/csvFiles/stats1.csv":
                petStats = loadSave.loadGame("src/csvFiles/stats1.csv");
                break;
            case "src/csvFiles/stats2.csv":
                petStats = loadSave.loadGame("src/csvFiles/stats2.csv");
                break;
            default:
                petStats = loadSave.loadGame("src/csvFiles/stats3.csv");
                break;

        }
        int petType = Integer.parseInt(petStats.get("petType"));

        Pet myPet;
        if (petType == 1) {
            myPet = new Pet1(petStats.get("petName"), petStats.get("petImage"),
                    Integer.parseInt(petStats.get("petHealth")), Integer.parseInt(petStats.get("petSleep")),
                    Integer.parseInt(petStats.get("petFullness")), Integer.parseInt(petStats.get("petHappiness")),
                    Integer.parseInt(petStats.get("petSpecialStat")), Integer.parseInt(petStats.get("petType")));
        } else if (petType == 2) {
            myPet = new Pet2(petStats.get("petName"), petStats.get("petImage"),
                    Integer.parseInt(petStats.get("petHealth")), Integer.parseInt(petStats.get("petSleep")),
                    Integer.parseInt(petStats.get("petFullness")), Integer.parseInt(petStats.get("petHappiness")),
                    Integer.parseInt(petStats.get("petSpecialStat")), Integer.parseInt(petStats.get("petType")));
        } else {
            myPet = new Pet3(petStats.get("petName"), petStats.get("petImage"),
                    Integer.parseInt(petStats.get("petHealth")), Integer.parseInt(petStats.get("petSleep")),
                    Integer.parseInt(petStats.get("petFullness")), Integer.parseInt(petStats.get("petHappiness")),
                    Integer.parseInt(petStats.get("petSpecialStat")), Integer.parseInt(petStats.get("petType")));
        }

        myPet.setFullness(Integer.parseInt(petStats.get("petFullness")));
        myPet.setHappiness(Integer.parseInt(petStats.get("petHappiness")));
        myPet.setHealth(Integer.parseInt(petStats.get("petHealth")));
        myPet.setSleep(Integer.parseInt(petStats.get("petSleep")));
        myPet.setName(petStats.get("petName"));
        myPet.setSprite(petStats.get("petImage"));
        myPet.setType(Integer.parseInt(petStats.get("petType")));

        JFrame frame = new JFrame("PixelPals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 900);
        frame.setLayout(new BorderLayout());

        // background
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        mainPanel.setLayout(null);

        ImageIcon petSprite = new ImageIcon(myPet.getSprite());
        Image originalImage = petSprite.getImage();
        Image scaledImage = originalImage.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon newIcon = new ImageIcon(scaledImage);

        JLabel petImage = new JLabel(newIcon);
        petImage.setBounds(20, 30, 200, 200);
        mainPanel.add(petImage);

        // Health Bar
        JLabel healthLabel = new JLabel("Health");
        healthLabel.setFont(new Font("Arial", Font.BOLD, 16));
        healthLabel.setBounds(1000, 20, 200, 60);
        JProgressBar healthBar = new JProgressBar(0, 100);
        healthBar.setValue(myPet.getHealth());
        healthBar.setBounds(880, 70, 300, 60);
        healthBar.setForeground(Color.GREEN);
        healthBar.setBackground(Color.WHITE);

        mainPanel.add(healthLabel);
        mainPanel.add(healthBar);

        // Hunger Bar
        JLabel hungerLabel = new JLabel("Fullness");
        hungerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        hungerLabel.setBounds(1000, 280, 200, 60);
        JProgressBar hungerBar = new JProgressBar(0, 100);
        hungerBar.setValue(myPet.getFullness());
        hungerBar.setBounds(880, 330, 300, 60);
        hungerBar.setForeground(Color.RED);
        hungerBar.setBackground(Color.WHITE);
        mainPanel.add(hungerLabel);
        mainPanel.add(hungerBar);

        // Sleep Bar
        JLabel sleepLabel = new JLabel("Sleep");
        sleepLabel.setFont(new Font("Arial", Font.BOLD, 20));
        sleepLabel.setBounds(1000, 150, 200, 60);
        JProgressBar sleepBar = new JProgressBar(0, 100);
        sleepBar.setValue(myPet.getSleep());
        sleepBar.setBounds(880, 200, 300, 60);
        sleepBar.setForeground(Color.BLUE);
        sleepBar.setBackground(Color.WHITE);
        mainPanel.add(sleepLabel);
        mainPanel.add(sleepBar);

        // Happiness Bar
        JLabel happinessLabel = new JLabel("Happiness");
        happinessLabel.setFont(new Font("Arial", Font.BOLD, 20));
        happinessLabel.setBounds(980, 410, 200, 60);
        JProgressBar happinessBar = new JProgressBar(0, 100);
        happinessBar.setValue(myPet.getHappiness());
        happinessBar.setBounds(880, 460, 300, 60);
        happinessBar.setForeground(Color.YELLOW);
        happinessBar.setBackground(Color.WHITE);
        mainPanel.add(happinessLabel);
        mainPanel.add(happinessBar);

        // Special Bar
        JLabel specialLabel = new JLabel("Special Attribute");
        specialLabel.setFont(new Font("Arial", Font.BOLD, 20));
        specialLabel.setBounds(960, 540, 200, 60);
        JProgressBar specialBar = new JProgressBar(0, 100);
        specialBar.setValue(myPet.getSpecialStat());
        specialBar.setBounds(880, 600, 300, 60);
        specialBar.setForeground(Color.ORANGE);
        specialBar.setBackground(Color.WHITE);
        mainPanel.add(specialLabel);
        mainPanel.add(specialBar);

        // Score and name
        JLabel scoreLabel = new JLabel("Score: 70");
        scoreLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        scoreLabel.setBounds(90, 220, 100, 60);
        mainPanel.add(scoreLabel);

        JLabel petLabel = new JLabel(myPet.getName());
        petLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        petLabel.setBounds(70, 200, 300, 40);
        mainPanel.add(petLabel);

        // buttons
        String[] actions = { "Feed Pet", "Give Gift", "Put Pet to Sleep" };
        int yPos = 400;
        for (String action : actions) {
            JButton button = new JButton(action);
            button.setBounds(30, yPos, 400, 80);
            button.setBackground(Color.GREEN);
            button.setFont(new Font("Arial", Font.BOLD, 20));

            //adding functionality  
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //depending on the action/name of the button it will execute that block of code 
                    if (action.equals("Feed Pet")) {
                        
                        System.out.println("Feeding the pet...");

                    } else if (action.equals("Give Gift")) {
                        
                        System.out.println("Giving a gift...");

                    } else if (action.equals("Put Pet to Sleep")) {
                        
                        System.out.println("Putting the pet to sleep...");
                    }
                }
            });

            mainPanel.add(button);
            yPos += 100;
        }

        JButton returnButton = new JButton("Return to Main Menu");
        returnButton.setBounds(880, 720, 300, 60);
        returnButton.setBackground(Color.GREEN);
        returnButton.setForeground(Color.BLACK);
        returnButton.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(returnButton);

        JButton saveButton = new JButton("Save Game");
        saveButton.setBounds(880, 790, 300, 60);
        saveButton.setBackground(Color.GREEN);
        saveButton.setForeground(Color.BLACK);
        saveButton.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(saveButton);

        //save button
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new SavesScreen(myPet);
            }
        });

        //return button
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MainMenu();
            }
        });

        this.add(mainPanel);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new gameScreen("src/csvFiles/stats1.csv");
    }
}
