import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String id;
    private String name;
    private final List<Integer> grades;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public Student(String id, String name, List<Integer> grades) {
        this.id = id;
        this.name = name;
        this.grades = new ArrayList<>(grades);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getGrades() {
        return grades;
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    @Override
    public String toString() {
        return "ID: " + id + ", ім'я: " + name + ", оцінки: " + grades;
    }
}
