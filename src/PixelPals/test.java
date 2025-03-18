import javax.swing.*;


public class test 
{
    public static void main(String[] args) throws Exception 
    {


        //new frame test
        JFrame frame = new JFrame("Simple Button Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(null);

        //create the button (position and szie)
        JButton button = new JButton("Click Me");
        button.setBounds(100, 80, 100, 30); 

        //ddd an action listener
        button.addActionListener(e -> System.out.println("Button Clicked!"));

        //add to frame
        frame.add(button);
        frame.setVisible(true);
    
    }
}
