package smartHomeSystem;

/**
 * Light class represents a smart light device.
 * Implements the SmartDevice interface to provide turn on/off and display functionality.
 */
public class Light implements SmartDevice {
    private String name;
    private String type;
    private int brightness;
    private boolean isOn;

    /**
     * Constructor to initialize a Light object.
     *
     * @param name The name of the light device
     * @param brightness The brightness level (0-100)
     * @param isOn The initial ON/OFF status
     */
    public Light(String name, int brightness, boolean isOn) {
        this.name = name;
        this.type = "Light";
        this.brightness = brightness;
        this.isOn = isOn;
    }

    /**
     * Turns the light ON.
     */
    @Override
    public void turnOn() {
        this.isOn = true;
    }

    /**
     * Turns the light OFF.
     */
    @Override
    public void turnOff() {
        this.isOn = false;
    }

    /**
     * Displays all information about the light device.
     */
    @Override
    public void displayDeviceInfo() {
        System.out.println("Device: " + name);
        System.out.println("Type: " + type);
        System.out.println("Brightness: " + brightness + "%");
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
        System.out.println("------------------------------");
    }
}
