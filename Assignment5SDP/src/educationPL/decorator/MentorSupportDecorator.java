package educationPL.decorator;
import educationPL.course.Course;

public class MentorSupportDecorator extends CourseDecorator {

    public MentorSupportDecorator(Course course) {
        super(course);
    }

    @Override
    public void deliverContent() {
        assignMentor();
        super.deliverContent();
    }

    @Override
    public void onComplete() {
        super.onComplete();
        mentorFeedback();
    }

    private void assignMentor() {
        System.out.println(" Назначен персональный ментор для курса:Жанток " + getTitle());
    }

    private void mentorFeedback() {
        System.out.println(" Ментор оставил фидбек по вашему прогрессу");
    }

    @Override
    public String getTitle() {
        return course.getTitle() + " [С поддержкой ментора Жантока]";
    }
}