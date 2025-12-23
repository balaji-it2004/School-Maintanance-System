package sample;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;

import java.util.HashMap;
import java.util.Map;

public class StudentMarkRow {

    private final IntegerProperty rollNo = new SimpleIntegerProperty();
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty examName = new SimpleStringProperty("");

    // Map to store marks per subject
    private final Map<String, IntegerProperty> marks = new HashMap<>();

    public StudentMarkRow(int rollNo, String name) {
        this.rollNo.set(rollNo);
        this.name.set(name);
    }

    // Roll & Name properties
    public IntegerProperty rollNoProperty() { return rollNo; }
    public StringProperty nameProperty() { return name; }

    // Exam Name property
    public StringProperty examNameProperty() { return examName; }
    public void setExamName(String exam) { this.examName.set(exam); }

    // Subject mark property
    public IntegerProperty getMarkProperty(String subject) {
        return marks.computeIfAbsent(subject, k -> new SimpleIntegerProperty(0));
    }

    public void setMark(String subject, int value) {
        getMarkProperty(subject).set(value);
    }

    // Total marks property
    public IntegerProperty totalProperty() {
        int total = marks.values().stream().mapToInt(IntegerProperty::get).sum();
        return new SimpleIntegerProperty(total);
    }

    // Convenience getters
    public int getRollNo() { return rollNo.get(); }
    public String getName() { return name.get(); }
}
