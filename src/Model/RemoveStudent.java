package Model;

public class RemoveStudent {

    private String studentId;
    private String studentName;
    private String standard;
    private String section;

    // Full Constructor
    public RemoveStudent(String studentId, String studentName, String standard, String section) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.standard = standard;
        this.section = section;
    }

    // Empty constructor
    public RemoveStudent() {}

    // Getters & Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStandard() {
        return standard;
    }

    public void setStandard(String standard) {
        this.standard = standard;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }
}
