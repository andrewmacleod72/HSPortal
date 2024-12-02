public class Subject {
    private int subject_id;
    private boolean core_subject, pending;
    private String subject_name;
    private int max_marks;
    private int pass_marks, attendance;
    private String school_id;

    public Subject(int subject_id, boolean core_subject, String subject_name, int max_marks, int pass_marks, String school_id, boolean pending, int attendance){
        this.subject_id = subject_id;
        this.core_subject = core_subject;
        this.subject_name = subject_name;
        this.max_marks = max_marks;
        this.pass_marks = pass_marks;
        this.school_id = school_id;
        this.pending = pending;
        this.attendance = attendance;
    }

    public boolean isPending() {
        return pending;
    }

    public int getAttendance() {
        return attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    public void setPending(boolean pending) {
        this.pending = pending;
    }

    public int getSubject_id() {
        return subject_id;
    }

    public void setSubject_id(int subject_id) {
        this.subject_id = subject_id;
    }

    public boolean isCore_subject() {
        return core_subject;
    }

    public void setCore_subject(boolean core_subject) {
        this.core_subject = core_subject;
    }

    public String getSubject_name() {
        return subject_name;
    }

    public void setSubject_name(String subject_name) {
        this.subject_name = subject_name;
    }

    public int getMax_marks() {
        return max_marks;
    }

    public void setMax_marks(int max_marks) {
        this.max_marks = max_marks;
    }

    public int getPass_marks() {
        return pass_marks;
    }

    public void setPass_marks(int pass_marks) {
        this.pass_marks = pass_marks;
    }

    public String getSchool_id() {
        return school_id;
    }

    public void setSchool_id(String school_id) {
        this.school_id = school_id;
    }
}
