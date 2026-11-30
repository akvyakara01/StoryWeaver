import java.util.ArrayList;
public class Main {
    void main() {
        ArrayList<Universe> universes = new ArrayList<>();
        boolean running = true;
        IO.println("Welcome to StoryWeaver!");

        while (running) {
            IO.println("\n1. Create a universe");
            IO.println("2. View universes");
            IO.println("3. Add a character");
            IO.println("4. View characters");
            IO.println("5. Exit");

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

                        Character character = new Character(name, description);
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
                running = false;
                IO.println("Goodbye!");
            }
            else {
                IO.println("Invalid option. Try again.");
            }
        }
    }
}
