public class Relationship {
    private String characterOne;
    private String characterTwo;
    private String relationshipType;

    public Relationship(String characterOne, String characterTwo, String relationshipType) {
        this.characterOne = characterOne;
        this.characterTwo = characterTwo;
        this.relationshipType = relationshipType;
    }

    public String getCharacterOne() {
        return characterOne;
    }

    public String getCharacterTwo() {
        return characterTwo;
    }

    public String getRelationshipType() {
        return relationshipType;
    }
}
