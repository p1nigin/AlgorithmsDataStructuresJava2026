package ScheduleTask;
public class Main {
    public static void main(String[] args) {
        Schedule schedule = new Schedule();
        schedule.addClass(new Class("101", "Математика", "08:30"));
        schedule.addClass(new Class("102", "Програмування", "10:00"));
        schedule.addClass(new Class("103", "Англійська мова", "11:30"));
        System.out.println("Всі заняття:");
        schedule.showAllClasses();
        System.out.println("\nПошук заняття:");
        System.out.println(schedule.findClass("102"));
        schedule.removeClass("101");
        System.out.println("\nРозклад після видалення:");
        schedule.showAllClasses();
    }
}
