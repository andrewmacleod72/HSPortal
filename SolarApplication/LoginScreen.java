import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.File;
import java.io.IOException;

public class LoginScreen extends GUI {
JPanel foregroundP, backgroundP,logoPanel;
    protected JPanel centralPanel, backgroundPanel;
    private JTextField usernameField, passwordField;
    private JButton signInButton, forgotButton;
    public LoginScreen(){
        super();
        System.out.println("LOGIN SCREEN CREATED");
        int screenWidth = return_screenSize().width;
        int screenHeight = return_screenSize().height;

        foregroundP = new JPanel();
        foregroundP.setBackground(Color.decode("#686963"));
        foregroundP.setLayout(null);
        foregroundP.setBounds((foregroundP.getX() + screenWidth) / 6, 100, 400, 600);

        backgroundP = new JPanel();
        backgroundP.setBackground(Color.BLACK);
        backgroundP.setLayout(null);
        backgroundP.setBounds(1, 1, screenWidth, screenHeight);

        logoPanel = new JPanel();
        logoPanel.setBackground(Color.decode("#8AA29E"));
        logoPanel.setLayout(null);
        logoPanel.setBounds(600, 100, 700, 600);


        /*
        ImageIcon image = new ImageIcon("SolarApplication/images/STARLOGO-nobackground.png");
        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(image);
        imageLabel.setBounds(150, 110, 200, 100);
        logoPanel.add(imageLabel);

         */




        frame.add(logoPanel);
        frame.add(foregroundP);
        frame.add(backgroundP);
        frame.setLayout(null);
        add_labels();
        add_input_fields();
        add_buttons();

        foregroundP.revalidate();
        foregroundP.repaint();

    }


    private void add_labels() {
        JLabel label = new JLabel("Sign In");
        label.setBounds(50,100,300,50);
        label.setFont(new Font("Arial", Font.BOLD, 40));
        label.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(label);
    }


    private void add_input_fields() {


        usernameField = new JTextField("Enter your username");
        usernameField.setForeground(Color.GRAY); //Placeholder colour
        foregroundP.add(usernameField);
        usernameField.setBounds(50, 200, 250, 30);


        usernameField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (usernameField.getText().equals("Enter your username")) {
                    usernameField.setText("");
                    usernameField.setForeground(Color.BLACK); // Set text color to black when user starts typing
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (usernameField.getText().isEmpty()) {
                    usernameField.setText("Enter your username");
                    usernameField.setForeground(Color.GRAY); // Set text color to gray when placeholder is shown
                }
            }
        });

        passwordField = new JPasswordField("");
        passwordField.setBounds(50, 300, 250, 30); // Position and size of the input box
        passwordField.setForeground(Color.GRAY); // Set the text color of the placeholder
        foregroundP.add(passwordField);

        // Add focus listener to handle placeholder text for password field
        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(passwordField.getText()).equals("")) {
                    passwordField.setText("");
                    passwordField.setForeground(Color.BLACK); // Set text color to black when user starts typing
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (String.valueOf(passwordField.getText()).isEmpty()) {
                    passwordField.setText("Enter your password");
                    passwordField.setForeground(Color.GRAY); // Set text color to gray when placeholder is shown
                }
            }
        });


    }

    private void add_buttons(){
        signInButton = new JButton("Start Learning!");
        signInButton.setBounds(50, 400, 250,50);
        signInButton.setFont(new Font("Inter", Font.PLAIN, 20));
        signInButton.setOpaque(true);
        signInButton.setBackground(Color.decode("#D85461"));
        signInButton.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(signInButton);

        forgotButton = new JButton("Forgot Password?");
        forgotButton.setBounds(100, 500, 150,50);
        forgotButton.setFont(new Font("Inter", Font.PLAIN, 15));
        forgotButton.setOpaque(true);
        forgotButton.setBackground(Color.decode("#D85461"));
        forgotButton.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(forgotButton);

    }
    }