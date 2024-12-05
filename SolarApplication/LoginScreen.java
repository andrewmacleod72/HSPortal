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
    private JTextField usernameField, IDresetField;
    private JPasswordField passwordField;
    private JButton signInButton, forgotButton, clearButton, signUpButton, submitResetButton;
    private JLabel label, label2, enterIDlabel, enterPasswordLabel, errorMessage;
    public LoginScreen(){
        super();
        System.out.println("LOGIN SCREEN CREATED");
        int screenWidth = return_screenSize().width;
        int screenHeight = return_screenSize().height;

        foregroundP = new JPanel();
        foregroundP.setBackground(Color.decode("#686963"));
        foregroundP.setLayout(null);
        foregroundP.setBounds((foregroundP.getX() + screenWidth) / 6, 100, 350, 600);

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
    }

    private void clear_labels(){

        if (label != null) {
            if (!Objects.equals(label.getText(), "")) {
                foregroundP.remove(label);
            }
        }

        if (label2 != null) {
            if (!Objects.equals(label2.getText(), "")) {
                foregroundP.remove(label2);
            }
        }

        foregroundP.revalidate();
        foregroundP.repaint();
    }


    private void add_labels() {
        JLabel label = new JLabel("Sign In");
        label.setBounds(50,100,300,50);
        label.setFont(new Font("Arial", Font.BOLD, 40));
        label.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(label);

        enterIDlabel = new JLabel("Enter User ID");
        enterIDlabel.setForeground(Color.decode("#FFFFFF"));
        enterIDlabel.setBounds(50, 170, 300, 30);
        enterIDlabel.setFont(new Font("Arial", Font.BOLD, 18));
        foregroundP.add(enterIDlabel);


        enterPasswordLabel = new JLabel("Enter Password");
        enterPasswordLabel.setForeground(Color.decode("#FFFFFF"));
        enterPasswordLabel.setBounds(50, 270, 250, 30);
        enterPasswordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        foregroundP.add(enterPasswordLabel);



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
        signInButton.setBounds(50, 390, 250,50);
        signInButton.setFont(new Font("Inter", Font.BOLD, 20));
        signInButton.setOpaque(true);
        signInButton.setBackground(Color.decode("#D85461"));
        signInButton.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(signInButton);

        forgotButton = new JButton("Forgot Password?");
        forgotButton.setBounds(50, 450, 150,50);
        forgotButton.setFont(new Font("Inter", Font.BOLD, 13));
        forgotButton.setOpaque(true);
        forgotButton.setBackground(Color.decode("#D85461"));
        forgotButton.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(forgotButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(220, 450, 75,50);
        clearButton.setFont(new Font("Inter", Font.BOLD, 15));
        clearButton.setOpaque(true);
        clearButton.setBackground(Color.decode("#D6C663"));
        clearButton.setForeground(Color.decode("#000000"));
        foregroundP.add(clearButton);

        JLabel label = new JLabel("-  -  or  -  -");
        label.setBounds(140,490,300,50);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setForeground(Color.decode("#FFFFFF"));
        foregroundP.add(label);

        signUpButton = new JButton("Sign Up");
        signUpButton.setBounds(75, 530, 200,50);
        signUpButton.setFont(new Font("Inter", Font.BOLD, 15));
        signUpButton.setOpaque(true);
        signUpButton.setBackground(Color.decode("#D9D9D9"));
        signUpButton.setForeground(Color.decode("#000000"));
        foregroundP.add(signUpButton);

    }

    public JButton getClearButton() {
        return clearButton;
    }

    public void setClearButton(JButton clearButton) {
        this.clearButton = clearButton;
    }

    public JButton getSignUpButton() {
        return signUpButton;
    }

    public void setSignUpButton(JButton signUpButton) {
        this.signUpButton = signUpButton;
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


    public JFrame getFrame() {
        return frame; // Method to return the JFrame
    }

    public void printInvalidUsername() {
        clear_labels();
        enterIDlabel.setText("Please enter a valid username");
        enterIDlabel.setForeground(Color.RED);
        enterIDlabel.setFont(new Font("Arial", Font.BOLD, 18));

        enterPasswordLabel.setText("Enter your password");
        enterPasswordLabel.setForeground(Color.decode("#FFFFFF"));

        foregroundP.revalidate();
        foregroundP.repaint();

    }

    public void printInvalidPassword() {
        clear_labels();
        enterIDlabel.setText("Enter Used ID");
        enterIDlabel.setForeground(Color.decode("#FFFFFF"));

        enterPasswordLabel.setText("Your password is incorrect");
        enterPasswordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        enterPasswordLabel.setForeground(Color.RED);
        foregroundP.revalidate();
        foregroundP.repaint();

    }

    public void reset_password_screen(){
            JFrame amend_frame = new JFrame("Reset Password");
            int y = 0;
            amend_frame.setSize(320, 400);
            amend_frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
            amend_frame.setVisible(true);
            amend_frame.setResizable(false);

            JPanel curr_panel = new JPanel();
            curr_panel.setLayout(null);
            amend_frame.add(curr_panel);
            curr_panel.setBackground(Color.decode("#686963"));

            JLabel outputLabel = new JLabel("Reset Your Password:");
            outputLabel.setBounds(50, 10, 300, 100);
        outputLabel.setForeground(Color.WHITE);

        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
            curr_panel.add(outputLabel);



        outputLabel = new JLabel("Enter Your ID:");
        outputLabel.setBounds(50, 75, 300, 100);
        outputLabel.setFont(new Font("Inter", Font.PLAIN, 20));
        outputLabel.setForeground(Color.WHITE);
        curr_panel.add(outputLabel);

        IDresetField = new JTextField("");
        IDresetField.setForeground(Color.GRAY);
        curr_panel.add(IDresetField);
        IDresetField.setBounds(10, 150, 280, 40);

        errorMessage = new JLabel("");
        errorMessage.setBounds(50, 160, 300, 100);
        errorMessage.setFont(new Font("Inter", Font.PLAIN, 20));
        errorMessage.setForeground(Color.RED);
        curr_panel.add(errorMessage);

        submitResetButton = new JButton("Reset Password");
        submitResetButton.setBounds(10, 250, 280, 50);
        submitResetButton.setFont(new Font("Inter", Font.PLAIN, 20));
        submitResetButton.setOpaque(true);
        submitResetButton.setBackground(Color.decode("#8AA29E"));
        submitResetButton.setForeground(Color.decode("#ffffff"));
        submitResetButton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        curr_panel.add(submitResetButton);

            JButton closeButton = new JButton("close");
            closeButton.setBounds(10, 310, 280, 50);
            closeButton.setFont(new Font("Inter", Font.PLAIN, 20));
            closeButton.setOpaque(true);
            closeButton.setBackground(Color.decode("#D85461"));
            closeButton.setForeground(Color.decode("#ffffff"));
            closeButton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            curr_panel.add(closeButton);


            closeButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    amend_frame.dispose();
                }
            });
    }
    public void clear_fields() {
        usernameField.setText("");
        passwordField.setText("");
    }

    public void close(){
        frame.dispose();
    }


    public JButton getSubmitResetButton() {
        return submitResetButton;
    }

    public void setSubmitResetButton(JButton submitResetButton) {
        this.submitResetButton = submitResetButton;
    }

    public JTextField getIDresetField() {
        return IDresetField;
    }

    public JLabel getErrorMessage() {
        return errorMessage;
    }

    public void updateErrorMessage(String message) {
        errorMessage.setText(message);    }

    public void setErrorMessage(JLabel errorMessage) {
        this.errorMessage = errorMessage;
    }
}



