import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class StudentScreen extends UserScreen {
    private JLabel schoolName, userName, merits, demerits;
    private JButton accountDetails, viewSubjects, viewCertificate, logOut;
    // Student st = new Student(10000, "password123", User.Role.STUDENT, "example@email.com", "001" , "Joe", "Bob");
    private Student student;

    private ArrayList<Subject> subjects;
    private int number_subjects;
    public StudentScreen(Student student){
        super(student);
        this.student = student;
        this.subjects = subjects;
        subjects = student.getSubjects();
        //boolean st;
        if (student == null) {
            System.out.println("NULL0");
        } else {
            System.out.println(student.getFirstname());
            setup_screen();
        }
        add_profile_image();
    }

    private void setup_screen(){
        add_buttons();
        if (subjects == null) {
            set_mainFrame(0);
        } else {
            set_mainFrame(subjects.size());
        }
        add_left_labels(student.getStudentID(),student.getFirstname(),student.getSurname(),"Student");
    }

    protected void add_left_labels(String id,String firstname, String surname, String role){

        mainPanel.remove(outputLabel);
        mainPanel.remove(memoryLabel);

        //TODO GET SCHOOL NAME
       /* schoolName = new JLabel(student.getSchoolName());
        schoolName.setFont(new Font("Arial", Font.PLAIN, 25));
        schoolName.setBounds(1, 15, 250, 250);
        topPanel.add(schoolName); */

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

        merits = new JLabel(student.getMerit());
        merits.setBounds(240,480,300,25);
        merits.setFont(new Font("Arial", Font.BOLD, 27));
        merits.setForeground(Color.decode("#D44646"));
        leftPanel.add(merits);

        outputLabel = new JLabel("Demerits:");
        outputLabel.setBounds(25,520,300,25);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        leftPanel.add(outputLabel);

        demerits = new JLabel(student.getDemerit());
        demerits.setBounds(240,520,300,25);
        demerits.setFont(new Font("Arial", Font.BOLD, 27));
        demerits.setForeground(Color.decode("#D44646"));
        leftPanel.add(demerits);
    }

    private void set_mainFrame(int number_subjects) {


        mainPanel.setLayout(null);

        mainPanel.setPreferredSize(new Dimension(300, 300 * number_subjects));
        int teacher_count = 0;
        for (int i = 0; i < student.getSubjects().size(); i++) {

            Subject subject = subjects.get(i);

            JLabel outputLabel = new JLabel(student.getSubjects().get(i).getSubject_name());
            outputLabel.setBounds(25, 10 + (300 * i), 300, 100);
            outputLabel.setFont(new Font("Arial", Font.BOLD, 20));
            outputLabel.setForeground(Color.decode("#D85461"));
            mainPanel.add(outputLabel);

            JLabel outputLabel2 = new JLabel(String.valueOf(student.getSubjects().get(i).getSubject_id()));
            outputLabel2.setBounds(250, 10 + (300 * i), 300, 100);
            outputLabel2.setFont(new Font("Arial", Font.PLAIN, 20));
            mainPanel.add(outputLabel2);

            JLabel outputLabel3 = new JLabel("Attendance:" );
            outputLabel3.setBounds(25, 50 + (300 * i), 300, 100);
            outputLabel3.setFont(new Font("Arial", Font.PLAIN, 18));
            mainPanel.add(outputLabel3);

            JLabel attendanceLabel = new JLabel(String.valueOf(student.getSubjects().get(i).getAttendance()));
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

            ArrayList<TeachingMaterial> teachingMaterials = subject.getTeachMaterial();
            String[] columnNames = {"Name", "Date Uploaded", "File Type", "Link"};

            if (teachingMaterials == null || teachingMaterials.isEmpty()) {
                System.out.println("No teaching materials available for subject: " + subject.getSubject_name());
            }

            Object[][] data = new Object[teachingMaterials.size()][4];
            for (int j = 0; j < teachingMaterials.size(); j++) {
                TeachingMaterial material = teachingMaterials.get(j);
                data[j][0] = material.getMaterialName(); // Material name
                data[j][1] = material.getUploadDate();  // Upload date
                data[j][2] = material.getMaterialPDF(); // File type
                data[j][3] = "Link"; // Static text for the link column

                // Debugging: Print the data being added to the table
                System.out.println("Row " + j + ": "
                        + "Name = " + data[j][0] + ", "
                        + "Date Uploaded = " + data[j][1] + ", "
                        + "File Type = " + data[j][2] + ", "
                        + "Link = " + data[j][3]);
            }

            DefaultTableModel model = new DefaultTableModel(data, columnNames);
            JTable table = new JTable(model);

            // Enable auto-resizing of columns
            table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

                    // Customize table header font
            JTableHeader tableHeader = table.getTableHeader();
            tableHeader.setFont(new Font("Arial", Font.BOLD, 16));

                // Wrap table in JScrollPane for proper scrolling
            JScrollPane tableScrollPane = new JScrollPane(table);
            tableScrollPane.setBounds(25, 150 + (300 * i), 1100, 120);
            mainPanel.add(tableScrollPane);


            for (int j = 0; j < teachingMaterials.size(); j++) {
                TeachingMaterial material = teachingMaterials.get(j);
                JButton linkButton = new JButton("Link");
                linkButton.setBounds(1125, 150 + (300 * i) + (j * 25), 100, 25);
                linkButton.setFont(new Font("Arial", Font.PLAIN, 12));
                linkButton.setOpaque(true);
                linkButton.setBackground(Color.decode("#3351DA"));
                linkButton.setForeground(Color.decode("#FFFFFF"));
                linkButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

/*
                // Add click event for the link button
                linkButton.addActionListener(e -> {
                    // Open the material link (e.g., material.getLink())
                    String link = material.getMaterialPDF(); // Replace with actual link getter
                    if (link != null && !link.isEmpty()) {
                        try {
                            Desktop.getDesktop().browse(new URI(link));
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(mainPanel, "Failed to open the link.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(mainPanel, "No link available.");
                    }
                });

                */

                mainPanel.add(linkButton);
            }
        }

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }

    protected void add_buttons(){
        viewSubjects = new JButton("Amend Curriculum");
        viewSubjects.setBounds(25, 415, 250,50);
        viewSubjects.setFont(new Font("Inter", Font.PLAIN, 20));
        viewSubjects.setOpaque(true);
        viewSubjects.setBackground(Color.decode("#686963"));
        viewSubjects.setForeground(Color.decode("#FFFFFF"));
        viewSubjects.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 1-point border
        leftPanel.add(viewSubjects);

        viewCertificate = new JButton("View Certificate");
        viewCertificate.setBounds(25, 565, 250,50);
        viewCertificate.setFont(new Font("Inter", Font.PLAIN, 20));
        viewCertificate.setOpaque(true);
        viewCertificate.setBackground(Color.decode("#D44646"));
        viewCertificate.setForeground(Color.decode("#FFFFFF"));
        viewCertificate.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // 1-point border
        leftPanel.add(viewCertificate);

        viewSubjects.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                amendCurriculumScreen();
            }
        });
    }

    private void amendCurriculumScreen() {
        JFrame amend_frame = new JFrame("Amend Curriculum");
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
            JTextField textField = new JTextField(subjects.get(i).getSubject_name() + "    Class Code " + subjects.get(i).getSubject_id());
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
                                edit_curric_screen(student.getSubjects(), subjects.get(finalI), curr_panel);
                            }
                        });


                        curr_panel.repaint();
                        curr_panel.revalidate();
                    }
                }
            }
        });
    }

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

    public void viewCertificateScreen() {
        JFrame amend_frame = new JFrame("View Certificate");
        int y = 0;
        amend_frame.setSize(500, 400);
        amend_frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        amend_frame.setVisible(true);
        amend_frame.setResizable(false);

        JPanel curr_panel = new JPanel();
        curr_panel.setLayout(null);
        amend_frame.add(curr_panel);
        curr_panel.setBackground(Color.decode("#8AA29E"));

        JLabel outputLabel = new JLabel(student.getFirstname() + "'s Certificate");
        outputLabel.setBounds(10, 10, 300, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        curr_panel.add(outputLabel);

        String certificate = "Not qualified yet.";
        String certiColour = "#FF0000";
        if (!student.getEarnedCertificate()){
            certificate = "Congratulations, certificate awarded!";
            certiColour = "#00FF00";
        }

        JLabel certificateLabel = new JLabel(certificate);
        certificateLabel.setBounds(50, 150, 500, 100);
        certificateLabel.setFont(new Font("Arial", Font.BOLD, 20));
        certificateLabel.setForeground(Color.decode(certiColour));
        curr_panel.add(certificateLabel);

        JButton closeButton = new JButton("close");
        closeButton.setBounds(130, 430 + y, 100, 30);
        closeButton.setFont(new Font("Inter", Font.PLAIN, 15));
        closeButton.setOpaque(true);
        closeButton.setBackground(Color.decode("#686963"));
        closeButton.setForeground(Color.decode("#FFFFFF"));
        closeButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        curr_panel.add(closeButton);


        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                amend_frame.dispose();
            }
        });
    }


    public JButton getViewCertificate() {
        return viewCertificate;
    }

    public void setViewCertificate(JButton viewCertificate) {
        this.viewCertificate = viewCertificate;
    }
}