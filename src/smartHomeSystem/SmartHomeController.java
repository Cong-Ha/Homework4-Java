package smartHomeSystem;

import java.util.Scanner;

/**
 * SmartHomeController is the main class that controls the smart home system.
 * It handles user interaction to add devices and display device summaries.
 */
public class SmartHomeController {
    public static void main(String[] args) {
        // Create Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Create DeviceManager to store devices
        DeviceManager manager = new DeviceManager();

        // Ask user how many devices they want to add
        System.out.print("Enter number of devices to add: ");
        int numDevices = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Loop to add devices
        for (int i = 0; i < numDevices; i++) {
            System.out.println();
            System.out.println("------------------------------");

            // Ask for device type
            System.out.print("Enter device type (Light/Thermostat): ");
            String deviceType = scanner.nextLine();

            // Use switch-case to handle different device types
            switch (deviceType) {
                case "Light":
                    // Get Light details
                    System.out.print("Enter device name: ");
                    String lightName = scanner.nextLine();

                    System.out.print("Enter brightness (0-100): ");
                    int brightness = scanner.nextInt();

                    System.out.print("Is the light ON? (Yes/No): ");
                    scanner.nextLine(); // Consume newline
                    String lightStatus = scanner.nextLine();
                    boolean isLightOn = lightStatus.equalsIgnoreCase("yes");

                    // Create and add Light device
                    Light light = new Light(lightName, brightness, isLightOn);
                    manager.addDevice(light);

                    System.out.println("Device '" + lightName + "' got added successfully!");
                    scanner.nextLine(); // Prepare for next iteration
                    break;

                case "Thermostat":
                    // Get Thermostat details
                    System.out.print("Enter device name: ");
                    String thermostatName = scanner.nextLine();

                    System.out.print("Enter temperature (°F): ");
                    double temperature = scanner.nextDouble();

                    System.out.print("Is the thermostat ON? (Yes/No): ");
                    scanner.nextLine(); // Consume newline
                    String thermostatStatus = scanner.nextLine();
                    boolean isThermostatOn = thermostatStatus.equalsIgnoreCase("yes");

                    // Create and add Thermostat device
                    Thermostat thermostat = new Thermostat(thermostatName, temperature, isThermostatOn);
                    manager.addDevice(thermostat);

                    System.out.println("Device '" + thermostatName + "' got added successfully!");
                    scanner.nextLine(); // Prepare for next iteration
                    break;

                default:
                    // Invalid device type
                    System.out.println("Invalid device type, skipping...");
                    break;
            }
        }

        // Display all devices
        manager.displayAllDevices();

        // Close scanner
        scanner.close();
    }
}
