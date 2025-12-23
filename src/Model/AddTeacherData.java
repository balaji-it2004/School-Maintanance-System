package Model;

public class AddTeacherData {
    private String teacherId;
    private String name;
    private String degree;
    private String experienceYears;
    private String birthDate;
    private String email;
    private String joinDate;
    private String standardClass;
    private String address;

    // Constructor — match exactly the controller
    public AddTeacherData(String teacherId, String name, String degree, String experienceYears,
                          String birthDate, String email, String joinDate,
                          String standardClass, String address) {
        this.teacherId = teacherId;
        this.name = name;
        this.degree = degree;
        this.experienceYears = experienceYears;
        this.birthDate = birthDate;
        this.email = email;
        this.joinDate = joinDate;
        this.standardClass = standardClass;
        this.address = address;
    }

    // --- Getters ---
    public String getTeacherId() { return teacherId; }
    public String getName() { return name; }
    public String getDegree() { return degree; }
    public String getExperienceYears() { return experienceYears; }
    public String getBirthDate() { return birthDate; }
    public String getEmail() { return email; }
    public String getJoinDate() { return joinDate; }
    public String getStandardClass() { return standardClass; }
    public String getAddress() { return address; }

    // --- Setters if needed ---
//    public void setTeacherId(String teacherId) { this.teacherId = teacherId; }
//    public void setName(String name) { this.name = name; }
//    public void setDegree(String degree) { this.degree = degree; }
//    public void setExperienceYears(String experienceYears) { this.experienceYears = experienceYears; }
//    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
//    public void setEmail(String email) { this.email = email; }
//    public void setJoinDate(String joinDate) { this.joinDate = joinDate; }
//    public void setStandardClass(String standardClass) { this.standardClass = standardClass; }
//    public void setAddress(String address) { this.address = address; }
}
