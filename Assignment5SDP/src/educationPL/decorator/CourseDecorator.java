package educationPL.decorator;
import educationPL.course.Course;

public abstract class CourseDecorator implements Course {
    protected Course course;
    public CourseDecorator(Course course) {
        this.course = course;
    }
    @Override
    public void deliverContent() {
        course.deliverContent();
    }
    @Override
    public String getTitle() {
        return course.getTitle();
    }
    @Override
    public void onComplete() {
        course.onComplete();
    }
}