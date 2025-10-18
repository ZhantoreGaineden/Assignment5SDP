package educationPL.decorator;
import educationPL.course.Course;

public class CertificateDecorator extends CourseDecorator {

    public CertificateDecorator(Course course) {
        super(course);
    }
    @Override
    public void onComplete() {
        super.onComplete();
        issueCertificate();
    }
    private void issueCertificate() {
        System.out.println("🎓 Выдан сертификат по курсу: " + getTitle());
    }
    @Override
    public String getTitle() {
        return course.getTitle() + " [Сертификатт]";
    }
}