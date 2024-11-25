import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TeacherScreen extends UserScreen {
    private JLabel schoolName, userName, merits;
    private Teacher teacher;
    private JButton accountDetails, viewClasses, uploadMaterial;
    private ArrayList<Subject> classList;


    public TeacherScreen(Teacher teacher, ArrayList<Subject> classList) {
        this.teacher = teacher;
        this.classList = classList;
        if (teacher == null) {
            System.out.println("NULL0");
        } else {
            System.out.println(teacher.getFirstname());
            setup_screen();
        }
    }
    private void setup_screen(){
        add_buttons();
        if (classList == null) {
            set_mainFrame(0);
        } else {
            set_mainFrame(classList.size());
        }
        add_left_labels(teacher.getTeacherId(),teacher.getFirstname(),teacher.getSurname(),51,10,teacher.getRole().toString());
    }

    protected void add_left_labels(String id,String firstname, String surname, int meritC, int demeritC, String role){

        mainPanel.remove(outputLabel);
        mainPanel.remove(memoryLabel);

        schoolName = new JLabel("Example Academy");
        schoolName.setFont(new Font("Arial", Font.PLAIN, 20));
        schoolName.setBounds(1, 10, 250, 250);
        topPanel.add(schoolName);

        userName = new JLabel(firstname + " " + surname);
        userName.setBounds(25,265,300,25);
        userName.setFont(new Font("Arial", Font.PLAIN, 25));
        leftPanel.add(userName);

        outputLabel = new JLabel(role.toLowerCase());
        outputLabel.setBounds(25,290,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        leftPanel.add(outputLabel);

        outputLabel = new JLabel(String.valueOf(id));
        outputLabel.setBounds(25,315,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        leftPanel.add(outputLabel);

        outputLabel = new JLabel("Merits:");
        outputLabel.setBounds(25,480,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        leftPanel.add(outputLabel);

        merits = new JLabel(String.valueOf(meritC));
        merits.setBounds(240,480,300,25);
        merits.setFont(new Font("Arial", Font.BOLD, 27));
        merits.setForeground(Color.decode("#D44646"));
        leftPanel.add(merits);
    }

    private void set_mainFrame(int number_subjects) {


        mainPanel.setLayout(null);

        mainPanel.setPreferredSize(new Dimension(300, 300 * number_subjects));
        int teacher_count = 0;
        for (int i = 0; i < number_subjects; i++) {
            JLabel outputLabel = new JLabel(classList.get(i).getSubject_name());
            outputLabel.setBounds(25, 10 + (300 * i), 300, 100);
            outputLabel.setFont(new Font("Arial", Font.BOLD, 20));
            outputLabel.setForeground(Color.decode("#D85461"));
            mainPanel.add(outputLabel);

            JLabel outputLabel2 = new JLabel(String.valueOf(classList.get(i).getSubject_id()));
            outputLabel2.setBounds(250, 10 + (300 * i), 300, 100);
            outputLabel2.setFont(new Font("Arial", Font.PLAIN, 20));
            mainPanel.add(outputLabel2);

            JLabel outputLabel3 = new JLabel("Attendance:" );
            outputLabel3.setBounds(25, 50 + (300 * i), 300, 100);
            outputLabel3.setFont(new Font("Arial", Font.PLAIN, 18));
            mainPanel.add(outputLabel3);

            //todo remove
            int randomNumber = 80 + (int)(Math.random() * (100 - 80 + 1));


            JLabel attendanceLabel = new JLabel(randomNumber + "%");
            attendanceLabel.setBounds(250, 50 + (300 * i), 300, 100);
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

        viewClasses = new JButton("View Classes");
        viewClasses.setBounds(25, 415, 250,50);
        viewClasses.setFont(new Font("Inter", Font.PLAIN, 20));
        viewClasses.setOpaque(true);
        viewClasses.setBackground(Color.decode("#686963"));
        viewClasses.setForeground(Color.decode("#FFFFFF"));
        viewClasses.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 1-point border
        leftPanel.add(viewClasses);

        uploadMaterial = new JButton("Upload Teaching Material");
        uploadMaterial.setBounds(25, 480, 250,50);
        uploadMaterial.setFont(new Font("Inter", Font.PLAIN, 20));
        uploadMaterial.setOpaque(true);
        uploadMaterial.setBackground(Color.decode("#686963"));
        uploadMaterial.setForeground(Color.decode("#FFFFFF"));
        uploadMaterial.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 1-point border
        leftPanel.add(uploadMaterial);

        viewClasses.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               // amendCurriculumScreen();
            }

        });
    }






}