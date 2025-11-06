package smartHomeSystem;

/**
 * Thermostat class represents a smart thermostat device.
 * Implements the SmartDevice interface to provide turn on/off and display functionality.
 */
public class Thermostat implements SmartDevice {
    private String name;
    private String type;
    private double temperature;
    private boolean isOn;

    /**
     * Constructor to initialize a Thermostat object.
     *
     * @param name The name of the thermostat device
     * @param temperature The temperature in Fahrenheit
     * @param isOn The initial ON/OFF status
     */
    public Thermostat(String name, double temperature, boolean isOn) {
        this.name = name;
        this.type = "Thermostat";
        this.temperature = temperature;
        this.isOn = isOn;
    }

    /**
     * Turns the thermostat ON.
     */
    @Override
    public void turnOn() {
        this.isOn = true;
    }

    /**
     * Turns the thermostat OFF.
     */
    @Override
    public void turnOff() {
        this.isOn = false;
    }

    /**
     * Displays all information about the thermostat device.
     */
    @Override
    public void displayDeviceInfo() {
        System.out.println("Device: " + name);
        System.out.println("Type: " + type);
        System.out.println("Temperature: " + temperature + "°F");
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
        System.out.println("------------------------------");
    }
}
