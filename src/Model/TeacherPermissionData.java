package Model;

import java.time.LocalDateTime;

public class TeacherPermissionData {
    private int requestId;
    private String teacherEmail;
    private String title;
    private String description;
    private String status;
    private LocalDateTime requestDate;

    public TeacherPermissionData() {}

    public TeacherPermissionData(String teacherEmail, String title, String description) {
        this.teacherEmail = teacherEmail;
        this.title = title;
        this.description = description;
        this.status = "PENDING"; // default
    }

    // Getters and Setters
    public int getRequestId() { return requestId; }
    public void setRequestId(int requestId) { this.requestId = requestId; }

    public String getTeacherEmail() { return teacherEmail; }
    public void setTeacherEmail(String teacherEmail) { this.teacherEmail = teacherEmail; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDateTime requestDate) { this.requestDate = requestDate; }
}
