package Model;

import javafx.beans.property.*;

public class ViewStudentMarks {

    private StringProperty studentId = new SimpleStringProperty();
    private StringProperty studentName = new SimpleStringProperty();
    private StringProperty group = new SimpleStringProperty();

    private IntegerProperty tamil = new SimpleIntegerProperty(0);
    private IntegerProperty english = new SimpleIntegerProperty(0);
    private IntegerProperty maths = new SimpleIntegerProperty(0);
    private IntegerProperty science = new SimpleIntegerProperty(0);
    private IntegerProperty social = new SimpleIntegerProperty(0);
    private IntegerProperty physics = new SimpleIntegerProperty(0);
    private IntegerProperty chemistry = new SimpleIntegerProperty(0);
    private IntegerProperty computerScience = new SimpleIntegerProperty(0);
    private IntegerProperty biology = new SimpleIntegerProperty(0);

    private IntegerProperty totalMarks = new SimpleIntegerProperty(0);
    private StringProperty grade = new SimpleStringProperty("");
    private StringProperty resultStatus = new SimpleStringProperty("");

    // Constructors
    public ViewStudentMarks() {}

    public ViewStudentMarks(String studentId, String studentName) {
        this.studentId.set(studentId);
        this.studentName.set(studentName);
    }

    // Getters & Setters
    public StringProperty studentIdProperty() { return studentId; }
    public StringProperty studentNameProperty() { return studentName; }
    public StringProperty groupProperty() { return group; }

    public IntegerProperty tamilProperty() { return tamil; }
    public IntegerProperty englishProperty() { return english; }
    public IntegerProperty mathsProperty() { return maths; }
    public IntegerProperty scienceProperty() { return science; }
    public IntegerProperty socialProperty() { return social; }
    public IntegerProperty physicsProperty() { return physics; }
    public IntegerProperty chemistryProperty() { return chemistry; }
    public IntegerProperty computerScienceProperty() { return computerScience; }
    public IntegerProperty biologyProperty() { return biology; }

    public IntegerProperty totalMarksProperty() { return totalMarks; }
    public StringProperty gradeProperty() { return grade; }
    public StringProperty resultStatusProperty() { return resultStatus; }

    // Dynamic subject getter
    public IntegerProperty getSubjectProperty(String subject) {
        switch(subject){
            case "Tamil": return tamil;
            case "English": return english;
            case "Maths": return maths;
            case "Science": return science;
            case "Social": return social;
            case "Physics": return physics;
            case "Chemistry": return chemistry;
            case "Computer Science": return computerScience;
            case "Biology": return biology;
            case "Total": return totalMarks;
            default: return new SimpleIntegerProperty(0);
        }
    }

    // Calculate total, grade, result
    public void calculateResult(String standard, String group) {
        int total = 0;
        int countSubjects = 0;

        if(standard.matches("[1-9]|10")){
            total += tamil.get(); countSubjects++;
            total += english.get(); countSubjects++;
            total += maths.get(); countSubjects++;
            total += science.get(); countSubjects++;
            total += social.get(); countSubjects++;
        } else if(standard.matches("11|12")){
            total += tamil.get(); countSubjects++;
            total += english.get(); countSubjects++;
            total += maths.get(); countSubjects++;
            total += physics.get(); countSubjects++;
            total += chemistry.get(); countSubjects++;
            if("CS".equalsIgnoreCase(group)){
                total += computerScience.get(); countSubjects++;
            } else {
                total += biology.get(); countSubjects++;
            }
        }

        totalMarks.set(total);

        double avg = countSubjects>0 ? total*1.0/countSubjects : 0;

        if(avg >= 90) grade.set("A+");
        else if(avg >= 80) grade.set("A");
        else if(avg >= 70) grade.set("B+");
        else if(avg >= 60) grade.set("B");
        else if(avg >= 50) grade.set("C");
        else grade.set("F");

        resultStatus.set(avg >= 50 ? "Pass" : "Fail");
    }
}
