import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GUI {
    private JLabel outputLabel, memoryLabel;
    private JFrame frame;
    private JPanel mainPanel, leftPanel, topPanel;


    public GUI(){
        frame = new JFrame();
        frame.setLayout(new BorderLayout());

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        frame.setSize(screenWidth, screenHeight - 50);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);


        leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(380, screenHeight - 50));
        leftPanel.setBackground(Color.decode("#8AA29E"));
        frame.add(leftPanel, BorderLayout.WEST);


        topPanel = new JPanel();
        topPanel.setPreferredSize(new Dimension(screenWidth, 58));
        topPanel.setBackground(Color.decode("#8AA29E"));
        frame.add(topPanel, BorderLayout.NORTH);


        mainPanel = new JPanel();
        mainPanel.setBackground(Color.decode("#E3F2FD"));
        frame.add(mainPanel, BorderLayout.CENTER);


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);


        outputLabel = new JLabel("GUI SCREEN");
        outputLabel.setBounds(10,20,150,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        mainPanel.add(outputLabel);

        memoryLabel = new JLabel("Subheader");
        memoryLabel.setBounds(10,40,150,25);
        memoryLabel.setForeground(Color.BLUE);
        mainPanel.add(memoryLabel);


    }
}