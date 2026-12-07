package ScheduleTask;
public class Class {
    String classCode;
    String subjectName;
    String time;
    public Class(String classCode, String subjectName, String time) {
        this.classCode = classCode;
        this.subjectName = subjectName;
        this.time = time;
    }
    @Override
    public String toString() {
        return classCode + " | " + subjectName + " | " + time;
    }
}
