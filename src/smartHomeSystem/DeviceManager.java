package smartHomeSystem;

import java.util.ArrayList;

/**
 * DeviceManager class manages a collection of smart home devices.
 * Stores devices in an ArrayList and provides methods to add and display devices.
 */
public class DeviceManager {
    private ArrayList<SmartDevice> devices;

    /**
     * Constructor to initialize the DeviceManager with an empty device list.
     */
    public DeviceManager() {
        this.devices = new ArrayList<>();
    }

    /**
     * Adds a new device to the device list.
     *
     * @param device The SmartDevice to add
     */
    public void addDevice(SmartDevice device) {
        devices.add(device);
    }

    /**
     * Displays all devices in the collection.
     * If the list is empty, displays a message indicating no devices are available.
     * Otherwise, displays information for each device.
     */
    public void displayAllDevices() {
        System.out.println();
        System.out.println("===== DEVICE SUMMARY =====");

        if (devices.isEmpty()) {
            System.out.println("No devices to display.");
        } else {
            for (SmartDevice device : devices) {
                device.displayDeviceInfo();
            }
        }

        System.out.println("------------------------------");
    }
}
