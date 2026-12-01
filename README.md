# StoryWeaver
StoryWeaver is a Java-based application designed to help writers organize and manage multiple fictional universes. It provides a centralized way to manage characters, relationships, and chronological story events while maintaining consistency throughout different fictional worlds.

The Problem:
Writers managing multiple fictional universes often need to keep track of many characters, their relationships, and important events. Keeping all this information organized can become difficult as stories grow.

StoryWeaver addresses this problem by providing one place to store and organize fictional universe information.

## Features:
- Create and view fictional universes.
- Add and view character profiles, including names, descriptions, and birth dates.
- Establish and view relationships between characters.
- Record important story events
- Organize story events chronologically using a timeline.
- Calculate character ages automatically using their birth dates.
- Save and load information between program sessions.

## How It Works:
StoryWeaver uses Java classes to represent fictional universes, characters, relationships, and story events.

Users interact with the application through a menu-driven console interface. Information is organized into universe objects, with each universe maintaining its own characters, relationships, and events.

The application uses file handling to save information to data/storyweaver.txt and load it when the program starts.

## System Diagram:

[StoryWeaver System Diagram](docs/SystemDiagram.drawio.png)

[View Editable Diagram](docs/SystemDiagram.drawio)

## Technology Stack:
- Language: Java
- Libraries and APIs: Java Collections Framework, java.io, java.time
- Data Storage: Plain-text file
- IDE: IntelliJ IDEA
- Version Control: Git and GitHub

## Getting Started:
  Prerequisites:
  - Java Development Kit (JDK) compatible with the simplified main method and IO APIs used in the        project
  - IntelliJ IDEA (recommended)

  Setup and Running:
  1. Clone the repository: git clone https://github.com/akvyakara01/StoryWeaver.git
  2. Open the cloned project in IntelliJ IDEA
  3. Configure the project SDK to use a compatible JDK
  4. Open src/Main.java
  5. Run the Main class to start StoryWeaver
  6. Follow the console menu to create universes and manage their information.

Your information is saved when you select the Exit option and is loaded automatically the next time the program starts.

## Example Usage:

### Creating a Universe

```text
Welcome to StoryWeaver!

1. Create a universe
2. View universes
3. Add a character
4. View characters
5. Add a relationship
6. View relationships
7. Add story event
8. View timeline
9. View character ages
10. Exit

Choose an option: 1
Enter universe name: Fantasy World
Universe Created!
```

### Adding a Character

```text
When adding a character, the application collects:
Character name: Ria
Character description: A college student
Character birth date (YYYY-MM-DD): 2005-08-21

Character added!
```

The character age feature can then calculate and display the character's current age.

## Development Roadmap:
- [x] Initial project setup
- [x] Universe creation and viewing
- [x] Character creation and viewing
- [x] Relationship management
- [x] Story event management
- [x] Chronological timeline
- [x] File-based data persistence
- [x] Character age calculator

## Demo
[StoryWeaver Demo](https://youtu.be/kL9YU2cn5Cs)
