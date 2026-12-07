import java.util.List;

public class Main {
    public static void main(String[] args) {
        GradeBook book = new GradeBook();

        // додавання
        book.addStudent(new Student("1", "Іван", List.of(90, 85, 100)));
        book.addStudent(new Student("2", "Марія", List.of(75, 88)));
        Student oleh = new Student("3", "Олег");
        oleh.addGrade(60);
        oleh.addGrade(70);
        book.addStudent(oleh);

        System.out.println("Спроба додати дублікат ID: "
                + book.addStudent(new Student("1", "Дублікат")));

        System.out.println("\n--- Усі студенти ---");
        book.printAll();

        // пошук
        System.out.println("\n--- Пошук ---");
        Student found = book.findStudent("2");
        System.out.println(found != null ? "Знайдено: " + found : "Не знайдено");
        System.out.println(book.findStudent("99") != null ? "Знайдено" : "Студента з ID 99 не знайдено");

        // видалення
        System.out.println("\n--- Видалення ---");
        System.out.println("Видалено ID 1: " + book.removeStudent("1"));
        System.out.println("Видалено ID 99: " + book.removeStudent("99"));

        System.out.println("\n--- Після видалення ---");
        book.printAll();
    }
}
