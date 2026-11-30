import java.util.ArrayList;
public class Universe {
    private String name;
    private ArrayList<Character> characters;
    private ArrayList<Relationship> relationships;
    private ArrayList<StoryEvent> events;

    public Universe(String name) {
        this.name = name;
        characters = new ArrayList<>();
        relationships = new ArrayList<>();
        events = new ArrayList<>();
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

    public void addEvent(StoryEvent event) {
        events.add(event);
    }

    public ArrayList<StoryEvent> getEvents() {
        return events;
    }
}
