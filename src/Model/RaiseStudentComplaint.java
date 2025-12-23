package Model;

public class RaiseStudentComplaint {

    private String complaintId;
    private String studentStandard;
    private String title;
    private String description;
    private String status;

    public RaiseStudentComplaint() {}

    public RaiseStudentComplaint(String complaintId, String studentStandard, String title, String description) {
        this.complaintId = complaintId;
        this.studentStandard = studentStandard;
        this.title = title;
        this.description = description;
        this.status = "PENDING"; // default status
    }

    // Getters and Setters
    public String getComplaintId() { return complaintId; }
    public void setComplaintId(String complaintId) { this.complaintId = complaintId; }

    public String getStudentStandard() { return studentStandard; }
    public void setStudentStandard(String studentStandard) { this.studentStandard = studentStandard; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
