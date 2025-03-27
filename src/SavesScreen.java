import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Gabriel Rovis-Palmer
 * @date March 27, 2025
 * @description This class will implement the saving function
 */

public class SavesScreen extends JFrame {
    private ImageIcon background;
    private Pet pet;

    /**
     * Constructor
     */
    public SavesScreen(Pet pet) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 900);  
        this.setLocationRelativeTo(null);
        this.pet = pet;
        JFrame frame = new JFrame("PixelPals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 900);
        frame.setLayout(new BorderLayout());

        this.background = new ImageIcon(getClass().getResource("/images/bkg.png"));


        // Background Panel
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        mainPanel.setLayout(null);
        mainPanel.setOpaque(false);

        // Buttons
        JButton save1 = new JButton("Save 1");
        save1.setBounds(450, 250, 300, 60);
        save1.setBackground(Color.GREEN);
        save1.setForeground(Color.BLACK);
        save1.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save1);

        JButton save2 = new JButton("Save 2");
        save2.setBounds(450, 350, 300, 60);
        save2.setBackground(Color.GREEN);
        save2.setForeground(Color.BLACK);
        save2.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save2);

        JButton save3 = new JButton("Save 3");
        save3.setBounds(450, 450, 300, 60);
        save3.setBackground(Color.GREEN);
        save3.setForeground(Color.BLACK);
        save3.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(save3);

        save1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadSave.saveGame(pet, "src/csvFiles/stats1.csv");
                JOptionPane.showMessageDialog(frame, "Progress Saved to Save 1");
                frame.dispose();
                new gameScreen("src/csvFiles/stats1.csv"); 
            }
        });
        

        save2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadSave.saveGame(pet, "src/csvFiles/stats3.csv");
                JOptionPane.showMessageDialog(frame, "Progress Saved to Save 2");
                frame.dispose();
                new gameScreen("src/csvFiles/stats2.csv"); 
            }
        });

        save3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadSave.saveGame(pet, "src/csvFiles/stats3.csv");
                JOptionPane.showMessageDialog(frame, "Progress Saved to Save 3");
                frame.dispose();
                new gameScreen("src/csvFiles/stats3.csv"); 

            }
        });

        this.add(mainPanel);
        this.setLocationRelativeTo(null); 
        this.setVisible(true); 
    }
}

