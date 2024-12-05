import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignupScreen {
    private JFrame frame;
    private JTextField schoolNameField;
    private JTextField addressField;
    private JTextField phoneField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    // declare buttons
    private JButton signUpButton;
    private JButton cancelButton;

    public SignupScreen() {
        frame = new JFrame("Sign Up");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new GridLayout(7, 2));

        // Create input fields
        frame.add(new JLabel("School Name:"));
        schoolNameField = new JTextField();
        frame.add(schoolNameField);

        frame.add(new JLabel("Address:"));
        addressField = new JTextField();
        frame.add(addressField);

        frame.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        frame.add(phoneField);

        frame.add(new JLabel("Email:"));
        emailField = new JTextField();
        frame.add(emailField);

        frame.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        frame.add(passwordField);

        frame.add(new JLabel("Confirm Password:"));
        confirmPasswordField = new JPasswordField();
        frame.add(confirmPasswordField);

        // Initialize buttons
        signUpButton = new JButton("Sign Up");
        cancelButton = new JButton("Cancel");

        // Add buttons to the frame
        frame.add(signUpButton);
        frame.add(cancelButton);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public String getSchoolName() {
        return schoolNameField.getText();
    }

    public String getAddress() {
        return addressField.getText();
    }

    public String getPhone() {
        return phoneField.getText();
    }

    public String getEmail() {
        return emailField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public String getConfirmPassword() {
        return new String(confirmPasswordField.getPassword());
    }

    public JButton getSignUpButton() {
        return signUpButton;
    }

    public JButton getCancelButton() {
        return cancelButton;
    }

    public void close() {
        frame.dispose();
    }
}