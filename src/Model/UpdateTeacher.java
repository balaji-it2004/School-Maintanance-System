package Model;

public class UpdateTeacher {

    private String teacherId;
    private String name;
    private String standardClass;
    private String email;
    private String address;

    // Default constructor
    public UpdateTeacher() {}

    // Parameterized constructor
    public UpdateTeacher(String teacherId, String name, String standardClass, String email, String address) {
        this.teacherId = teacherId;
        this.name = name;
        this.standardClass = standardClass;
        this.email = email;
        this.address = address;
    }

    // Getters and Setters
    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStandardClass() {
        return standardClass;
    }

    public void setStandardClass(String standardClass) {
        this.standardClass = standardClass;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
