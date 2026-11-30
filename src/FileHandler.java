import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileHandler {

    public static void save(String data) {
        try {
            FileWriter writer = new FileWriter("data/storyweaver.txt");

            writer.write(data);

            writer.close();

            IO.println("Data saved successfully!");
        }
        catch (IOException e) {
            IO.println("Error saving data: " + e.getMessage());
        }
    }

    public static String convertToText(ArrayList<Universe> universes) {
        String data = "";

        for (Universe universe : universes) {
            data += "UNIVERSE: " + universe.getName() + "\n";

            for (Character character : universe.getCharacters()) {
                data += "CHARACTER: " + character.getName() + "|" + character.getDescription() + "\n";
            }

            for (Relationship relationship : universe.getRelationships()) {
                data += "RELATIONSHIP: " + relationship.getCharacterOne() + "|" + relationship.getCharacterTwo() + "|" + relationship.getRelationshipType() + "\n";
            }

            for (StoryEvent event : universe.getEvents()) {
                data += "EVENT: " + event.getEvent() + "|" + event.getDescription() + "\n";
            }
        }

        return data;
    }
}
