import java.time.LocalDate;

public class Character {
    private String name;
    private String description;
    private LocalDate birthDate;

    public Character(String name, String description, LocalDate birthDate) {
        this.name = name;
        this.description = description;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public int getAge() {
        if (birthDate == null) {
            return -1;
        }

        return java.time.Period.between(birthDate, LocalDate.now()).getYears();
    }
}
