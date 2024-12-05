import java.util.ArrayList;

public class Admin {
    private String userId;
    private ArrayList<SchoolManager> schools; // List of all schools
    private ArrayList<SchoolManager> approvedSchools; // List of approved schools
    private ArrayList<SchoolManager> pendingSchools; // List of pending schools

    // Constructor that accepts existing lists
    public Admin(String userid, ArrayList<SchoolManager> schools,
                 ArrayList<SchoolManager> approvedSchools, ArrayList<SchoolManager> pendingSchools) {
        this.userId = userId;
        this.schools = schools;
        this.approvedSchools = approvedSchools;
        this.pendingSchools = pendingSchools;
    }

    // Method to add a new school
    public void addSchool(SchoolManager school) {
        schools.add(school);
        pendingSchools.add(school); // New schools start as pending
    }

    // Method to approve a school
    public void approveSchool(SchoolManager school) {
        if (pendingSchools.contains(school)) {
            pendingSchools.remove(school);
            approvedSchools.add(school);
        }
    }

    // Method to get all schools
    public ArrayList<SchoolManager> getAllSchools() {
        return schools;
    }

    // Method to get approved schools
    public ArrayList<SchoolManager> getApprovedSchools() {
        return approvedSchools;
    }

    // Method to get pending schools
    public ArrayList<SchoolManager> getPendingSchools() {
        return pendingSchools;
    }
}