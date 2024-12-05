import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import java.util.stream.Collectors;

public class ManagerScreen extends UserScreen{
    private JLabel schoolNameLabel;
    public int currentScreen;




    private JButton overviewB, teacherInfoB, studentInfoB,curriculumInfoB,academicYearB,examDetailB, resetAllPasswords, viewDetailsCurrPend, createNewTeacherB, assignTeacherToSubjectB, removeTeacherB, removeTeacherSubjectB,
            viewStudentCurrB, addStudentB,removeStudentB,notifyStudentsB, createNewSubB, editSubB, removeSubB, setExamCountB, changePassB, changeMaxB, setMaxOpSubjectsB, setMinOpSubjectsB, setReqSB
            ;
    // Student st = new Student(10000, "password123", User.Role.STUDENT, "example@email.com", "001" , "Joe", "Bob");

    private ArrayList<Subject> subjects;
    private int number_subjects;
    SchoolManager schoolManager;
    public ManagerScreen(SchoolManager schoolManager){
        super(schoolManager);
        this.schoolManager = schoolManager;
        currentScreen = 0;
        add_left_labels();
        add_buttons();
        setToOverview();
        colourSelectedScreenButton();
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

    private void setToOverview() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 0;
        colourSelectedScreenButton();
        ArrayList<Student> usersNeedPasswordReset = schoolManager.waitingResetS;

        JLabel outputLabel = new JLabel("School Overview");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 125, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Students Requested Password Changes:");
        outputLabel.setBounds(25, 40, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        outputLabel.setForeground(Color.decode("#D44646"));
        mainPanel.add(outputLabel);

        //---------------STUDENT TABLE
        String[] columnNames = {"Name","ID","Year", "Email"};

        Object[][] data = new Object[schoolManager.waitingResetS.size()][4];


        for (int i = 0; i < schoolManager.waitingResetS.size(); i++) {
            Student s = schoolManager.waitingResetS.get(i);
            data[i][0] = s.getFirstname() + " " + s.getSurname();
            data[i][1] = s.getStudentID();
            data[i][2] = s.getSchoolYear();
            data[i][3] = s.getEmail();

        }

        JTable table = new JTable(data, columnNames);
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        table.setBounds(25, 110, 1100, 150);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(25, 110, 1100, 150);
        mainPanel.add(tableScrollPane);

        //----------TEACHER TABLE
        outputLabel = new JLabel("Teachers Requested Password Changes:");
        outputLabel.setBounds(25, 220, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        outputLabel.setForeground(Color.decode("#D44646"));
        mainPanel.add(outputLabel);

        String[] columnNames1 = {"Name","ID", "Email"};

        Object[][] data1 = new Object[schoolManager.waitingResetT.size()][3];


        for (int i = 0; i < schoolManager.waitingResetT.size(); i++) {
            Teacher t = schoolManager.waitingResetT.get(i);
            data[i][0] = t.getFirstname() + " " + t.getSurname();
            data[i][1] = t.getTeacherId();
            data[i][2] = t.getEmail();

        }
        JTable table1 = new JTable(data1, columnNames1);
        JTableHeader tableHeader1 = table1.getTableHeader();
        tableHeader1.setFont(new Font("Arial", Font.BOLD, 16));
        table1.setBounds(25, 290, 1100, 150);
        JScrollPane tableScrollPane1 = new JScrollPane(table1);
        tableScrollPane1.setBounds(25, 290, 1100, 150);
        mainPanel.add(tableScrollPane1);

        resetAllPasswords = new JButton("Reset All Passwords");
        resetAllPasswords.setBounds(750, 450, 200,40);
        resetAllPasswords.setFont(new Font("Inter", Font.PLAIN, 14));
        resetAllPasswords.setOpaque(true);
        resetAllPasswords.setBackground(Color.decode("#D85461"));
        resetAllPasswords.setForeground(Color.decode("#FFFFFF"));
        resetAllPasswords.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(resetAllPasswords);

        //--------------------------------------
        outputLabel = new JLabel("Incomplete Student Curricula:");
        outputLabel.setBounds(25, 420, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#D44646"));
        mainPanel.add(outputLabel);

        String[] columnNames2 = {"Name", "Academic Year", "Email", "Subjects Missing", "Subject(s) Awaiting Approval"};

        Object[][] data2 = {
                {"Alice Johnson", "Year 3", "alice.johnson@example.com", 2, "Mathematics, Physics"},
                {"Bob Smith", "Year 2", "bob.smith@example.com", 1, "Chemistry"},
                {"Charlie Brown", "Year 1", "charlie.brown@example.com", 3, "History, Geography, Biology"},
                {"Diana Prince", "Year 4", "diana.prince@example.com", 0, "None"},
                {"Eve Adams", "Year 2", "eve.adams@example.com", 1, "English"}
        };


        JTable table2 = new JTable(data2, columnNames2);
        JTableHeader tableHeader2 = table2.getTableHeader();
        tableHeader2.setFont(new Font("Arial", Font.BOLD, 15));
        table2.setBounds(25, 500, 1100, 150);
        JScrollPane tableScrollPane2 = new JScrollPane(table2);
        tableScrollPane2.setBounds(25, 500, 1100, 150);
        mainPanel.add(tableScrollPane2);

        viewDetailsCurrPend = new JButton("See Details");
        viewDetailsCurrPend.setBounds(750, 660, 200,40);
        viewDetailsCurrPend.setFont(new Font("Inter", Font.PLAIN, 14));
        viewDetailsCurrPend.setOpaque(true);
        viewDetailsCurrPend.setBackground(Color.decode("#686963"));
        viewDetailsCurrPend.setForeground(Color.decode("#FFFFFF"));
        viewDetailsCurrPend.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        mainPanel.add(viewDetailsCurrPend);

        viewDetailsCurrPend.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setToStudent();
            }
        });

        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }

    private void setToTeacher() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 1;
        colourSelectedScreenButton();
        JLabel outputLabel = new JLabel("Teacher Management");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Teacher Accounts:");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 175, 50, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);



        String[] columnNames = {"ID","Name", "Email", "Classes Taught", "Classes ID", "DOB"};

        int numSubjects = schoolManager.getAllSubjects().size();

        Object[][] data = new Object[numSubjects][6];

        for (int i = 0; i < numSubjects; i++) {
            Teacher t = schoolManager.getAllTeachers().get(i);
            String classesString = t.getTeacherClassList().stream()
                    .map(TeacherClass::getSubjectName)
                    .collect(Collectors.joining(", "));
            String classIDString = t.getTeacherClassList().stream()
                    .map(TeacherClass::getSubjectId)
                    .collect(Collectors.joining(", "));

            data[i][0] = t.getTeacherId();
            data[i][1] = t.getFirstname() + " " + t.getSurname();
            data[i][2] = t.getEmail();
            data[i][3] = classesString;
            data[i][4] = classIDString;
            data[i][5] = t.getDob();
        }



        int heightT = (mainPanel.getHeight() / 5) * 3;

        JTable table = new JTable(data, columnNames);
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        table.setBounds(25, 120, 1100, heightT);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(25, 120, 1100, heightT);
        mainPanel.add(tableScrollPane);

        String[] criteriaOptions = {
                "ID",
                "Name",
                "Email",
                "Subject Name",
                "Subject Code",
                "DOB",
        };



        JComboBox<String> criteriaDropdown = new JComboBox<>(criteriaOptions);
        criteriaDropdown.setFont(new Font("Arial", Font.PLAIN, 16));
        criteriaDropdown.setBounds(800, 50, 250, 50);
        mainPanel.add(criteriaDropdown);

        criteriaDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedCriteria = (String) criteriaDropdown.getSelectedItem();

                // Filter data based on criteria (mock implementation for now)
                Object[][] filteredData = {};
                switch (selectedCriteria) {

                    case "ID":
                        filteredData = sortByTeacherID(); // Example filter
                        break;
                    case "Surname":
                        filteredData = sortByTeacherSurname(); // Example filter
                        break;
                    case "Email":
                        filteredData = sortByEmail(); // Example filter
                        break;
                    case "Subject Name":
                        filteredData = sortBySubjectNameT(); // Example filter
                        break;
                    case "Subject Code":
                        filteredData = sortBySubjectCodesT(); // Example filter
                        break;
                    case "DOB":
                        filteredData = sortByDOB(); // Example filter
                        break;
                    default:
                        filteredData = new Object[0][columnNames.length];
                }

                table.setModel(new javax.swing.table.DefaultTableModel(filteredData, columnNames));
            }
        });

        createNewTeacherB = new JButton("Create New Teacher Account");
        createNewTeacherB.setBounds(25, 175 + heightT, 300,50);
        createNewTeacherB.setFont(new Font("Inter", Font.PLAIN, 18));
        createNewTeacherB.setOpaque(true);
        createNewTeacherB.setBackground(Color.decode("#686963"));
        createNewTeacherB.setForeground(Color.decode("#ffffff"));
        createNewTeacherB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(createNewTeacherB);

        assignTeacherToSubjectB = new JButton("Assign Teacher To Subject");
        assignTeacherToSubjectB.setBounds(335,heightT + 175, 250,50);
        assignTeacherToSubjectB.setFont(new Font("Inter", Font.PLAIN, 18));
        assignTeacherToSubjectB.setOpaque(true);
        assignTeacherToSubjectB.setBackground(Color.decode("#686963"));
        assignTeacherToSubjectB.setForeground(Color.decode("#ffffff"));
        assignTeacherToSubjectB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(assignTeacherToSubjectB);

        removeTeacherSubjectB = new JButton("Assign Teacher To Subject");
        removeTeacherSubjectB.setBounds(595,heightT + 175, 250,50);
        removeTeacherSubjectB.setFont(new Font("Inter", Font.PLAIN, 18));
        removeTeacherSubjectB.setOpaque(true);
        removeTeacherSubjectB.setBackground(Color.decode("#686963"));
        removeTeacherSubjectB.setForeground(Color.decode("#ffffff"));
        removeTeacherSubjectB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(removeTeacherSubjectB);

        removeTeacherB = new JButton("Remove Teacher Account");
        removeTeacherB.setBounds(855,heightT + 175, 275,50);
        removeTeacherB.setFont(new Font("Inter", Font.PLAIN, 18));
        removeTeacherB.setOpaque(true);
        removeTeacherB.setBackground(Color.decode("#686963"));
        removeTeacherB.setForeground(Color.decode("#ffffff"));
        removeTeacherB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(removeTeacherB);



        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }

    private Object[][] convertTeachersToDataArray(ArrayList<Teacher> teachers) {

        Object[][] data = new Object[teachers.size()][6];

        for (int i = 0; i < teachers.size(); i++) {
            Teacher t = teachers.get(i);
            String classesString = t.getTeacherClassList().stream()
                    .map(TeacherClass::getSubjectName)
                    .collect(Collectors.joining(", "));
            String classIDString = t.getTeacherClassList().stream()
                    .map(TeacherClass::getSubjectId)
                    .collect(Collectors.joining(", "));

            data[i][0] = t.getTeacherId();
            data[i][1] = t.getFirstname() + " " + t.getSurname();
            data[i][2] = t.getEmail();
            data[i][3] = classesString;
            data[i][4] = classIDString;
            data[i][5] = t.getDob();
        }
        return data;
    }

    private Object[][] sortByTeacherSurname() {
        ArrayList<Teacher> sortedTeachers = new ArrayList<>(schoolManager.getAllTeachers());
        sortedTeachers.sort(Comparator.comparing(Teacher::getSurname));

        return convertTeachersToDataArray(sortedTeachers);
    }

    private Object[][] sortByDOB() {
        ArrayList<Teacher> sortedTeachers = new ArrayList<>(schoolManager.getAllTeachers());
        sortedTeachers.sort(Comparator.comparing(Teacher::getDob));
        return convertTeachersToDataArray(sortedTeachers);
    }

    private Object[][] sortByEmail() {
        ArrayList<Teacher> sortedTeachers = new ArrayList<>(schoolManager.getAllTeachers());
        sortedTeachers.sort(Comparator.comparing(Teacher::getEmail));

        return convertTeachersToDataArray(sortedTeachers);
    }

    private Object[][] sortByTeacherID() {
        ArrayList<Teacher> sortedTeachers = new ArrayList<>(schoolManager.getAllTeachers());
        sortedTeachers.sort(Comparator.comparing(Teacher::getTeacherId));

        return convertTeachersToDataArray(sortedTeachers);
    }
    private Object[][] sortBySubjectCodesT() {
        ArrayList<Teacher> teacherWSubject = new ArrayList<>();

        for (Teacher t : schoolManager.getAllTeachers()) {
            if (!t.getTeacherClassList().isEmpty()) {
                teacherWSubject.add(t);
            }
        }

        teacherWSubject.sort((s1, s2) -> {
            String subject1Id = s1.getTeacherClassList().getFirst().getSubjectId();
            String subject2Id = s2.getTeacherClassList().getFirst().getSubjectId();
            return subject2Id.compareTo(subject1Id);
        });

        return convertTeachersToDataArray(teacherWSubject);
    }

    private Object[][] sortBySubjectNameT() {
        ArrayList<Teacher> teacherWSubject = new ArrayList<>();

        for (Teacher t : schoolManager.getAllTeachers()) {
            if (!t.getTeacherClassList().isEmpty()) {
                teacherWSubject.add(t);
            }
        }

        teacherWSubject.sort((s1, s2) -> {
            String subject1Name = s1.getTeacherClassList().getFirst().getSubjectName();
            String subject2Name = s2.getTeacherClassList().getFirst().getSubjectName();
            return subject2Name.compareTo(subject1Name);
        });

        return convertTeachersToDataArray(teacherWSubject);
    }



    //TODO modify to work with student objects
    private void setToStudent() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 2;
        colourSelectedScreenButton();
        JLabel outputLabel = new JLabel("Student Management");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Student Accounts:");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 50, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        String[] criteriaOptions = {
                "Surname",
                "Student ID",
                "Academic Year",
                "Pending Subjects",
                "Subject Code",
                "Subject Code (Current Year)",
                "Meeting Cert Requirement",
                "Not Meeting Cert Requirement"
        };

        JComboBox<String> criteriaDropdown = new JComboBox<>(criteriaOptions);
        criteriaDropdown.setFont(new Font("Arial", Font.PLAIN, 16));
        criteriaDropdown.setBounds(800, 50, 250, 50);
        mainPanel.add(criteriaDropdown);



        int numStudents = schoolManager.getAllStudents().size();

        Object[][] data = new Object[numStudents][8];

        for (int i = 0; i < numStudents; i++) {
            Student s = schoolManager.getAllStudents().get(i);
            String subjectsString = s.getSubjects().stream()
                    .map(Subject::getSubject_name)
                    .collect(Collectors.joining(", "));
            String subjectsIDString = s.getSubjects().stream()
                    .map(Subject::getSubject_id)
                    .collect(Collectors.joining(", "));

            String subjectsPendingString = s.getSubjects().stream()
                    .filter(subject -> subject.isPending())
                    .map(Subject::getSubject_name)
                    .collect(Collectors.joining(", "));

            data[i][0] = s.getFirstname() + " " + s.getSurname();
            data[i][1] = s.getStudentID();
            data[i][2] = subjectsString;
            data[i][3] = subjectsIDString;
            data[i][4] = subjectsPendingString;
            data[i][5] = s.getEmail();
            data[i][6] = s.getEarnedCertificate();
            data[i][7] = s.getSchoolYear();
        }

        String[] columnNames = {"Name","Student ID", "Subjects", "Subject ID's", "Pending Subject(s)", "Email", "Certificate Qualified", "Academic Year"};

        int heightT = (mainPanel.getHeight() / 5) * 3;

        JTable table = new JTable(data, columnNames);
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        table.setBounds(25, 120, 1100, heightT);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(25, 120, 1100, heightT);
        mainPanel.add(tableScrollPane);


        criteriaDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedCriteria = (String) criteriaDropdown.getSelectedItem();

                // Filter data based on criteria (mock implementation for now)
                Object[][] filteredData = {};
                switch (selectedCriteria) {

                    case "Surname":
                        filteredData = sortBySurname(); // Example filter
                        break;
                    case "Student ID":
                        filteredData = sortByStudentID(); // Example filter
                        break;
                    case "Academic Year":
                        filteredData = sortByAcademicYear(); // Example filter
                        break;
                    case "Pending Subjects":
                        filteredData = sortByPendingSubjects(); // Example filter
                        break;
                    case "Subject Code":
                        filteredData = sortBySubjectCodes(); // Example filter
                        break;
                    case "Subject Code (Current Year)":
                        filteredData = filterByCurrentYear(2024); // Example filter
                        break;
                    case "Meeting Cert Requirement":
                        filteredData = filterByCertRequirement(true);
                        break;
                    case "Not Meeting Cert Requirement":
                        filteredData = filterByCertRequirement(false);
                        break;


                    default:
                        filteredData = new Object[0][columnNames.length];
                }

                table.setModel(new javax.swing.table.DefaultTableModel(filteredData, columnNames));
            }
        });


        viewStudentCurrB = new JButton("View Student's Curriculum");
        viewStudentCurrB.setBounds(25, 175 + heightT, 300,50);
        viewStudentCurrB.setFont(new Font("Inter", Font.PLAIN, 18));
        viewStudentCurrB.setOpaque(true);
        viewStudentCurrB.setBackground(Color.decode("#686963"));
        viewStudentCurrB.setForeground(Color.decode("#ffffff"));
        viewStudentCurrB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(viewStudentCurrB);

        notifyStudentsB = new JButton("Send Reminder to Complete Curriculum");
        notifyStudentsB.setBounds(335,heightT + 175, 250,50);
        notifyStudentsB.setFont(new Font("Inter", Font.PLAIN, 15));
        notifyStudentsB.setOpaque(true);
        notifyStudentsB.setBackground(Color.decode("#686963"));
        notifyStudentsB.setForeground(Color.decode("#ffffff"));
        notifyStudentsB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(notifyStudentsB);

        addStudentB = new JButton("Add New Student Account");
        addStudentB.setBounds(595,heightT + 175, 250,50);
        addStudentB.setFont(new Font("Inter", Font.PLAIN, 18));
        addStudentB.setOpaque(true);
        addStudentB.setBackground(Color.decode("#686963"));
        addStudentB.setForeground(Color.decode("#ffffff"));
        addStudentB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(addStudentB);

        removeStudentB = new JButton("Remove Student Account");
        removeStudentB.setBounds(855,heightT + 175, 275,50);
        removeStudentB.setFont(new Font("Inter", Font.PLAIN, 18));
        removeStudentB.setOpaque(true);
        removeStudentB.setBackground(Color.decode("#686963"));
        removeStudentB.setForeground(Color.decode("#ffffff"));
        removeStudentB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(removeStudentB);




        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }

    private Object[][] convertStudentsToDataArray(ArrayList<Student> students) {

        Object[][] data = new Object[students.size()][8];

        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            String subjectsString = s.getSubjects().stream()
                    .map(Subject::getSubject_name)
                    .collect(Collectors.joining(", "));
            String subjectsIDString = s.getSubjects().stream()
                    .map(Subject::getSubject_id)
                    .collect(Collectors.joining(", "));

            String subjectsPendingString = s.getSubjects().stream()
                    .filter(subject -> subject.isPending())
                    .map(Subject::getSubject_name)
                    .collect(Collectors.joining(", "));

            data[i][0] = s.getFirstname() + " " + s.getSurname();
            data[i][1] = s.getStudentID();
            data[i][2] = subjectsString;
            data[i][3] = subjectsIDString;
            data[i][4] = subjectsPendingString;
            data[i][5] = s.getEmail();
            data[i][6] = s.getEarnedCertificate();
            data[i][7] = s.getSchoolYear();
        }

        return data;
    }


    //SORTING AND FILTERING HELPER FUNCTIONS:
    private Object[][] sortBySurname() {
        ArrayList<Student> sortedStudents = new ArrayList<>(schoolManager.getAllStudents());
        sortedStudents.sort(Comparator.comparing(Student::getSurname));

        return convertStudentsToDataArray(sortedStudents);
    }



    private Object[][] sortByAcademicYear() {
        ArrayList<Student> sortedStudents = new ArrayList<>(schoolManager.getAllStudents());
        sortedStudents.sort(Comparator.comparing(Student::getSchoolYear));

        return convertStudentsToDataArray(sortedStudents);
    }

    private Object[][] sortByStudentID() {
        ArrayList<Student> sortedStudents = new ArrayList<>(schoolManager.getAllStudents());
        sortedStudents.sort(Comparator.comparing(Student::getStudentID));

        return convertStudentsToDataArray(sortedStudents);
    }

    private Object[][] sortByPendingSubjects() {
        ArrayList<Student> studentsWithPendingSubjects = new ArrayList<>();
        for (Student s : schoolManager.getAllStudents()) {
            if (!s.getPendingSubjects().isEmpty()) {
                studentsWithPendingSubjects.add(s);
            }
        }

        return convertStudentsToDataArray(studentsWithPendingSubjects);
    }

    private Object[][] sortBySubjectCodes() {
        ArrayList<Student> studentsWithSubject = new ArrayList<>();

        for (Student s : schoolManager.getAllStudents()) {
            if (!s.getSubjects().isEmpty()) {
                studentsWithSubject.add(s);
            }
        }

        studentsWithSubject.sort((s1, s2) -> {
            String subject1Name = s1.getSubjects().getFirst().getSubject_name();
            String subject2Name = s2.getSubjects().getFirst().getSubject_name();
            return subject2Name.compareTo(subject1Name);
        });

        return convertStudentsToDataArray(studentsWithSubject);
    }


    private Object[][] filterByCurrentYear(int currentYear) {
        ArrayList<Student> studentsWithCurrentYearSubject = new ArrayList<>();

        for (Student s : schoolManager.getAllStudents()) {
            if (Objects.equals(s.getSchoolYear(), String.valueOf(currentYear))) {  // Assuming Subject has a method getAcademicYear()
                studentsWithCurrentYearSubject.add(s);
                break;
            }
        }

        return convertStudentsToDataArray(studentsWithCurrentYearSubject);
    }


    private Object[][] filterByCertRequirement(boolean meetsRequirement) {
        ArrayList<Student> studentsByCert = new ArrayList<>();

        for (Student s : schoolManager.getAllStudents()) {
            if (meetsRequirement == s.getEarnedCertificate()) {
                studentsByCert.add(s);
            }
        }

        return convertStudentsToDataArray(studentsByCert);
    }










    private void setToCurriculum() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 3;
        colourSelectedScreenButton();
        JLabel outputLabel = new JLabel("Curriculum Management");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);
        // Subject s = new Subject(ID,CORE,NAME,MAX MARK,PASS MARK, SCHOOL ID) + no of students
        outputLabel = new JLabel("All subjects:");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 50, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        String[] criteriaOptions = {
                "Name",
                "Subject ID",
                "Teachers",
                "Maximum Possible Marks",
                "Pass Mark",
                "Current Number of Students",
                "Number of Exams",
                "Core Subject",
                "Optional Subject",
        };

        JComboBox<String> criteriaDropdown = new JComboBox<>(criteriaOptions);
        criteriaDropdown.setFont(new Font("Arial", Font.PLAIN, 16));
        criteriaDropdown.setBounds(800, 50, 250, 50);
        mainPanel.add(criteriaDropdown);



        int numSubjects = schoolManager.getAllSubjects().size();

        Object[][] data = new Object[numSubjects][8];

        for (int i = 0; i < numSubjects; i++) {
            Subject s = schoolManager.getAllSubjects().get(i);

            //TODO change student to have certificate and subjects Pending
            data[i][0] = s.getSubject_name();
            data[i][1] = s.getSubject_id();
            data[i][2] = "TBD"; //TODO CHANGE TO TEACHERS
            data[i][3] = s.getMax_marks();
            data[i][4] = s.getPass_marks();
            data[i][5] = "TBD"; //TODO calculate no. of students
            data[i][6] = "TBD"; //TODO get number of exams from exam series
            data[i][7] = s.isCore_subject() ? "Core" : "Optional";

        }

        String[] columnNames = {"Name","Subject ID", "Teachers", "Max Mark Possible", "Pass Mark", "Number of Students", "Number of Exams", "Mandatory Subject"};

        int heightT = (mainPanel.getHeight() / 5) * 3;

        JTable table = new JTable(data, columnNames);
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        table.setBounds(25, 120, 1100, heightT);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(25, 120, 1100, heightT);
        mainPanel.add(tableScrollPane);


        criteriaDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedCriteria = (String) criteriaDropdown.getSelectedItem();

                // Filter data based on criteria (mock implementation for now)
                Object[][] filteredData = {};
                switch (selectedCriteria) {

                    case "Name":
                        filteredData = arrangeBySubjectName(); // Example filter
                        break;
                    case "Subject ID":
                        filteredData = arrangeBySubjectID(); // Example filter
                        break;
                    case "Teachers":
                        //  filteredData = arrangeByTeacherName(); // Example filter
                        break;
                    case "Maximum Possible Marks":
                        filteredData = arrangeByMaxMark(); // Example filter
                        break;
                    case "Pass Mark":
                        filteredData = arrangeByPassMark(); // Example filter
                        break;
                    case "Current Number of Students":
                        //  filteredData = arrangeByCurrentNumStudents(); // Example filter
                        break;
                    case "Number of Exams":
                        //  filteredData = arrangeByNumExams;
                        break;
                    case "Core Subject":
                        filteredData = filterByCoreSubject(true);
                        break;
                    case "Optional Subject":
                        filteredData = filterByCoreSubject(false);
                        break;


                    default:
                        filteredData = new Object[0][columnNames.length];
                }

                table.setModel(new javax.swing.table.DefaultTableModel(filteredData, columnNames));
            }
        });


        createNewSubB = new JButton("Create New Subject");
        createNewSubB.setBounds(25, 175 + heightT, 300,50);
        createNewSubB.setFont(new Font("Inter", Font.PLAIN, 18));
        createNewSubB.setOpaque(true);
        createNewSubB.setBackground(Color.decode("#686963"));
        createNewSubB.setForeground(Color.decode("#ffffff"));
        createNewSubB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(createNewSubB);

        editSubB = new JButton("Edit Existing Subject");
        editSubB.setBounds(335,heightT + 175, 250,50);
        editSubB.setFont(new Font("Inter", Font.PLAIN, 18));
        editSubB.setOpaque(true);
        editSubB.setBackground(Color.decode("#686963"));
        editSubB.setForeground(Color.decode("#ffffff"));
        editSubB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(editSubB);

        removeSubB = new JButton("Remove Existing Subject");
        removeSubB.setBounds(595,heightT + 175, 250,50);
        removeSubB.setFont(new Font("Inter", Font.PLAIN, 18));
        removeSubB.setOpaque(true);
        removeSubB.setBackground(Color.decode("#686963"));
        removeSubB.setForeground(Color.decode("#ffffff"));
        removeSubB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(removeSubB);




        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();

    }
    private Object[][] arrangeBySubjectName() {
        ArrayList<Subject> subjects = new ArrayList<>(schoolManager.getAllSubjects());
        subjects.sort(Comparator.comparing(Subject::getSubject_name));
        return convertSubjectsToDataArray(subjects);
    }

    private Object[][] arrangeBySubjectID() {
        ArrayList<Subject> subjects = new ArrayList<>(schoolManager.getAllSubjects());
        subjects.sort(Comparator.comparingInt(subject -> Integer.parseInt(subject.getSubject_id())));
        return convertSubjectsToDataArray(subjects);
    }

    private Object[][] arrangeByMaxMark() {
        ArrayList<Subject> subjects = new ArrayList<>(schoolManager.getAllSubjects());
        subjects.sort((s1, s2) -> Integer.compare( Integer.parseInt(s2.getMax_marks()), Integer.parseInt(s1.getMax_marks())));
        return convertSubjectsToDataArray(subjects);
    }

    private Object[][] arrangeByPassMark() {
        ArrayList<Subject> subjects = new ArrayList<>(schoolManager.getAllSubjects());
        subjects.sort((s1, s2) -> Integer.compare(Integer.parseInt(s2.getPass_marks()), Integer.parseInt(s1.getPass_marks())));
        return convertSubjectsToDataArray(subjects);
    }
    private Object[][] filterByCoreSubject(boolean isCore) {
        ArrayList<Subject> filteredSubjects = new ArrayList<>();
        for (Subject subject : schoolManager.getAllSubjects()) {
            if (subject.isCore_subject() == isCore) {
                filteredSubjects.add(subject);
            }
        }
        return convertSubjectsToDataArray(filteredSubjects);
    }

    //TODO
    /*
    private Object[][] arrangeByTeacherName() {
        ArrayList<Subject> subjects = new ArrayList<>(schoolManager.getAllSubjects());
        subjects.sort(Comparator.comparing(subject -> {
            List<Teacher> teachers = subject.getTeachers();
            return teachers.isEmpty() ? "" : teachers.get(0).getFirstname() + " " + teachers.get(0).getSurname();
        }));
        return convertSubjectsToDataArray(subjects);
    }

     */

    //TODO
    /*
    private Object[][] arrangeByCurrentNumStudents() {
        ArrayList<Subject> subjects = new ArrayList<>(schoolManager.getAllSubjects());
        subjects.sort((s1, s2) -> Integer.compare(s2.getCurrentStudents(), s1.getCurrentStudents()));
        return convertSubjectsToDataArray(subjects);
    }

     */

    //TODO
    /*
    private Object[][] arrangeByNumExams() {
        ArrayList<Subject> subjects = new ArrayList<>(schoolManager.getAllSubjects());
        subjects.sort((s1, s2) -> Integer.compare(s2.getNumberOfExams(), s1.getNumberOfExams()));
        return convertSubjectsToDataArray(subjects);
    }

     */
    private Object[][] convertSubjectsToDataArray(ArrayList<Subject> subjects) {
        Object[][] data = new Object[subjects.size()][8];
        for (int i = 0; i < subjects.size(); i++) {
            Subject subject = subjects.get(i);
            data[i][0] = subject.getSubject_name();
            data[i][1] = subject.getSubject_id();
            data[i][2] = "TBD";
            data[i][3] = subject.getMax_marks();
            data[i][4] = subject.getPass_marks();
            data[i][5] = "TBD";
            data[i][6] = "TBD";
            data[i][7] = subject.isCore_subject() ? "Core" : "Optional";
        }
        return data;
    }

    private void setToYear() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 4;
        colourSelectedScreenButton();
        JLabel outputLabel = new JLabel("Academic Year Management: ");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 250, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Students in Each Year:");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 50, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        int firstYears = 0;
        int secondYears = 0;
        int thirdYears = 0;
        int fourthYears = 0;
        int fifthYears = 0;
        int sixthYears = 0;

        for (Student s : schoolManager.allStudents) {
            switch (s.getSchoolYear()) {
                case "1":
                    firstYears++;
                    break;
                case "2":
                    secondYears++;
                    break;
                case "3":
                    thirdYears++;
                    break;
                case "4":
                    fourthYears++;
                    break;
                case "5":
                    fifthYears++;
                    break;
                case "6":
                    sixthYears++;
                    break;
                default:
                    break;
            }
        }


        outputLabel = new JLabel("First Years: " + firstYears);
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 300, 150, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Second Years: " + secondYears);
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 300, 250, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Third Years: " + thirdYears);
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 300, 350, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Fourth Years: " + fourthYears);
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 50, 150, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Fifth Years: " + fifthYears);
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 50, 250, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Sixth Years: " + sixthYears);
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 50, 350, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        editSubB = new JButton("Progress to Next Year");
        editSubB.setBounds(25, 575, 250, 50);
        editSubB.setFont(new Font("Inter", Font.PLAIN, 18));
        editSubB.setOpaque(true);
        editSubB.setBackground(Color.decode("#686963"));
        editSubB.setForeground(Color.decode("#ffffff"));
        editSubB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(editSubB);

        editSubB = new JButton("Revert to Previous Year");
        editSubB.setBounds(300, 575, 250, 50);
        editSubB.setFont(new Font("Inter", Font.PLAIN, 18));
        editSubB.setOpaque(true);
        editSubB.setBackground(Color.decode("#686963"));
        editSubB.setForeground(Color.decode("#ffffff"));
        editSubB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(editSubB);



        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }

    private void setToExam() {
        mainPanel.setLayout(null);
        clearMainPanel();
        currentScreen = 5;
        colourSelectedScreenButton();
        JLabel outputLabel = new JLabel("Exam Management");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 0, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.BOLD, 30));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Exam Details:");
        outputLabel.setBounds(mainPanel.getWidth() / 2 - 200, 50, 500, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 25));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);


        int numSubjects = schoolManager.getAllSubjects().size();

        Object[][] data = new Object[numSubjects][5];

        for (int i = 0; i < numSubjects; i++) {
            Subject s = schoolManager.getAllSubjects().get(i);

            //TODO change student to have certificate and subjects Pending
            data[i][0] = s.getSubject_name();
            data[i][1] = s.getSubject_id();
            data[i][2] = s.getPass_marks();
            data[i][3] = s.getMax_marks();
            data[i][4] = "3"; //TBD GET EXAM COUNT

        }


        String[] columnNames = {"Name","Subject ID", "Pass Mark", "Maximum Marks Possible", "Number of Exams"};

        int heightT = (mainPanel.getHeight() / 5) * 3;

        JTable table = new JTable(data, columnNames);
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        table.setBounds(25, 120, 1100, 250);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(25, 120, 1100, 250);
        mainPanel.add(tableScrollPane);

        outputLabel = new JLabel("Minimum amount of optional subjects needed: " + schoolManager.getMinOptional());
        outputLabel.setBounds(25, 340, 800, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Maximum amount of optional subjects needed: " + schoolManager.getMaxOptional());
        outputLabel.setBounds(25, 380, 800, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);

        outputLabel = new JLabel("Subjects passed to earn certificate: " + schoolManager.getSubjectsPassedReq());
        outputLabel.setBounds(25, 420, 800, 100);
        outputLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        outputLabel.setForeground(Color.decode("#686963"));
        mainPanel.add(outputLabel);


        setExamCountB = new JButton("Set Exam Count");
        setExamCountB.setBounds(25, 520, 300,50);
        setExamCountB.setFont(new Font("Inter", Font.PLAIN, 18));
        setExamCountB.setOpaque(true);
        setExamCountB.setBackground(Color.decode("#686963"));
        setExamCountB.setForeground(Color.decode("#ffffff"));
        setExamCountB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(setExamCountB);

        changePassB = new JButton("Change Pass Mark");
        changePassB.setBounds(350,520, 300,50);
        changePassB.setFont(new Font("Inter", Font.PLAIN, 18));
        changePassB.setOpaque(true);
        changePassB.setBackground(Color.decode("#686963"));
        changePassB.setForeground(Color.decode("#ffffff"));
        changePassB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(changePassB);

        changeMaxB = new JButton("Change Maximum Mark");
        changeMaxB.setBounds(675,520, 300,50);
        changeMaxB.setFont(new Font("Inter", Font.PLAIN, 18));
        changeMaxB.setOpaque(true);
        changeMaxB.setBackground(Color.decode("#686963"));
        changeMaxB.setForeground(Color.decode("#ffffff"));
        changeMaxB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(changeMaxB);

        setMaxOpSubjectsB = new JButton("Set Maximum Optional Subjects");
        setMaxOpSubjectsB.setBounds(25, 575, 300, 50);
        setMaxOpSubjectsB.setFont(new Font("Inter", Font.PLAIN, 18));
        setMaxOpSubjectsB.setOpaque(true);
        setMaxOpSubjectsB.setBackground(Color.decode("#686963"));
        setMaxOpSubjectsB.setForeground(Color.decode("#ffffff"));
        setMaxOpSubjectsB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(setMaxOpSubjectsB);

        setMinOpSubjectsB = new JButton("Set Minimum Optional Subjects");
        setMinOpSubjectsB.setBounds(350, 575, 300, 50);
        setMinOpSubjectsB.setFont(new Font("Inter", Font.PLAIN, 18));
        setMinOpSubjectsB.setOpaque(true);
        setMinOpSubjectsB.setBackground(Color.decode("#686963"));
        setMinOpSubjectsB.setForeground(Color.decode("#ffffff"));
        setMinOpSubjectsB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(setMinOpSubjectsB);

        setReqSB = new JButton("Set Required Subjects to Pass");
        setReqSB.setBounds(675, 575, 300, 50);
        setReqSB.setFont(new Font("Inter", Font.PLAIN, 18));
        setReqSB.setOpaque(true);
        setReqSB.setBackground(Color.decode("#686963"));
        setReqSB.setForeground(Color.decode("#ffffff"));
        setReqSB.setBorder(BorderFactory.createLineBorder(Color.decode("#000000"), 2));
        mainPanel.add(setReqSB);




        frame.setVisible(true);
        frame.repaint();
        frame.revalidate();
    }
    protected void colourSelectedScreenButton() {
        JButton[] buttons = {
                overviewB,
                teacherInfoB,
                studentInfoB,
                curriculumInfoB,
                academicYearB,
                examDetailB
        };

        for (JButton button : buttons) {
            button.addActionListener(e -> {

            });
        }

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

    protected void add_buttons(){
        overviewB = new JButton("Overview");
        overviewB.setBounds(25, 150, 250,50);
        overviewB.setFont(new Font("Inter", Font.PLAIN, 20));
        overviewB.setOpaque(true);
        overviewB.setBackground(Color.decode("#686963"));
        overviewB.setForeground(Color.decode("#FFFFFF"));
        overviewB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.add(overviewB);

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

        overviewB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setToOverview();
            }
        });

        teacherInfoB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setToTeacher();
            }
        });
        studentInfoB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setToStudent();
            }
        });

        curriculumInfoB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setToCurriculum();
            }
        });
        academicYearB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setToYear();
            }
        });

        examDetailB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setToExam();
            }
        });
    }



    private void clearMainPanel(){

        mainPanel.removeAll(); // Clear all components
        mainPanel.revalidate(); // Refresh layout
        mainPanel.repaint(); // Repaint the panel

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

    public JButton getOverviewB() {
        return overviewB;
    }

    public void setOverviewB(JButton overviewB) {
        this.overviewB = overviewB;
    }

    public JButton getTeacherInfoB() {
        return teacherInfoB;
    }

    public void setTeacherInfoB(JButton teacherInfoB) {
        this.teacherInfoB = teacherInfoB;
    }

    public JButton getStudentInfoB() {
        return studentInfoB;
    }

    public void setStudentInfoB(JButton studentInfoB) {
        this.studentInfoB = studentInfoB;
    }

    public JButton getCurriculumInfoB() {
        return curriculumInfoB;
    }

    public void setCurriculumInfoB(JButton curriculumInfoB) {
        this.curriculumInfoB = curriculumInfoB;
    }

    public JButton getAcademicYearB() {
        return academicYearB;
    }

    public void setAcademicYearB(JButton academicYearB) {
        this.academicYearB = academicYearB;
    }

    public JButton getExamDetailB() {
        return examDetailB;
    }

    public void setExamDetailB(JButton examDetailB) {
        this.examDetailB = examDetailB;
    }

    public JButton getResetAllPasswords() {
        return resetAllPasswords;
    }

    public void setResetAllPasswords(JButton resetAllPasswords) {
        this.resetAllPasswords = resetAllPasswords;
    }

    public JButton getViewDetailsCurrPend() {
        return viewDetailsCurrPend;
    }

    public void setViewDetailsCurrPend(JButton viewDetailsCurrPend) {
        this.viewDetailsCurrPend = viewDetailsCurrPend;
    }

    public JButton getCreateNewTeacherB() {
        return createNewTeacherB;
    }

    public void setCreateNewTeacherB(JButton createNewTeacherB) {
        this.createNewTeacherB = createNewTeacherB;
    }

    public JButton getAssignTeacherToSubjectB() {
        return assignTeacherToSubjectB;
    }

    public void setAssignTeacherToSubjectB(JButton assignTeacherToSubjectB) {
        this.assignTeacherToSubjectB = assignTeacherToSubjectB;
    }

    public JButton getRemoveTeacherB() {
        return removeTeacherB;
    }

    public void setRemoveTeacherB(JButton removeTeacherB) {
        this.removeTeacherB = removeTeacherB;
    }

    public JButton getRemoveTeacherSubjectB() {
        return removeTeacherSubjectB;
    }

    public void setRemoveTeacherSubjectB(JButton removeTeacherSubjectB) {
        this.removeTeacherSubjectB = removeTeacherSubjectB;
    }

    public JButton getViewStudentCurrB() {
        return viewStudentCurrB;
    }

    public void setViewStudentCurrB(JButton viewStudentCurrB) {
        this.viewStudentCurrB = viewStudentCurrB;
    }

    public JButton getAddStudentB() {
        return addStudentB;
    }

    public void setAddStudentB(JButton addStudentB) {
        this.addStudentB = addStudentB;
    }

    public JButton getRemoveStudentB() {
        return removeStudentB;
    }

    public void setRemoveStudentB(JButton removeStudentB) {
        this.removeStudentB = removeStudentB;
    }

    public JButton getNotifyStudentsB() {
        return notifyStudentsB;
    }

    public void setNotifyStudentsB(JButton notifyStudentsB) {
        this.notifyStudentsB = notifyStudentsB;
    }

    public JButton getCreateNewSubB() {
        return createNewSubB;
    }

    public void setCreateNewSubB(JButton createNewSubB) {
        this.createNewSubB = createNewSubB;
    }

    public JButton getEditSubB() {
        return editSubB;
    }

    public void setEditSubB(JButton editSubB) {
        this.editSubB = editSubB;
    }

    public JButton getRemoveSubB() {
        return removeSubB;
    }

    public void setRemoveSubB(JButton removeSubB) {
        this.removeSubB = removeSubB;
    }

    public JButton getSetExamCountB() {
        return setExamCountB;
    }

    public void setSetExamCountB(JButton setExamCountB) {
        this.setExamCountB = setExamCountB;
    }

    public JButton getChangePassB() {
        return changePassB;
    }

    public void setChangePassB(JButton changePassB) {
        this.changePassB = changePassB;
    }

    public JButton getChangeMaxB() {
        return changeMaxB;
    }

    public void setChangeMaxB(JButton changeMaxB) {
        this.changeMaxB = changeMaxB;
    }

    public JButton getSetMaxOpSubjectsB() {
        return setMaxOpSubjectsB;
    }

    public void setSetMaxOpSubjectsB(JButton setMaxOpSubjectsB) {
        this.setMaxOpSubjectsB = setMaxOpSubjectsB;
    }

    public JButton getSetMinOpSubjectsB() {
        return setMinOpSubjectsB;
    }

    public void setSetMinOpSubjectsB(JButton setMinOpSubjectsB) {
        this.setMinOpSubjectsB = setMinOpSubjectsB;
    }

    public JButton getSetReqSB() {
        return setReqSB;
    }

    public void setSetReqSB(JButton setReqSB) {
        this.setReqSB = setReqSB;
    }
}