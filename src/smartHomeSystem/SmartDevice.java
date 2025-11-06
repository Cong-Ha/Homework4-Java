package smartHomeSystem;

/**
 * SmartDevice interface defines common behaviors for all smart home devices.
 * All smart devices must implement methods to turn on, turn off, and display device information.
 */
public interface SmartDevice {
    /**
     * Turns the device ON.
     */
    void turnOn();

    /**
     * Turns the device OFF.
     */
    void turnOff();

    /**
     * Displays all information about the device.
     */
    void displayDeviceInfo();
}
