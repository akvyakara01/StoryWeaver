import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.time.LocalDate;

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
                data += "CHARACTER: " + character.getName() + "|" + character.getDescription() + "|" + character.getBirthDate() + "\n";
            }

            for (Relationship relationship : universe.getRelationships()) {
                data += "RELATIONSHIP: " + relationship.getCharacterOne() + "|" + relationship.getCharacterTwo() + "|" + relationship.getRelationshipType() + "\n";
            }

            for (StoryEvent event : universe.getEvents()) {
                data += "EVENT: " + event.getDate() + "|" + event.getDescription() + "\n";
            }
        }

        return data;
    }

    public static String load() {
        String data = "";

        try {
            File file = new File("data/storyweaver.txt");

            if (!file.exists()) {
                return data;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while((line = reader.readLine()) != null) {
                data += line + "\n";
            }

            reader.close();
        }
        catch (IOException e) {
            IO.println("Error loading data: " + e.getMessage());
        }

        return data;
    }

    public static ArrayList<Universe> convertFromText(String data) {
        ArrayList<Universe> universes = new ArrayList<>();
        Universe currentUniverse = null;

        String[] lines = data.split("\n");

        for (String line : lines) {
            if (line.startsWith("UNIVERSE:")) {
                String name = line.substring("UNIVERSE: ".length());

                currentUniverse = new Universe(name);
                universes.add(currentUniverse);
            }
            else if (line.startsWith("CHARACTER:")) {
                String details = line.substring("CHARACTER: ".length());
                String[] parts = details.split("\\|", 3);

                String name = parts[0];
                String description = parts[1];
                LocalDate birthDate;

                if (parts.length == 3 && !parts[2].equals("null")) {
                    birthDate = LocalDate.parse(parts[2]);
                }
                else {
                    birthDate = null;
                }

                Character character = new Character(name, description, birthDate);
                currentUniverse.addCharacter(character);
            }
            else if (line.startsWith("RELATIONSHIP:")) {
                String details = line.substring("RELATIONSHIP: ".length());
                String[] parts = details.split("\\|", 3);

                String first = parts[0];
                String second = parts[1];
                String type = parts[2];

                Relationship relationship = new Relationship(first, second, type);
                currentUniverse.addRelationship(relationship);
            }
            else if (line.startsWith("EVENT: ")) {
                String details = line.substring("EVENT: ".length());
                String[] parts = details.split("\\|", 2);

                java.time.LocalDate date = java.time.LocalDate.parse(parts[0]);
                String description = parts[1];

                StoryEvent event = new StoryEvent(description, date);
                currentUniverse.addEvent(event);
            }
        }

        return universes;
    }
}
