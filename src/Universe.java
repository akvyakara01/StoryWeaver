import java.util.ArrayList;
public class Universe {
    private String name;
    private ArrayList<Character> characters;

    public Universe(String name) {
        this.name = name;
        characters = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Character> getCharacters() {
        return characters;
    }

    public void addCharacter(Character character) {
        characters.add(character);
    }
}
