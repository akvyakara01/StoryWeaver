import java.time.LocalDate;
public class StoryEvent {
    private String description;
    private LocalDate date;

    public StoryEvent(String description, LocalDate date) {
        this.description = description;
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }
}
