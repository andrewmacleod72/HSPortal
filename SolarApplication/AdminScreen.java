import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

public class AdminScreen extends UserScreen {
    private JLabel schoolNameLabel;
    private int currentScreen;

    private JButton viewApprovedSchools, viewPendingSchools;
    private JButton resetAllPasswords, viewDetailsCurrPend;

    private Admin admin;

    public AdminScreen(Admin admin) {
        super(admin);
        this.admin = admin;
        currentScreen = 0;
        add_left_labels();
        add_buttons();
        setToOverview();
        colourSelectedScreenButton();
        frame.setVisible(true); // Ensure the frame is visible
    }

    protected void add_left_labels() {
        JLabel outputLabel = new JLabel("Admin Dashboard");
        outputLabel.setBounds(20, 80, 300, 25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        outputLabel.setForeground(Color.white);
        leftPanel.add(outputLabel);
    }

    protected void add_buttons() {
        viewApprovedSchools = createButton("View Approved Schools", 150);
        viewPendingSchools = createButton("View Pending Schools", 225);
        resetAllPasswords = createButton("Reset All Passwords", 300);
        viewDetailsCurrPend = createButton("See Details", 375);

        // Add action listeners to buttons
        viewApprovedSchools.addActionListener(e -> setToApprovedSchools());
        viewPendingSchools.addActionListener(e -> setToPendingSchools());
        resetAllPasswords.addActionListener(e -> resetAllPasswords());
        viewDetailsCurrPend.addActionListener(e -> viewDetailsCurrPend());
    }

    private JButton createButton(String text, int yPosition) {
        JButton button = new JButton(text);
        button.setBounds(25, yPosition, 250, 50);
        button.setFont(new Font("Inter", Font.PLAIN, 20));
        button.setOpaque(true);
        button.setBackground(Color.decode("#686963"));
        button.setForeground(Color.decode("#FFFFFF"));
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.add(button);
        return button;
    }

    private void setToOverview() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 0;
        colourSelectedScreenButton();
        JLabel outputLabel = new JLabel("School Overview");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 125, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        // Add other components for overview...

        frame.setVisible(true); // Ensure the frame is visible
        frame.repaint();
        frame.revalidate();
    }

    private void setToApprovedSchools() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 1;
        colourSelectedScreenButton();
        JLabel outputLabel = new JLabel("Approved Schools");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 125, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        String[] columnNames = {"School ID", "School Name", "Location"};
        ArrayList<SchoolManager> approvedSchools = admin.getApprovedSchools(); // Use admin to get approved schools
        Object[][] data = convertSchoolsToDataArray(approvedSchools);

        JTable table = new JTable(data, columnNames);
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(25, 120, 1100, 400);
        mainPanel.add(tableScrollPane);

        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }

    private void setToPendingSchools() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 2;
        colourSelectedScreenButton();
        JLabel outputLabel = new JLabel("Pending Schools");
        outputLabel.setBounds(125, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        String[] columnNames = {"School ID", "School Name", "Location"};
        ArrayList<SchoolManager> pendingSchools = admin.getPendingSchools(); // Use admin to get pending schools
        Object[][] data = convertSchoolsToDataArray(pendingSchools);

        JTable table = new JTable(data, columnNames);
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(25, 120, 1100, 400);
        mainPanel.add(tableScrollPane);

        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }

    private Object[][] convertSchoolsToDataArray(ArrayList<SchoolManager> schools) {
        Object[][] data = new Object[schools.size()][3]; // Adjusted to 3 columns
        for (int i = 0; i < schools.size(); i++) {
            SchoolManager school = schools.get(i);
            data[i][0] = school.getSchoolId();
            data[i][1] = school.getSchoolName();
            data[i][2] = school.getAddress(); // Assuming you want to display the address as well
        }
        return data;
    }

    private void resetAllPasswords() {
        // Logic to reset all passwords
        JOptionPane.showMessageDialog(frame, "All passwords have been reset.");
    }

    private void viewDetailsCurrPend() {
        // Logic to view details of current pending requests
        JOptionPane.showMessageDialog(frame, "Viewing details of current pending requests.");
    }

    protected void colourSelectedScreenButton() {
        JButton[] buttons = {
                viewApprovedSchools,
                viewPendingSchools,
                resetAllPasswords,
                viewDetailsCurrPend
        };

        for (int i = 0; i < buttons.length; i++) {
            JButton button = buttons[i];
            if (i == currentScreen) {
                button.setBackground(Color.decode("#528F85"));
                button.setForeground(Color.decode("#FFFFFF"));
            } else {
                button.setBackground(Color.decode("#686963"));
                button.setForeground(Color.decode("#FFFFFF"));
            }
        }
        frame.repaint();
        frame.revalidate();
    }

    private void clearMainPanel() {
        mainPanel.removeAll();
        mainPanel.revalidate();
        mainPanel.repaint();
    }
}