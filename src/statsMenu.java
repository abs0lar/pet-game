import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class gameScreen {

    public gameScreen() {
        HashMap<String,String> petStats = loadSave.loadGame("stats.csv");

        Pet myPet = new Pet1(petStats.get("petName"), Integer.parseInt(petStats.get("petHealth")), Integer.parseInt(petStats.get("petSleep")), Integer.parseInt(petStats.get("petFullness")), Integer.parseInt(petStats.get("petHappiness")), Integer.parseInt(petStats.get("petSpecialStat")));
        myPet.setFullness(Integer.parseInt(petStats.get("petFullness")));
        myPet.setHappiness(Integer.parseInt(petStats.get("petHappiness")));
        myPet.setHealth(Integer.parseInt(petStats.get("petHealth")));
        myPet.setSleep(Integer.parseInt(petStats.get("petSleep")));
        myPet.setName(petStats.get("petName"));

        JFrame frame = new JFrame("PixelPals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 900);
        frame.setLayout(new BorderLayout());
        
        //background
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon background = new ImageIcon("bkg.png");
                g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
            };
    
        mainPanel.setLayout(null);
        ImageIcon originalIcon = new ImageIcon("normal_Red.png");
        Image originalImage = originalIcon.getImage();
        Image scaledImage = originalImage.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon newIcon = new ImageIcon(scaledImage);
        
        JLabel petImage = new JLabel(newIcon);
        petImage.setBounds(30, 20, 200, 200);
        mainPanel.add(petImage);
        
        //Health Bar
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

        //Hunger Bar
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

        //Sleep Bar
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

        //Happiness Bar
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

        //Special Bar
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

        //Score and name
        JLabel scoreLabel = new JLabel("Score: 70");
        scoreLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        scoreLabel.setBounds(90, 220, 100, 60);
        mainPanel.add(scoreLabel);

        JLabel petLabel = new JLabel(myPet.getName());
        petLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        petLabel.setBounds(70, 200, 300, 40);
        mainPanel.add(petLabel);

        //buttons
        String[] actions = {"Feed Pet", "Give Gift", "Put Pet to Sleep"};
        int yPos = 400;
        for (String action : actions) {
            JButton button = new JButton(action);
            button.setBounds(30, yPos, 400, 80);
            button.setBackground(Color.GREEN);
            button.setFont(new Font("Arial", Font.BOLD, 20)); 
            mainPanel.add(button);
            yPos += 100;
        }
        frame.add(mainPanel);
        frame.setVisible(true);
    

    JButton returnButton = new JButton("Return to Main Menu");
    returnButton.setBounds(880, 750, 300, 60);
    returnButton.setBackground(Color.GREEN);
    returnButton.setForeground(Color.BLACK);
    returnButton.setFont(new Font("Arial", Font.BOLD, 18));
    mainPanel.add(returnButton);
    }

    public static void main(String[] args) {
        new gameScreen();
    }
    
}

