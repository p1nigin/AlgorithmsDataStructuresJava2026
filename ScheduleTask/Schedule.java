package ScheduleTask;
import java.util.HashMap;
public class Schedule {
    private HashMap<String, Class> classes = new HashMap<>();

    public void addClass(Class lesson) {
        if (classes.containsKey(lesson.classCode)) {
            System.out.println("Такий код вже існує!");
        } else {
            classes.put(lesson.classCode, lesson);
        }
    }
    public void removeClass(String code) {
        classes.remove(code);
    }
    public Class findClass(String code) {
        return classes.get(code);
    }
    public void showAllClasses() {
        for (Class lesson : classes.values()) {
            System.out.println(lesson);
        }
    }
}
