import javax.swing.*;
import java.awt.*;
public class StudentScreen extends UserScreen {
    private JLabel schoolName, userName, merits, demerits;
    private JButton accountDetails, viewSubjects, amendCurriculum, logOut;
    public StudentScreen(){
        super();

        add_buttons();


    }

    @Override
    protected void add_labels(){

        schoolName = new JLabel("Example Academy");
        schoolName.setFont(new Font("Arial", Font.PLAIN, 20));
        schoolName.setBounds(1, 10, 250, 250);
        topPanel.add(schoolName);

        outputLabel = new JLabel("STUDENT SCREEN");
        outputLabel.setBounds(10,20,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        mainPanel.add(outputLabel);

        userName = new JLabel("Firstname Surname");
        userName.setBounds(25,265,300,25);
        userName.setFont(new Font("Arial", Font.PLAIN, 25));
        leftPanel.add(userName);

        outputLabel = new JLabel("Student");
        outputLabel.setBounds(25,290,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        leftPanel.add(outputLabel);

        outputLabel = new JLabel("Merits:");
        outputLabel.setBounds(25,480,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        leftPanel.add(outputLabel);

        merits = new JLabel("1"); //TODO get merits from database
        merits.setBounds(240,480,300,25);
        merits.setFont(new Font("Arial", Font.BOLD, 27));
        merits.setForeground(Color.decode("#D44646"));
        leftPanel.add(merits);

        outputLabel = new JLabel("Demerits:");
        outputLabel.setBounds(25,520,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        leftPanel.add(outputLabel);

        demerits = new JLabel("0"); //TODO get demerits from database
        demerits.setBounds(240,520,300,25);
        demerits.setFont(new Font("Arial", Font.BOLD, 27));
        demerits.setForeground(Color.decode("#D44646"));

        leftPanel.add(demerits);

    }

    protected void add_buttons(){
        accountDetails = new JButton("Account Details");
        accountDetails.setBounds(25, 350, 250,50);
        accountDetails.setFont(new Font("Inter", Font.PLAIN, 20));
        accountDetails.setOpaque(true);
        accountDetails.setBackground(Color.decode("#686963"));
        accountDetails.setForeground(Color.decode("#FFFFFF"));
        accountDetails.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 1-point border
        leftPanel.add(accountDetails);

        viewSubjects = new JButton("View Subjects");
        viewSubjects.setBounds(25, 415, 250,50);
        viewSubjects.setFont(new Font("Inter", Font.PLAIN, 20));
        viewSubjects.setOpaque(true);
        viewSubjects.setBackground(Color.decode("#686963"));
        viewSubjects.setForeground(Color.decode("#FFFFFF"));
        viewSubjects.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 1-point border
        leftPanel.add(viewSubjects);

        amendCurriculum = new JButton("Amend Curriculum");
        amendCurriculum.setBounds(25, 565, 250,50);
        amendCurriculum.setFont(new Font("Inter", Font.PLAIN, 20));
        amendCurriculum.setOpaque(true);
        amendCurriculum.setBackground(Color.decode("#D44646"));
        amendCurriculum.setForeground(Color.decode("#FFFFFF"));
        amendCurriculum.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 1-point border
        leftPanel.add(amendCurriculum);

        logOut = new JButton("Log Out");
        logOut.setBounds(25, 630, 250,50);
        logOut.setFont(new Font("Inter", Font.PLAIN, 20));
        logOut.setOpaque(true);
        logOut.setBackground(Color.decode("#D44646"));
        logOut.setForeground(Color.decode("#FFFFFF"));
        logOut.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 1-point border
        leftPanel.add(logOut);
    }



}