import java.util.ArrayList;
import java.time.LocalDate;

public class Main {
    void main() {
        ArrayList<Universe> universes = FileHandler.convertFromText(FileHandler.load());
        boolean running = true;
        IO.println("Welcome to StoryWeaver!");

        while (running) {
            IO.println("\n1. Create a universe");
            IO.println("2. View universes");
            IO.println("3. Add a character");
            IO.println("4. View characters");
            IO.println("5. Add a relationship");
            IO.println("6. View relationships");
            IO.println("7. Add story event");
            IO.println("8. View timeline");
            IO.println("9. View character ages");
            IO.println("10. Exit");

            String choice = IO.readln("Choose an option: ");

            if (choice.equals("1")) {
                String name = IO.readln("Enter universe name: ");

                Universe universe = new Universe(name);
                universes.add(universe);

                IO.println("Universe created!");
            }
            else if (choice.equals("2")) {
                if (universes.isEmpty()) {
                    IO.println("No universes have been created yet.");
                }
                else {
                    for (int i = 0; i < universes.size(); i++) {
                        IO.println((i+1) + ". " + universes.get(i).getName());
                    }
                }
            }
            else if (choice.equals("3")) {
                if (universes.isEmpty()) {
                    IO.println("Create a universe first!");
                }
                else {
                    for (int i = 0; i < universes.size(); i++) {
                        IO.println((i+1) + ". " + universes.get(i).getName());
                    }

                    int index = Integer.parseInt(IO.readln("Choose a universe number: ")) - 1;

                    if (index >= 0 && index < universes.size()) {
                        String name = IO.readln("Character name: ");
                        String description = IO.readln("Character description: ");
                        String birthDateInput = IO.readln("Character birth date (YYYY-MM-DD): ");
                        LocalDate birthDate = null;

                        if (!birthDateInput.isBlank()) {
                            birthDate = LocalDate.parse(birthDateInput);
                        }

                        Character character = new Character(name, description, birthDate);
                        universes.get(index).addCharacter(character);

                        IO.println("Character added!");
                    }
                    else {
                        IO.println("Invalid universe number.");
                    }
                }
            }
            else if (choice.equals("4")) {
                if (universes.isEmpty()) {
                    IO.println("No universes created yet.");
                }
                else {
                    for (int i = 0; i < universes.size(); i++) {
                        IO.println((i+1) + ". " + universes.get(i).getName());
                    }

                    int index = Integer.parseInt(IO.readln("Choose a universe number: ")) - 1;
                    if (index >= 0 && index < universes.size()) {
                        ArrayList<Character> characters = universes.get(index).getCharacters();

                        if (characters.isEmpty()) {
                            IO.println("This universe has no characters yet");
                        }
                        else {
                            for (Character character : characters) {
                                IO.println(character.getName() + ": " + character.getDescription());
                            }
                        }
                    }
                    else {
                        IO.println("Invalid universe number.");
                    }
                }
            }
            else if (choice.equals("5")) {
                if (universes.isEmpty()) {
                    IO.println("Create a universe first!");
                }
                else {
                    for (int i = 0; i < universes.size(); i++) {
                        IO.println((i+1) + ". " + universes.get(i).getName());
                    }

                    int index = Integer.parseInt(IO.readln("Choose a universe number: ")) - 1;

                    if (index >= 0 && index < universes.size()) {
                        Universe selected = universes.get(index);
                        ArrayList<Character> characters = selected.getCharacters();

                        if (characters.size() < 2) {
                            IO.println("You need at least two characters!");
                        }
                        else {
                            for (int i = 0; i < characters.size(); i++) {
                                IO.println((i+1) + ". " + characters.get(i).getName());
                            }

                            String first = IO.readln("Enter the first character's name: ");
                            String second = IO.readln("Enter the second character's name: ");

                            boolean firstExists = false;
                            boolean secondExists = false;

                            for (Character character : characters) {
                                if (character.getName().equalsIgnoreCase(first)) {
                                    firstExists = true;
                                }
                                if (character.getName().equalsIgnoreCase(second)) {
                                    secondExists = true;
                                }
                            }

                            if (firstExists && secondExists && !first.equalsIgnoreCase(second)) {
                                String type = IO.readln("Enter relationship type: ");
                                Relationship relationship = new Relationship(first, second, type);

                                selected.addRelationship(relationship);
                                IO.println("Relationship added!");
                            }
                            else {
                                IO.println("Invalid character names. Make sure both characters exist and are different.");
                            }
                        }
                    }
                    else {
                        IO.println("Invalid universe number.");
                    }
                }
            }
            else if (choice.equals("6")) {
                if (universes.isEmpty()) {
                    IO.println("No universes created yet.");
                }
                else {
                    for (int i = 0; i < universes.size(); i++) {
                        IO.println((i+1) + ". " + universes.get(i).getName());
                    }

                    int index = Integer.parseInt(IO.readln("Choose a universe number: ")) - 1;

                    if (index >= 0 && index < universes.size()) {
                        ArrayList<Relationship> relationships = universes.get(index).getRelationships();

                        if (relationships.isEmpty()) {
                            IO.println("No relationships recorded yet.");
                        }
                        else {
                            for (Relationship relationship : relationships) {
                                IO.println(relationship.getCharacterOne() + " - " + relationship.getRelationshipType() + " - " + relationship.getCharacterTwo());
                            }
                        }
                    }
                    else {
                        IO.println("Invalid universe number.");
                    }
                }
            }
            else if (choice.equals("7")) {
                if (universes.isEmpty()) {
                    IO.println("Create a universe first!");
                }
                else {
                    for (int i = 0; i < universes.size(); i++) {
                        IO.println((i+1) + ". " + universes.get(i).getName());
                    }

                    int index= Integer.parseInt(IO.readln("Choose a universe number: ")) - 1;

                    if (index >= 0 && index < universes.size()) {
                        String description = IO.readln("Describe the story event: ");
                        String dateInput = IO.readln("Enter the event date (YYYY-MM-DD): ");

                        StoryEvent event = new StoryEvent(description, java.time.LocalDate.parse(dateInput));

                        universes.get(index).addEvent(event);
                        IO.println("Story event added!");
                    }
                    else {
                        IO.println("Invalid universe number.");
                    }

                }
            }
            else if (choice.equals("8")) {
                if (universes.isEmpty()) {
                    IO.println("Create a universe first!");
                }
                else {
                    for (int i = 0; i < universes.size(); i++) {
                        IO.println((i+1) + ". " + universes.get(i).getName());
                    }

                    int index = Integer.parseInt(IO.readln("Choose a universe number: ")) - 1;

                    if (index >= 0 && index < universes.size()) {
                        ArrayList<StoryEvent> events = universes.get(index).getEvents();

                        if (events.isEmpty()) {
                            IO.println("There are no events in this universe yet.");
                        }
                        else {
                            events.sort((a,b) -> a.getDate().compareTo(b.getDate()));

                            IO.println("Story Timeline: ");

                            for (StoryEvent event : events) {
                                IO.println(event.getDate() + " - " + event.getDescription());
                            }
                        }
                    }
                    else {
                        IO.println("Invalid universe number.");
                    }
                }
            }
            else if (choice.equals("9")) {
                if (universes.isEmpty()) {
                    IO.println("Create a universe first!");
                }
                else {
                    for (Universe universe : universes) {
                        IO.println("\nUniverse: " + universe.getName());

                        for (Character character : universe.getCharacters()) {
                            if (character.getAge() == -1) {
                                IO.println(character.getName() + " - Birth date not recorded.");
                            }
                            else {
                                IO.println(character.getName() + " - Age: " + character.getAge());
                            }
                        }
                    }
                }
            }
            else if (choice.equals("10")) {
                String data = FileHandler.convertToText(universes);
                FileHandler.save(data);

                running = false;
                IO.println("Goodbye!");
            }
            else {
                IO.println("Invalid option. Try again.");
            }
        }
    }
}
