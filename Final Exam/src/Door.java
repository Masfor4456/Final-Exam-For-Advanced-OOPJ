/**
 * Name: Mason Ford
 * Date: 2026-05-09
 * Assignment: SDC330 Performance Assessment - Constructors and Access Specifiers
 * Description: Represents a door object used by a house.
 *
 * Concepts demonstrated:
 * - Composition: Door objects are contained inside House objects.
 * - Use of Constructors: constructor initializes width and color.
 * - Use of Access Specifiers: private fields with public behavior.
 */

public class Door {
    private int width;
    private String color;

    public Door(int width, String color) {
        this.width = width;
        this.color = color;
    }

    @Override
    public String toString() {
        return "The Door is " + width + " inches wide and is " + color + " in color.";
    }
}