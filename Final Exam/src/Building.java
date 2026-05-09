/**
 * Name: Mason Ford
 * Date: 2026-05-09
 * Assignment: SDC330 Performance Assessment - Constructors and Access Specifiers
 * Description: Abstract superclass for all building types.
 *
 * Concepts demonstrated:
 * - Abstract Classes: this class is abstract and contains an abstract method.
 * - Use of Constructors: protected constructor initializes the building type.
 * - Use of Access Specifiers: private field, protected constructor, public methods.
 */

public abstract class Building {
    private String buildingType;

    // Abstract classes often use protected constructors so only subclasses can create them.
    protected Building(String type) {
        this.buildingType = type;
    }

    // Abstract method must be implemented by subclasses.
    public abstract int getRooms();

    @Override
    public String toString() {
        return "This is a/an " + buildingType + ".";
    }
}