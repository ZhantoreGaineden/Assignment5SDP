package educationPL.course;
public class MathCourse implements Course {
    private String title;
    private String description;
    public MathCourse(String title) {
        this.title = title;
        this.description = " Operating Systems: Linux, Windows, Mac OS X";
    }
    @Override
    public void deliverContent() {
        System.out.println("=== Начало курса: " + title + " ===");
        System.out.println(description);
        System.out.println("Содержание: лекции, задачи, тест");
    }
    @Override
    public String getTitle() {
        return title;
    }
    @Override
    public void onComplete() {
        System.out.println("=== Завершение курса: " + title + " ===");
        System.out.println("Operating Systems completed!");
    }
}