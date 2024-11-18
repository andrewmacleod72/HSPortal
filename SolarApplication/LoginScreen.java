import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class LoginScreen extends GUI {
JPanel foregroundP, backgroundP,logoPanel;
    String username, password;
    protected JPanel centralPanel, backgroundPanel;
    private JTextField usernameField;
    private JPasswordField passwordField;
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




        ImageIcon image = new ImageIcon("SolarApplication/images/starlogo.png");
        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(image);
        imageLabel.setBounds(80, 150, 600, 250);

        logoPanel.add(imageLabel);
        logoPanel.revalidate();
        logoPanel.repaint();

        Border topBorder = BorderFactory.createMatteBorder(5, 0, 0, 0, Color.RED); // Only top border
        Border leftBorder = BorderFactory.createMatteBorder(0, 5, 0, 0, Color.GREEN); // Only left border
        Border bottomBorder = BorderFactory.createMatteBorder(0, 0, 5, 0, Color.BLUE); // Only bottom border
        Border compoundBorder = BorderFactory.createCompoundBorder(topBorder, leftBorder);
        compoundBorder = BorderFactory.createCompoundBorder(compoundBorder, bottomBorder);

        foregroundP.setBorder(compoundBorder);


        frame.add(logoPanel);
        frame.add(foregroundP);
        frame.add(backgroundP);
        frame.setLayout(null);
        add_labels();
        add_input_fields();
        add_buttons();

        foregroundP.revalidate();
        foregroundP.repaint();

        JLabel label = new JLabel("");
        label.setBounds(50, 160, 300, 50);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.decode("#D85461"));

        JLabel label2 = new JLabel("");
        label2.setBounds(50, 260, 300, 50);
        label2.setFont(new Font("Arial", Font.BOLD, 18));
        label2.setForeground(Color.decode("#D85461"));



        signInButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    boolean valid = true;
                    //clears the previous label
                    if (!Objects.equals(label.getText(), "")) {
                        foregroundP.remove(label);
                    }

                    if (!Objects.equals(label2.getText(), "")) {
                        foregroundP.remove(label2);
                    }



                     /* REMOVE :
                    if (username.isEmpty() || username.equals("Enter your username")) {

                        label.setText("Enter your username");
                        foregroundP.add(label);
                        valid = false;
                    } else {
                        label.setText("Welcome, " + username);
                        foregroundP.add(label);
                    }

                    password = passwordField.getText();
                    if (password.isEmpty() || password.equals("Enter your password")) {
                        label2.setText("Enter your password");
                        foregroundP.add(label2);
                        valid = false;
                    } else {
                        label2.setText("Password: " + password);
                        foregroundP.add(label2);
                    }

                     */
                    foregroundP.revalidate();
                    foregroundP.repaint();

                    /*
                    if (valid) {

                        /*
                        correctUsername = controller.validate_username(username);
                        correctPassword = controller.validate_password(password);


                        if (!correctUsername) {
                            if (!Objects.equals(label.getText(), "")) {
                                foregroundP.remove(label);
                            }

                            if (!Objects.equals(label2.getText(), "")) {
                                foregroundP.remove(label2);
                            }
                            label.setText("Your username is incorrect");
                            foregroundP.add(label);
                        } else if (!correctPassword) {

                            if (!Objects.equals(label.getText(), "")) {
                                foregroundP.remove(label);
                            }

                            if (!Objects.equals(label2.getText(), "")) {
                                foregroundP.remove(label2);
                            }


                            label.setText("Your password is incorrect");
                            foregroundP.add(label);
                        }

                        if (correctUsername && correctPassword) {
                            controller.handleLogin(username, password);
                            frame.dispose();
                        }




                    }


                }
                */

                }
        });
    }


    private void add_labels() {
        JLabel label = new JLabel("Sign In");
        label.setBounds(50,100,300,50);
        label.setFont(new Font("Arial", Font.BOLD, 40));
        label.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(label);

        /*


        JLabel label2 = new JLabel("Enter Password");
        label2.setBounds(50, 300, 250, 30);
        label2.setFont(new Font("Arial", Font.BOLD, 40));
        label2.setForeground(Color.GRAY);
        foregroundP.add(label2);

         */

    }


    private void add_input_fields() {


        usernameField = new JTextField("Enter your username");
        usernameField.setForeground(Color.GRAY);
        foregroundP.add(usernameField);
        usernameField.setBounds(50, 200, 250, 50);


        usernameField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (usernameField.getText().equals("Enter your username")) {
                    usernameField.setText("");
                    usernameField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (usernameField.getText().isEmpty()) {
                    usernameField.setText("Enter your username");
                    usernameField.setForeground(Color.GRAY);
                }
            }


        });

        String username = usernameField.getText();

        // Check that the field is not empty and does not contain the placeholder
        if (!username.isEmpty() && !username.equals("Enter your username")) {
           //valid
            System.out.println(username);
        } else {

            System.out.println("Username cannot be empty.");
        }

        passwordField = new JPasswordField("");
        passwordField.setBounds(50, 300, 250, 50);
        passwordField.setForeground(Color.GRAY);
        foregroundP.add(passwordField);

        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(passwordField.getText()).equals("")) {
                    passwordField.setText("");
                    passwordField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (String.valueOf(passwordField.getText()).isEmpty()) {
                    passwordField.setText("Enter your password");
                    passwordField.setForeground(Color.GRAY);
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
        forgotButton.setBounds(90, 500, 170,50);
        forgotButton.setFont(new Font("Inter", Font.PLAIN, 15));
        forgotButton.setOpaque(true);
        forgotButton.setBackground(Color.decode("#D85461"));
        forgotButton.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(forgotButton);

    }

    public JButton getLoginButton() {
        return signInButton;
    }

    public JTextField getUsernameField() {
        return usernameField;
    }

    public void setUsernameField(JTextField usernameField) {
        this.usernameField = usernameField;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public void setPasswordField(JPasswordField passwordField) {
        this.passwordField = passwordField;
    }

    public JButton getSignInButton() {
        return signInButton;
    }

    public void setSignInButton(JButton signInButton) {
        this.signInButton = signInButton;
    }

    public JButton getForgotButton() {
        return forgotButton;
    }

    public void setForgotButton(JButton forgotButton) {
        this.forgotButton = forgotButton;
    }

    public void printInvalidUsername() {
        JLabel label = new JLabel("Your username is invalid, please re-enter");
        label.setBounds(50, 160, 300, 50);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.decode("#D85461"));
        foregroundP.add(label);
        foregroundP.revalidate();
        foregroundP.repaint();

    }
}



