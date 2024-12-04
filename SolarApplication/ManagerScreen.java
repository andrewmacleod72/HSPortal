import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ManagerScreen extends UserScreen{
    private JLabel schoolNameLabel;
    private JButton viewSubjects, teacherInfoB, studentInfoB,curriculumInfoB,academicYearB,examDetailB, resetAllPasswords, viewDetailsCurrPend;
    // Student st = new Student(10000, "password123", User.Role.STUDENT, "example@email.com", "001" , "Joe", "Bob");

    private ArrayList<Subject> subjects;
    private int number_subjects;
    SchoolManager schoolManager;
    public ManagerScreen(SchoolManager schoolManager){
        super(schoolManager);
        this.schoolManager = schoolManager;

        add_left_labels();
        add_buttons();
        set_mainFrame();

    }

    @Override
    protected void add_profile_image() {

    }

    protected void add_left_labels(){

//        mainPanel.remove(outputLabel);
//        mainPanel.remove(memoryLabel);

        if (schoolManager.getSchoolName().length() > 20) {
            schoolNameLabel = new JLabel(schoolManager.getSchoolName());
            schoolNameLabel.setBounds(15, 50, 300, 35);
            schoolNameLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        } else {
            schoolNameLabel = new JLabel(schoolManager.getSchoolName());
            schoolNameLabel.setBounds(20, 50, 300, 25);
            schoolNameLabel.setFont(new Font("Arial", Font.PLAIN, 28));
        }
        schoolNameLabel.setForeground(Color.white);
        leftPanel.add(schoolNameLabel);


        outputLabel = new JLabel("School Manager");
        outputLabel.setBounds(20,80,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        outputLabel.setForeground(Color.white);
        leftPanel.add(outputLabel);
    }

    @Override
    protected void add_labels() {

    }

    private void set_mainFrame() {
        mainPanel.setLayout(null);
        JLabel outputLabel = new JLabel("School Overview");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 125, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Requested Password Changes:");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 50, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#D44646"));
        mainPanel.add(outputLabel);

        String[] columnNames = {"Name", "Role", "Email", "Date Requested"};

        Object[][] data = {
                {"Alice Johnson", "Student", "alice.johnson@example.com", "2024-11-20"},
                {"Bob Smith", "Teacher", "bob.smith@example.com", "2024-11-18"},
                {"Charlie Brown", "Student", "charlie.brown@example.com", "2024-11-17"},
                {"Diana Prince", "Admin", "diana.prince@example.com", "2024-11-15"},
                {"Eve Adams", "Student", "eve.adams@example.com", "2024-11-13"},
                {"Alice Johnson", "Student", "alice.johnson@example.com", "2024-11-20"},
                {"Bob Smith", "Teacher", "bob.smith@example.com", "2024-11-18"},
                {"Charlie Brown", "Student", "charlie.brown@example.com", "2024-11-17"},
                {"Diana Prince", "Admin", "diana.prince@example.com", "2024-11-15"},
                {"Eve Adams", "Student", "eve.adams@example.com", "2024-11-13"}
        };

        JTable table = new JTable(data, columnNames);
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        table.setBounds(25, 120, 1100, 400);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(25, 120, 1100, 200);
        mainPanel.add(tableScrollPane);

        resetAllPasswords = new JButton("Reset All Passwords");
        resetAllPasswords.setBounds(mainPanel.getWidth() / 2 - 100, 330, 250,50);
        resetAllPasswords.setFont(new Font("Inter", Font.PLAIN, 20));
        resetAllPasswords.setOpaque(true);
        resetAllPasswords.setBackground(Color.decode("#FFFFFF"));
        resetAllPasswords.setForeground(Color.decode("#D44646"));
        resetAllPasswords.setBorder(BorderFactory.createLineBorder(Color.decode("#D44646"), 2));
        mainPanel.add(resetAllPasswords);

        outputLabel = new JLabel("Incomplete Student Curricula:");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 475, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#D44646"));
        mainPanel.add(outputLabel);

        String[] columnNames1 = {"Name", "Academic Year", "Email", "Subjects Missing", "Subject(s) Awaiting Approval"};

        Object[][] data1 = {
                {"Alice Johnson", "Year 3", "alice.johnson@example.com", 2, "Mathematics, Physics"},
                {"Bob Smith", "Year 2", "bob.smith@example.com", 1, "Chemistry"},
                {"Charlie Brown", "Year 1", "charlie.brown@example.com", 3, "History, Geography, Biology"},
                {"Diana Prince", "Year 4", "diana.prince@example.com", 0, "None"},
                {"Eve Adams", "Year 2", "eve.adams@example.com", 1, "English"}
        };


        JTable table2 = new JTable(data1, columnNames1);
        JTableHeader tableHeader2 = table.getTableHeader();
        tableHeader2.setFont(new Font("Arial", Font.BOLD, 16));
        table.setBounds(25, 550, 1100, 400);
        JScrollPane tableScrollPane2 = new JScrollPane(table2);
        tableScrollPane2.setBounds(25, 450, 1100, 200);
        mainPanel.add(tableScrollPane2);

        viewDetailsCurrPend = new JButton("Reset all passwords");
        viewDetailsCurrPend.setBounds(750, 865, 250,50);
        viewDetailsCurrPend.setFont(new Font("Inter", Font.PLAIN, 20));
        viewDetailsCurrPend.setOpaque(true);
        viewDetailsCurrPend.setBackground(Color.decode("#FFFFFF"));
        viewDetailsCurrPend.setForeground(Color.decode("#D44646"));
        viewDetailsCurrPend.setBorder(BorderFactory.createLineBorder(Color.decode("#D44646"), 2));
        mainPanel.add(viewDetailsCurrPend);

        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }

    protected void add_buttons(){
        viewSubjects = new JButton("Overview");
        viewSubjects.setBounds(25, 150, 250,50);
        viewSubjects.setFont(new Font("Inter", Font.PLAIN, 20));
        viewSubjects.setOpaque(true);
        viewSubjects.setBackground(Color.decode("#686963"));
        viewSubjects.setForeground(Color.decode("#FFFFFF"));
        viewSubjects.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.add(viewSubjects);

        teacherInfoB = new JButton("Teachers Info");
        teacherInfoB.setBounds(25, 225, 250,50);
        teacherInfoB.setFont(new Font("Inter", Font.PLAIN, 20));
        teacherInfoB.setOpaque(true);
        teacherInfoB.setBackground(Color.decode("#686963"));
        teacherInfoB.setForeground(Color.decode("#FFFFFF"));
        teacherInfoB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.add(teacherInfoB);

        studentInfoB = new JButton("Students Info");
        studentInfoB.setBounds(25, 300, 250,50);
        studentInfoB.setFont(new Font("Inter", Font.PLAIN, 20));
        studentInfoB.setOpaque(true);
        studentInfoB.setBackground(Color.decode("#686963"));
        studentInfoB.setForeground(Color.decode("#FFFFFF"));
        studentInfoB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.add(studentInfoB);

        curriculumInfoB = new JButton("Curriculum Info");
        curriculumInfoB.setBounds(25, 375, 250,50);
        curriculumInfoB.setFont(new Font("Inter", Font.PLAIN, 20));
        curriculumInfoB.setOpaque(true);
        curriculumInfoB.setBackground(Color.decode("#686963"));
        curriculumInfoB.setForeground(Color.decode("#FFFFFF"));
        curriculumInfoB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.add(curriculumInfoB);

        academicYearB = new JButton("Academic Year Details");
        academicYearB.setBounds(25, 450, 250,50);
        academicYearB.setFont(new Font("Inter", Font.PLAIN, 20));
        academicYearB.setOpaque(true);
        academicYearB.setBackground(Color.decode("#686963"));
        academicYearB.setForeground(Color.decode("#FFFFFF"));
        academicYearB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.add(academicYearB);

        examDetailB = new JButton("Exam Details");
        examDetailB.setBounds(25, 525, 250,50);
        examDetailB.setFont(new Font("Inter", Font.PLAIN, 20));
        examDetailB.setOpaque(true);
        examDetailB.setBackground(Color.decode("#686963"));
        examDetailB.setForeground(Color.decode("#FFFFFF"));
        examDetailB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.add(examDetailB);

        viewSubjects.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //amendCurriculumScreen();
            }

        });
    }




    /*
    private void amendCurriculumScreen() {
        JFrame amend_frame = new JFrame("View Curriculum");
        int y = 0;
        if (subjects.size() > 4) {
            amend_frame.setSize(400, 720);
            y = 200;
        } else {
            amend_frame.setSize(400, 520);
        }
        amend_frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        amend_frame.setVisible(true);
        amend_frame.setResizable(false);

        JPanel curr_panel = new JPanel();
        curr_panel.setLayout(null);
        amend_frame.add(curr_panel);
        curr_panel.setBackground(Color.decode("#8AA29E"));

        JLabel outputLabel = new JLabel(student.getFirstname() + "'s Curriculum");
        outputLabel.setBounds(10, 10, 300, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        curr_panel.add(outputLabel);


        for (int i = 0; i < subjects.size(); i++) {
            JTextField textField = new JTextField(subjects.get(i).getSubject_name() + "          " + subjects.get(i).getSubject_id());
            textField.setForeground(Color.BLACK);
            textField.setEditable(false);
            textField.setBounds(10, 100 + (50 * i), 320, 40);
            textField.setFont(new Font("Arial", Font.BOLD, 14));

            if (subjects.get(i).isCore_subject()) {
                textField.setBackground(Color.decode("#D44646"));
            } else {

                if (subjects.get(i).isPending()) {
                    textField.setBackground(Color.decode("#D6C663"));

                } else {
                    textField.setBackground(Color.decode("#60D26C"));
                }
            }
            curr_panel.add(textField);
        }

        JButton editButton = new JButton("edit curriculum");
        editButton.setBounds(200, 380 + y, 100, 25);
        editButton.setFont(new Font("Inter", Font.PLAIN, 12));
        editButton.setOpaque(true);
        editButton.setBackground(Color.decode("#D6C663"));
        editButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        curr_panel.add(editButton);


        outputLabel = new JLabel("Compulsory Subject");
        outputLabel.setBounds(45, 300 + y, 300, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        curr_panel.add(outputLabel);

        outputLabel = new JLabel("Optional Subject");
        outputLabel.setBounds(45, 330 + y, 300, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        curr_panel.add(outputLabel);


        outputLabel = new JLabel("Pending Change");
        outputLabel.setBounds(45, 365 + y, 300, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        curr_panel.add(outputLabel);



        //just using these to generate some rectangle shapes to show colour
        JTextField textField = new JTextField(" ");
        textField.setBackground(Color.decode("#D44646"));
        textField.setEditable(false);
        textField.setBounds(10, 340 + y, 25, 25);
        curr_panel.add(textField);


        textField = new JTextField(" ");
        textField.setBackground(Color.decode("#60D26C"));
        textField.setEditable(false);
        textField.setBounds(10, 370 + y, 25, 25);
        curr_panel.add(textField);


        textField = new JTextField(" ");
        textField.setBackground(Color.decode("#D6C663"));
        textField.setEditable(false);
        textField.setBounds(10, 400 + y, 25, 25);
        curr_panel.add(textField);

        JButton closeButton = new JButton("close");
        closeButton.setBounds(130, 430 + y, 100, 30);
        closeButton.setFont(new Font("Inter", Font.PLAIN, 15));
        closeButton.setOpaque(true);
        closeButton.setBackground(Color.decode("#686963"));
        closeButton.setForeground(Color.decode("#FFFFFF"));
        closeButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        curr_panel.add(closeButton);

        ArrayList<Subject> optional = new ArrayList<Subject>();
        optional.add(new Subject(200, false, "Business", 120, 50, "101", true, 100));
        optional.add(new Subject(201, false, "Admin", 120, 50, "101", true, 100));
        optional.add(new Subject(202, false, "Economics", 120, 50, "101", true, 100));

        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                amend_frame.dispose();
            }
        });
        final Subject[] replace = {null};
        editButton.addActionListener(new ActionListener() {
            //TODO remove
            @Override
            public void actionPerformed(ActionEvent e) {
                for (int i = 0; i < subjects.size(); i++) {
                    if (subjects.get(i).isPending() || !subjects.get(i).isCore_subject()) {
                        JButton editClass = new JButton("edit");
                        editClass.setBounds(340, 100 + (50 * i), 40, 40);
                        editClass.setFont(new Font("Inter", Font.PLAIN, 12));
                        editClass.setOpaque(true);
                        editClass.setBackground(Color.decode("#D6C663"));
                        editClass.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                        curr_panel.add(editClass);
                        int finalI = i;
                        editClass.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                edit_curric_screen(optional, subjects.get(finalI), curr_panel);
                            }
                        });


                        curr_panel.repaint();
                        curr_panel.revalidate();
                    }
                }
            }
        });
    }

     */

    private void edit_curric_screen(ArrayList<Subject> options, Subject replaced_class, JPanel prev_panel) {
        JFrame edit_frame = new JFrame("Optional subjects");
        edit_frame.setSize(500, 600);
        edit_frame.setVisible(true);
        edit_frame.setResizable(false);

        JPanel curr_panel = new JPanel();
        curr_panel.setLayout(null);
        edit_frame.add(curr_panel);
        curr_panel.setBackground(Color.decode("#D9D9D9"));

        JLabel label = new JLabel("Choose what to replace " + replaced_class.getSubject_name() + " with:");
        label.setBounds(10, 10, 500, 100);
        label.setFont(new Font("Arial", Font.PLAIN, 22));
        curr_panel.add(label);


        final Subject[] new_subject = new Subject[1];
        for (int i = 0 ; i < options.size(); i++) {
            JButton classChoice = new JButton(options.get(i).getSubject_name() + "   " + options.get(i).getSubject_id());
            classChoice.setBounds(10, 100 + (50 * i), 460, 50);
            classChoice.setFont(new Font("Inter", Font.PLAIN, 20));
            classChoice.setOpaque(true);
            classChoice.setBackground(Color.decode("#686963"));
            classChoice.setForeground(Color.decode("#FFFFFF"));
            classChoice.setBorder(BorderFactory.createLineBorder(Color.white, 2));
            curr_panel.add(classChoice);

            int finalI1 = i;
            classChoice.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new_subject[0] = options.get(finalI1);
                    edit_frame.dispose();
//
                    for (Component comp : prev_panel.getComponents()) {
                        if (comp instanceof JTextField) {
                            JTextField tField = (JTextField) comp;
                            if ((replaced_class.getSubject_name() + "          " + replaced_class.getSubject_id()).equals(tField.getText())) {
                                tField.setText(new_subject[0].getSubject_name() + "          " + new_subject[0].getSubject_id());
                                tField.setBackground(Color.decode("#D6C663"));
                                //TODO REMOVE FROM SUBJECTS ARRAYLIST
                                //DOUBLE CHECK IT MAKES SENSE TO REMOVE FROM SUBJECTS ARRAYLIST

                                //thank you intelliJ:
                                subjects.removeIf(s -> s.getSubject_id() == replaced_class.getSubject_id());
                                new_subject[0].setPending(true);
                                subjects.add(new_subject[0]);

                                //prev_panel.remove(tField);
                                prev_panel.repaint();
                                prev_panel.revalidate();
                                break;
                            }
                        }
                    }

                    //TODO REMOVE
                    prev_panel.repaint();
                    prev_panel.revalidate();

                }
            });
        }
        curr_panel.repaint();
        curr_panel.revalidate();

        JButton cancel = new JButton("go back");
        cancel.setBounds(10, 400, 250, 50);
        cancel.setFont(new Font("Inter", Font.PLAIN, 20));
        cancel.setOpaque(true);
        cancel.setBackground(Color.decode("#D85461"));
        cancel.setForeground(Color.decode("#FFFFFF"));

        cancel.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        curr_panel.add(cancel);


        cancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                edit_frame.dispose();
            }

        });


    }
}