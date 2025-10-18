package educationPL;
import educationPL.course.*;
import educationPL.decorator.*;
import educationPL.facade.StudentPortalFacade;
public class Main {
    public static void main(String[] args) {
        StudentPortalFacade portal = new StudentPortalFacade();
        String studentName = "Gaineden Zhantore";
        System.out.println("=== ДЕМОНСТРАЦИЯ ОБРАЗОВАТЕЛЬНОЙ ПЛАТФОРМЫ ===\n");
        Course math = new MathCourse("Operating Systems");
        Course programming = new ProgrammingCourse("Software Design Patterns", "Java");
        Course mathWithMentorAndCert = new CertificateDecorator(
                new MentorSupportDecorator(math)
        );
        Course programmingWithGamification = new GamificationDecorator(programming);
        System.out.println("--- ЗАПИСЬ НА КУРСЫ ---");
        portal.enrollInCourse(studentName, mathWithMentorAndCert);
        portal.enrollInCourse(studentName, programmingWithGamification);
        System.out.println("\n--- ПРОЦЕСС ОБУЧЕНИЯ ---");
        portal.startLearning(studentName, mathWithMentorAndCert);
        portal.startLearning(studentName, programmingWithGamification);
        System.out.println("\n--- ЗАВЕРШЕНИЕ КУРСОВ ---");
        portal.completeCourse(studentName, mathWithMentorAndCert);
        portal.completeCourse(studentName, programmingWithGamification);
        System.out.println("\n--- ОБЗОР ПРОГРЕССА ---");
        portal.showEnrolledCourses(studentName);
        System.out.println("\n=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
    }
}