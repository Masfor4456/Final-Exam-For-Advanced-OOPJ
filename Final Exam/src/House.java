/**
 * Name: Mason Ford
 * Date: 2026-05-09
 * Assignment: SDC330 Performance Assessment - Constructors and Access Specifiers
 * Description: Represents a house, which is a specific type of building.
 *
 * Concepts demonstrated:
 * - Inheritance: House extends the abstract Building class.
 * - Composition: House contains Door and Kitchen objects.
 * - Polymorphism: House overrides getRooms and toString.
 * - Use of Constructors: constructor calls super("House") and initializes fields.
 * - Use of Access Specifiers: private fields with public methods.
 */

public class House extends Building {
    private int numRooms;
    private Door frontDoor;
    private Kitchen mainKitchen;

    public House(int numRooms, Door frontDoor, Kitchen mainKitchen) {
        super("House");
        this.numRooms = numRooms;
        this.frontDoor = frontDoor;
        this.mainKitchen = mainKitchen;
    }

    @Override
    public int getRooms() {
        return numRooms;
    }

    @Override
    public String toString() {
        return super.toString() + " It has " + numRooms + " rooms.\n"
                + frontDoor.toString() + "\n"
                + mainKitchen.toString();
    }
}