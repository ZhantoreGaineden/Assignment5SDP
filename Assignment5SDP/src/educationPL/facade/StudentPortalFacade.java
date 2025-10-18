package educationPL.facade;
import educationPL.course.Course;
import java.util.*;

public class StudentPortalFacade {
    private Map<String, List<Course>> studentCourses;
    private Map<Course, Boolean> courseCompletion;

    public StudentPortalFacade() {
        this.studentCourses = new HashMap<>();
        this.courseCompletion = new HashMap<>();
    }

    public void enrollInCourse(String studentName, Course course) {
        if (!studentCourses.containsKey(studentName)) {
            studentCourses.put(studentName, new ArrayList<>());
        }

        studentCourses.get(studentName).add(course);
        courseCompletion.put(course, false);

        System.out.println(" " + studentName + " записан на курс: " + course.getTitle());
    }

    public void startLearning(String studentName, Course course) {
        if (!isEnrolled(studentName, course)) {
            System.out.println(" Ошибка: " + studentName + " не записан на курс " + course.getTitle());
            return;
        }

        System.out.println("\n🎓 " + studentName + " начинает обучение на курсе: " + course.getTitle());
        course.deliverContent();
    }

    public void completeCourse(String studentName, Course course) {
        if (!isEnrolled(studentName, course)) {
            System.out.println(" Ошибка: " + studentName + " не записан на курс " + course.getTitle());
            return;
        }

        if (courseCompletion.get(course)) {
            System.out.println("️ Курс " + course.getTitle() + " уже завершен");
            return;
        }

        System.out.println("\n " + studentName + " завершает курс: " + course.getTitle());
        course.onComplete();
        courseCompletion.put(course, true);
        sendNotification(studentName, "Курс '" + course.getTitle() + "' завершен!");
    }

    public void showEnrolledCourses(String studentName) {
        if (!studentCourses.containsKey(studentName)) {
            System.out.println("Студент " + studentName + " не записан на курсы");
            return;
        }

        System.out.println("\n Курсы студента " + studentName + ":");
        for (Course course : studentCourses.get(studentName)) {
            String status = courseCompletion.get(course) ? " Завершен" : " В процессе";
            System.out.println(" - " + course.getTitle() + " - " + status);
        }
    }

    private boolean isEnrolled(String studentName, Course course) {
        return studentCourses.containsKey(studentName) &&
                studentCourses.get(studentName).contains(course);
    }

    private void sendNotification(String studentName, String message) {
        System.out.println("Уведомление для " + studentName + ": " + message);
    }
}