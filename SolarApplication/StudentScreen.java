import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
public class StudentScreen extends UserScreen {
    private JLabel schoolName, userName, merits, demerits;
    private JButton accountDetails, viewSubjects, amendCurriculum, logOut;
    private int number_subjects;
    public StudentScreen(Student s){
        super();

        add_buttons();
        set_mainFrame();

    }

    @Override
    protected void add_labels(){

        schoolName = new JLabel("Example Academy");
        schoolName.setFont(new Font("Arial", Font.PLAIN, 20));
        schoolName.setBounds(1, 10, 250, 250);
        topPanel.add(schoolName);

        /*
        outputLabel = new JLabel("STUDENT SCREEN");
        outputLabel.setBounds(10,20,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        mainPanel.add(outputLabel);

         */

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

    private void set_mainFrame() {
        int number_subjects = 5;

        mainPanel.setLayout(null);

        mainPanel.setPreferredSize(new Dimension(300, 300 * number_subjects));
    int teacher_count = 0;
        for (int i = 0; i < number_subjects; i++) {
            JLabel outputLabel = new JLabel("SubjectName" + (i + 1));
            outputLabel.setBounds(25, 10 + (300 * i), 300, 100);
            outputLabel.setFont(new Font("Arial", Font.BOLD, 20));
            outputLabel.setForeground(Color.decode("#D85461"));
            mainPanel.add(outputLabel);

            JLabel outputLabel2 = new JLabel("1000" + (i + 1));
            outputLabel2.setBounds(200, 10 + (300 * i), 300, 100);
            outputLabel2.setFont(new Font("Arial", Font.PLAIN, 20));
            mainPanel.add(outputLabel2);

            JLabel outputLabel3 = new JLabel("Attendance:" );
            outputLabel3.setBounds(25, 50 + (300 * i), 300, 100);
            outputLabel3.setFont(new Font("Arial", Font.PLAIN, 18));
            mainPanel.add(outputLabel3);

            //todo remove
            int randomNumber = 80 + (int)(Math.random() * (100 - 80 + 1));


            JLabel attendanceLabel = new JLabel(randomNumber + "%");
            attendanceLabel.setBounds(200, 50 + (300 * i), 300, 100);
            attendanceLabel.setFont(new Font("Arial", Font.PLAIN, 18));
            mainPanel.add(attendanceLabel);


            JButton teacher1Button = new JButton("Mrs Example");
            teacher1Button.setBounds(450, 50 + (300 * i), 250, 30);
            teacher1Button.setFont(new Font("Arial", Font.PLAIN, 12));
            teacher1Button.setOpaque(true);
            teacher1Button.setBackground(Color.decode("#3351DA"));
            teacher1Button.setForeground(Color.decode("#FFFFFF"));
            teacher1Button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            mainPanel.add(teacher1Button);

            if (teacher_count > 0) {
                JButton teacher2Button = new JButton("Mr Example");
                teacher2Button.setBounds(450, 90 + (300 * i), 250, 30);
                teacher2Button.setFont(new Font("Arial", Font.PLAIN, 12));
                teacher2Button.setOpaque(true);
                teacher2Button.setBackground(Color.decode("#3351DA"));
                teacher2Button.setForeground(Color.decode("#FFFFFF"));
                teacher2Button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                mainPanel.add(teacher2Button);
                teacher_count--;
            } else {
                teacher_count++;
            }


            String[] columnNames = {"Name", "Date Uploaded", "Date Modified", "File Type", "Link"};

            Object[][] data = {
                    {"Report1.pdf", "2024-10-01", "2024-10-05", "PDF", "http://example.com/report1"},
                    {"Project_Presentation.pptx", "2024-09-15", "2024-09-18", "PPTX", "http://example.com/presentation"},
                    {"ResearchArticle.docx", "2024-08-10", "2024-08-12", "DOCX", "http://example.com/article"},
                    {"StudyNotes.txt", "2024-07-05", "2024-07-10", "TXT", "http://example.com/study-notes"},
                    {"Budget.xlsx", "2024-11-01", "2024-11-03", "XLSX", "http://example.com/budget"}
            };

            JTable table = new JTable(data, columnNames);
            JTableHeader tableHeader = table.getTableHeader();
            tableHeader.setFont(new Font("Arial", Font.BOLD, 16));

            table.setBounds(25, 150 + (300 * i), 1100, 120);

            JScrollPane tableScrollPane = new JScrollPane(table);
            tableScrollPane.setBounds(25, 150 + (300 * i), 1100, 120);
            mainPanel.add(tableScrollPane);

        }

        //JTableHeader tableHeader = table.getTableHeader();
        //tableHeader.setFont(new Font("Arial", Font.BOLD, 16)); // Set font for column names

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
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