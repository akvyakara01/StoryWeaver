import java.util.ArrayList;
public class Main {
    void main() {
        ArrayList<Universe> universes = new ArrayList<>();
        boolean running = true;

        while (running) {
            IO.println("Welcome to StoryWeaver!");
            IO.println("\n1. Create a universe");
            IO.println("2. View universes");
            IO.println("3. Exit");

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
                    for (Universe universe : universes) {
                        IO.println(universe.getName());
                    }
                }
            }
            else if (choice.equals("3")) {
                running = false;
                IO.println("Goodbye!");
            }
            else {
                IO.println("Invalid option. Try again.");
            }
        }
    }
}
