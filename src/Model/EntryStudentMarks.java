package Model;

import javafx.beans.property.*;

import java.util.HashMap;
import java.util.Map;

public class EntryStudentMarks {

    private StringProperty studentId = new SimpleStringProperty();
    private StringProperty studentName = new SimpleStringProperty();
    private StringProperty group = new SimpleStringProperty();

    // Subjects
    private IntegerProperty tamil = new SimpleIntegerProperty(0);
    private IntegerProperty english = new SimpleIntegerProperty(0);
    private IntegerProperty maths = new SimpleIntegerProperty(0);
    private IntegerProperty science = new SimpleIntegerProperty(0);
    private IntegerProperty social = new SimpleIntegerProperty(0);
    private IntegerProperty physics = new SimpleIntegerProperty(0);
    private IntegerProperty chemistry = new SimpleIntegerProperty(0);
    private IntegerProperty computerScience = new SimpleIntegerProperty(0);
    private IntegerProperty biology = new SimpleIntegerProperty(0);

    // Total, Grade, Result
    private IntegerProperty totalMarks = new SimpleIntegerProperty(0);
    private StringProperty grade = new SimpleStringProperty("");
    private StringProperty resultStatus = new SimpleStringProperty("");

    public EntryStudentMarks() {
        // add listeners to recalc total & result automatically
        tamil.addListener((obs, oldVal, newVal) -> calculateResult());
        english.addListener((obs, oldVal, newVal) -> calculateResult());
        maths.addListener((obs, oldVal, newVal) -> calculateResult());
        science.addListener((obs, oldVal, newVal) -> calculateResult());
        social.addListener((obs, oldVal, newVal) -> calculateResult());
        physics.addListener((obs, oldVal, newVal) -> calculateResult());
        chemistry.addListener((obs, oldVal, newVal) -> calculateResult());
        computerScience.addListener((obs, oldVal, newVal) -> calculateResult());
        biology.addListener((obs, oldVal, newVal) -> calculateResult());
    }

    // Properties for TableView binding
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

    // Getters & Setters
    public String getStudentId() { return studentId.get(); }
    public void setStudentId(String id) { studentId.set(id); }

    public String getStudentName() { return studentName.get(); }
    public void setStudentName(String name) { studentName.set(name); }

    public String getGroup() { return group.get(); }
    public void setGroup(String g) { group.set(g); }

    public int getTamil() { return tamil.get(); }
    public void setTamil(int val) { tamil.set(val); }

    public int getEnglish() { return english.get(); }
    public void setEnglish(int val) { english.set(val); }

    public int getMaths() { return maths.get(); }
    public void setMaths(int val) { maths.set(val); }

    public int getScience() { return science.get(); }
    public void setScience(int val) { science.set(val); }

    public int getSocial() { return social.get(); }
    public void setSocial(int val) { social.set(val); }

    public int getPhysics() { return physics.get(); }
    public void setPhysics(int val) { physics.set(val); }

    public int getChemistry() { return chemistry.get(); }
    public void setChemistry(int val) { chemistry.set(val); }

    public int getComputerScience() { return computerScience.get(); }
    public void setComputerScience(int val) { computerScience.set(val); }

    public int getBiology() { return biology.get(); }
    public void setBiology(int val) { biology.set(val); }

    public int getTotalMarks() { return totalMarks.get(); }
    public void setTotalMarks(int val) { totalMarks.set(val); }

    public String getGrade() { return grade.get(); }
    public void setGrade(String g) { grade.set(g); }

    public String getResultStatus() { return resultStatus.get(); }
    public void setResultStatus(String res) { resultStatus.set(res); }

    // Dynamic property getter by subject name (used in controller)
    public IntegerProperty getSubjectProperty(String subject) {
        switch(subject) {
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
    public void calculateResult() {
    // total = sum of all subjects
    int total = tamil.get() + english.get() + maths.get() + science.get() + social.get()
                + physics.get() + chemistry.get() + computerScience.get() + biology.get();
    totalMarks.set(total);

    // Determine relevant subjects based on which marks are >0
    int sum = 0;
    int countSubjects = 0;

    // Only include subjects that are actually used
    if (tamil.get() >= 0) { sum += tamil.get(); countSubjects++; }
    if (english.get() >= 0) { sum += english.get(); countSubjects++; }
    if (maths.get() >= 0) { sum += maths.get(); countSubjects++; }
    if (science.get() >= 0 && science.get() != 0) { sum += science.get(); countSubjects++; }  // For 1-10
    if (social.get() >= 0 && social.get() != 0) { sum += social.get(); countSubjects++; }    // For 1-10
    if (physics.get() >= 0 && physics.get() != 0) { sum += physics.get(); countSubjects++; }  // For 11-12
    if (chemistry.get() >= 0 && chemistry.get() != 0) { sum += chemistry.get(); countSubjects++; }
    if (computerScience.get() >= 0 && computerScience.get() != 0) { sum += computerScience.get(); countSubjects++; }
    if (biology.get() >= 0 && biology.get() != 0) { sum += biology.get(); countSubjects++; }

    double avg = countSubjects > 0 ? sum * 1.0 / countSubjects : 0;

    // Set grade
    if(avg >= 90) grade.set("A+");
    else if(avg >= 80) grade.set("A");
    else if(avg >= 70) grade.set("B+");
    else if(avg >= 60) grade.set("B");
    else if(avg >= 50) grade.set("C");
    else grade.set("F");

    // Set result
    resultStatus.set(avg >= 50 ? "Pass" : "Fail");
}

}
