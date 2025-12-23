package sample;

public class StudentSeat {
    private Integer rollNo;
    private String studentName;
    private String roomNo;
    private Integer seatNo;
    private Integer row;
    private Integer column;

    // Constructor
    public StudentSeat(Integer rollNo, String studentName, String roomNo, Integer seatNo, Integer row, Integer column) {
        this.rollNo = rollNo;
        this.studentName = studentName;
        this.roomNo = roomNo;
        this.seatNo = seatNo;
        this.row = row;
        this.column = column;
    }

    // Getters
    public Integer getRollNo() { return rollNo; }
    public String getStudentName() { return studentName; }
    public String getRoomNo() { return roomNo; }
    public Integer getSeatNo() { return seatNo; }
    public Integer getRow() { return row; }
    public Integer getColumn() { return column; }

    // Setters
    public void setRollNo(Integer rollNo) { this.rollNo = rollNo; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public void setSeatNo(Integer seatNo) { this.seatNo = seatNo; }
    public void setRow(Integer row) { this.row = row; }
    public void setColumn(Integer column) { this.column = column; }
}
