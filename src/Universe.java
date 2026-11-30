import java.util.ArrayList;
public class Universe {
    private String name;
    private ArrayList<Character> characters;
    private ArrayList<Relationship> relationships;

    public Universe(String name) {
        this.name = name;
        characters = new ArrayList<>();
        relationships = new ArrayList<>();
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

    public void addRelationship(Relationship relationship) {
        relationships.add(relationship);
    }

    public ArrayList<Relationship> getRelationships() {
        return relationships;
    }
}
