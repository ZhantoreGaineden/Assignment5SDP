package educationPL.course;

public class ProgrammingCourse implements Course {
    private String title;
    private String language;
    public ProgrammingCourse(String title, String language) {
        this.title = title;
        this.language = language;
    }
    @Override
    public void deliverContent() {
        System.out.println("=== Начало курса: " + title + " ===");
        System.out.println("Software Design Patterns: " + language);
        System.out.println("Темы: основы, Patterns,Builder,Bridge ");
    }
    @Override
    public String getTitle() {
        return title;
    }
    @Override
    public void onComplete() {
        System.out.println("=== Завершение курса: " + title + " ===");
        System.out.println("Software Design Patterns completed " + language);
    }
}