package Model;

public class ViewStudent {

    private String studentId;
    private String studentName;
    private String gender;
    private String dob;
    private String bloodGroup;
    private String parentPhone;
    private String email;
    private String address;
    private String standard;
    private String section;
    private String medium;
    private String joiningDate;

    // Constructor
    public ViewStudent(String studentId, String studentName, String gender, String dob, String bloodGroup,
                       String parentPhone, String email, String address, String standard, String section,
                       String medium, String joiningDate) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.gender = gender;
        this.dob = dob;
        this.bloodGroup = bloodGroup;
        this.parentPhone = parentPhone;
        this.email = email;
        this.address = address;
        this.standard = standard;
        this.section = section;
        this.medium = medium;
        this.joiningDate = joiningDate;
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

    public String getStandard() { return standard; }
    public void setStandard(String standard) { this.standard = standard; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    public String getMedium() { return medium; }
    public void setMedium(String medium) { this.medium = medium; }

    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }
}
