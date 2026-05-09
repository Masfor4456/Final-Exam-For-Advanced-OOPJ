/**
 * Name: Mason Ford
 * Date: 2026-05-09
 * Assignment: SDC330 Performance Assessment - Constructors and Access Specifiers
 * Description: Represents a kitchen object used by a house.
 *
 * Concepts demonstrated:
 * - Composition: Kitchen objects are contained inside House objects.
 * - Use of Constructors: constructor initializes style and appliance brand.
 * - Use of Access Specifiers: private fields with public behavior.
 */

public class Kitchen {
    private String style;
    private String applianceBrand;

    public Kitchen(String style, String applianceBrand) {
        this.style = style;
        this.applianceBrand = applianceBrand;
    }

    @Override
    public String toString() {
        return "The kitchen is a " + style + " styled kitchen with " + applianceBrand + " appliances.";
    }
}