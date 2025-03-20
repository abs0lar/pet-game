import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class statsMenu {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(statsMenu::statsMenuGUI);
    }
    private static void statsMenuGUI() {
        Pet myPet = new Pet1("Fido", 100, 100, 100, 100);
        JFrame frame = new JFrame("PixelPals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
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
        JLabel petImage = new JLabel(new ImageIcon("pet.png"));
        petImage.setBounds(30, 20, 160, 160);
        mainPanel.add(petImage);

        //Health Bar
        JLabel healthLabel = new JLabel("Health");
        healthLabel.setFont(new Font("Arial", Font.BOLD, 20));
        healthLabel.setBounds(1000, 20, 200, 60);
        JProgressBar healthBar = new JProgressBar(0, 100);
        healthBar.setValue(Integer.parseInt(petStats.get("petHealth")));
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
        hungerBar.setValue(Integer.parseInt(petStats.get("petFullness")));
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
        sleepBar.setValue(Integer.parseInt(petStats.get("petSleep")));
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
        happinessBar.setValue(Integer.parseInt(petStats.get("petHappiness")));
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
        specialBar.setValue(Integer.parseInt(petStats.get("petSpecialStat")));
        specialBar.setBounds(880, 600, 300, 60);
        specialBar.setForeground(Color.ORANGE);
        specialBar.setBackground(Color.WHITE);
        mainPanel.add(specialLabel);
        mainPanel.add(specialBar);

        //Score and name
        JLabel scoreLabel = new JLabel("Score: 70");
        scoreLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        scoreLabel.setBounds(30, 220, 100, 40);
        mainPanel.add(scoreLabel);

        JLabel petLabel = new JLabel(myPet.getName());
        petLabel.setFont(new Font("Comic Sanns MS", Font.BOLD, 24));
        petLabel.setBounds(30, 200, 100, 20);
        mainPanel.add(petLabel);

        //buttons
        String[] actions = {"Main Menu", "Return to Game"};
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
    }
}
