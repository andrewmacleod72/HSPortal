import javax.swing.*;
import java.awt.*;

public abstract class UserScreen extends GUI{
    protected JPanel mainPanel, leftPanel, topPanel;


    public UserScreen(){
        super();

        int screenWidth = return_screenSize().width;
        int screenHeight = return_screenSize().height;

        leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(300, screenHeight - 50));
        leftPanel.setBackground(Color.decode("#8AA29E"));
        leftPanel.setLayout(null);
        frame.add(leftPanel, BorderLayout.WEST);


        topPanel = new JPanel();
        topPanel.setPreferredSize(new Dimension(screenWidth, 58));
        topPanel.setBackground(Color.decode("#8AA29E"));
        frame.add(topPanel, BorderLayout.NORTH);


        mainPanel = new JPanel();
        mainPanel.setBackground(Color.decode("#E3F2FD"));
        mainPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        mainPanel.setLayout(null);

        frame.add(mainPanel, BorderLayout.CENTER);



        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        add_profile_image();
        add_labels();
    }

    protected void add_profile_image() {
        ImageIcon image = new ImageIcon("SolarApplication/images/profile.png");
        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(image);

        imageLabel.setOpaque(true);
        imageLabel.setBackground(Color.GRAY);


        if (image.getIconWidth() == -1) {
            imageLabel.setText("Image not found");
            imageLabel.setHorizontalAlignment(JLabel.CENTER);
            imageLabel.setVerticalAlignment(JLabel.CENTER);
        }


        imageLabel.setBounds(25, 1, 250, 250);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        leftPanel.add(imageLabel);
        leftPanel.revalidate();
        leftPanel.repaint();
    }


    protected void add_labels(){



        outputLabel = new JLabel("USER SCREEN");
        outputLabel.setBounds(10,20,150,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        mainPanel.add(outputLabel);

        memoryLabel = new JLabel("development test only");
        memoryLabel.setBounds(10,40,150,25);
        memoryLabel.setForeground(Color.BLUE);
        mainPanel.add(memoryLabel);
    }



}
