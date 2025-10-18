package educationPL.decorator;
import educationPL.course.Course;

public class GamificationDecorator extends CourseDecorator {
    private int points;

    public GamificationDecorator(Course course) {
        super(course);
        this.points = 0;
    }

    @Override
    public void deliverContent() {
        super.deliverContent();
        addPoints(10);
        showProgress();
    }

    @Override
    public void onComplete() {
        super.onComplete();
        addPoints(50);
        showFinalResults();
    }

    private void addPoints(int earnedPoints) {
        points += earnedPoints;
        System.out.println(" Получено " + earnedPoints + " очков! Всего: " + points);
    }

    private void showProgress() {
        System.out.println(" Ваш текущий рейтинг: " + points + " очков");
    }

    private void showFinalResults() {
        System.out.println(" Итоговый счет: " + points + " очков!");
        System.out.println(" Вы в топ-25% студентов!");
    }

    @Override
    public String getTitle() {
        return course.getTitle() + " [Учение]";
    }
}