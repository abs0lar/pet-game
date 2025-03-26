import javax.swing.*;
import java.awt.*;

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

        // Create a panel with a custom background drawing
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
        imagePanel.add(tutorialTextLabel, BorderLayout.CENTER);

        //set up the JFrame
        JFrame frame = new JFrame("PixelPal - Tutorial");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 900);
        frame.add(imagePanel);
        frame.setVisible(true);
    }
}
