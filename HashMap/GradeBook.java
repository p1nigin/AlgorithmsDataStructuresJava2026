import java.util.HashMap;
import java.util.Map;

public class GradeBook {
    private final Map<String, Student> students = new HashMap<>();

    // додавання студента; false, якщо такий ID уже існує
    public boolean addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            return false;
        }
        students.put(student.getId(), student);
        return true;
    }

    // видалення за ID; false, якщо студента не знайдено
    public boolean removeStudent(String id) {
        return students.remove(id) != null;
    }

    // пошук за ID; null, якщо студента не знайдено
    public Student findStudent(String id) {
        return students.get(id);
    }

    // виведення всіх студентів та їх оцінок
    public void printAll() {
        if (students.isEmpty()) {
            System.out.println("Список студентів порожній.");
            return;
        }
        for (Student s : students.values()) {
            System.out.println(s);
        }
    }
}
