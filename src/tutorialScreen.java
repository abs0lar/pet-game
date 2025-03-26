import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The TutorialScreen class creates a tutorial screen for the PixelPal game.
 * It displays a background image along with a tutorial text image.
 * 
 * Author: Elvis Thai
 */
public class tutorialScreen {

    /**
     * Constructs the tutorial screen, setting up the JFrame and adding the tutorial content.
     */
    public tutorialScreen() {
        //load the background image and tutorial text image
        ImageIcon backgroundImage = new ImageIcon(getClass().getResource("/images/bkg.png"));
        ImageIcon tutorialText = new ImageIcon(getClass().getResource("/images/tutorialText.png"));

        //create JLabel to hold the tutorial text image
        JLabel tutorialTextLabel = new JLabel(tutorialText);
        tutorialTextLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //create a panel with a custom background drawing
        JPanel imagePanel = new JPanel() {
            /**
             * @param g the Graphics object used to draw the background image
             */
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        //set the layout and add the tutorial text image
        imagePanel.setLayout(new BorderLayout());
        imagePanel.add(Box.createVerticalStrut(10), BorderLayout.NORTH);
        imagePanel.add(tutorialTextLabel, BorderLayout.CENTER);

        //create a "Back to Main Menu" button
        JButton backButton = new JButton("Back to Main Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 18));
        backButton.setFocusPainted(false);
        backButton.setPreferredSize(new Dimension(200, 50));

        // Add an action listener for the button
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(imagePanel);
                topFrame.dispose(); // Close the tutorial window
                
                // Open the main menu screen
                new MainMenu(); // Replace with your actual main menu class
            }
        });
        

        //create a panel to hold the button and align it to the bottom right
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false); // Transparent background
        buttonPanel.add(backButton);

        //add the button panel to the bottom of the image panel
        imagePanel.add(buttonPanel, BorderLayout.SOUTH);

        //set up the JFrame
        JFrame frame = new JFrame("PixelPal - Tutorial");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 900);
        frame.add(imagePanel);
        frame.setVisible(true);
    }
}
