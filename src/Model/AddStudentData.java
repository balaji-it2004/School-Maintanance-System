package Model;



public class AddStudentData {
    private String studentId;
    private String studentName;
    private String gender;
    private String dob;
    private String bloodGroup;
    private String parentPhone;
    private String email;
    private String address;
    private String currentStandard;
    private String currentSection;
    private String medium;
    private String joiningDate;

    // Constructor
    public AddStudentData(String studentId, String studentName, String gender, String dob,
                          String bloodGroup, String parentPhone, String email, String address,
                          String currentStandard, String currentSection, String medium,
                          String joiningDate) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.gender = gender;
        this.dob = dob;
        this.bloodGroup = bloodGroup;
        this.parentPhone = parentPhone;
        this.email = email;
        this.address = address;
        this.currentStandard = currentStandard;
        this.currentSection = currentSection;
        this.medium = medium;
        this.joiningDate = joiningDate;
    }

    // Default constructor
    public AddStudentData() {
    }

    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getParentPhone() { return parentPhone; }
    public void setParentPhone(String parentPhone) { this.parentPhone = parentPhone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCurrentStandard() { return currentStandard; }
    public void setCurrentStandard(String currentStandard) { this.currentStandard = currentStandard; }

    public String getCurrentSection() { return currentSection; }
    public void setCurrentSection(String currentSection) { this.currentSection = currentSection; }

    public String getMedium() { return medium; }
    public void setMedium(String medium) { this.medium = medium; }

    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }
}
