
import java.util.*;

// ================= INTERFACE =================
interface Controllable {
    void turnOn();
    void turnOff();
    void showStatus();
}

// ================= ABSTRACT CLASS =================
abstract class SmartDevice implements Controllable {

    protected int id;
    protected String name;
    protected boolean isOn;

    public SmartDevice(int id, String name) {
        this.id = id;
        this.name = name;
        this.isOn = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(name + " turned ON.");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println(name + " turned OFF.");
    }

    public abstract void configure();
}

// ================= LIGHT CLASS =================
class Light extends SmartDevice {

    private int brightness;

    public Light(int id, String name) {
        super(id, name);
        brightness = 50;
    }

    @Override
    public void configure() {

        int value = Main.readInt("Enter brightness (0-100): ");

        if (value >= 0 && value <= 100) {
            brightness = value;
            System.out.println("Brightness updated successfully!");
        } else {
            System.out.println("Invalid brightness! Enter between 0 and 100.");
        }
    }

    @Override
    public void showStatus() {
        System.out.println(
            "ID: " + id +
            " | Name: " + name +
            " | Status: " + (isOn ? "ON" : "OFF") +
            " | Brightness: " + brightness + "%"
        );
    }
}

// ================= FAN CLASS =================
class Fan extends SmartDevice {

    private int speed;

    public Fan(int id, String name) {
        super(id, name);
        speed = 1;
    }

    @Override
    public void configure() {

        int value = Main.readInt("Enter fan speed (1-5): ");

        if (value >= 1 && value <= 5) {
            speed = value;
            System.out.println("Fan speed updated successfully!");
        } else {
            System.out.println("Invalid speed! Enter between 1 and 5.");
        }
    }

    @Override
    public void showStatus() {
        System.out.println(
            "ID: " + id +
            " | Name: " + name +
            " | Status: " + (isOn ? "ON" : "OFF") +
            " | Speed: " + speed
        );
    }
}

// ================= AC CLASS =================
class AC extends SmartDevice {

    private int temperature;

    public AC(int id, String name) {
        super(id, name);
        temperature = 24;
    }

    @Override
    public void configure() {

        int value = Main.readInt("Enter temperature (16-30): ");

        if (value >= 16 && value <= 30) {
            temperature = value;
            System.out.println("Temperature updated successfully!");
        } else {
            System.out.println("Invalid temperature! Enter between 16 and 30.");
        }
    }

    @Override
    public void showStatus() {
        System.out.println(
            "ID: " + id +
            " | Name: " + name +
            " | Status: " + (isOn ? "ON" : "OFF") +
            " | Temperature: " + temperature + " C"
        );
    }
}

// ================= MAIN CLASS =================
public class Main {

    static ArrayList<SmartDevice> devices = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Safe integer input method
    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    // Read complete device name
    static String readName(String message) {

        while (true) {

            System.out.print(message);
            String name = sc.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Device name cannot be empty!");
        }
    }

    // Find device using ID
    static SmartDevice findDevice(int id) {

        for (SmartDevice d : devices) {

            if (d.getId() == id) {
                return d;
            }
        }

        return null;
    }

    // ================= ADD DEVICE =================
    static void addDevice() {

        System.out.println("\n----- ADD NEW DEVICE -----");
        System.out.println("1. Light");
        System.out.println("2. Fan");
        System.out.println("3. AC");

        int choice = readInt("Choose device type: ");

        if (choice < 1 || choice > 3) {
            System.out.println("Invalid device type!");
            return;
        }

        int id = readInt("Enter device ID: ");

        if (id <= 0) {
            System.out.println("Device ID must be positive!");
            return;
        }

        if (findDevice(id) != null) {
            System.out.println("Device ID already exists!");
            return;
        }

        String name = readName("Enter device name: ");

        SmartDevice device;

        switch (choice) {

            case 1:
                device = new Light(id, name);
                break;

            case 2:
                device = new Fan(id, name);
                break;

            case 3:
                device = new AC(id, name);
                break;

            default:
                return;
        }

        devices.add(device);

        System.out.println("\nDevice added successfully!");
    }

    // ================= CONTROL INDIVIDUAL DEVICE =================
    static void controlDevice() {

        if (devices.isEmpty()) {
            System.out.println("No devices available! Add a device first.");
            return;
        }

        int id = readInt("Enter device ID: ");

        SmartDevice d = findDevice(id);

        if (d == null) {
            System.out.println("Device not found!");
            return;
        }

        System.out.println("\n----- DEVICE CONTROL -----");
        System.out.println("1. Turn ON");
        System.out.println("2. Turn OFF");
        System.out.println("3. Configure Device");

        int choice = readInt("Enter choice: ");

        switch (choice) {

            case 1:
                d.turnOn();
                break;

            case 2:
                d.turnOff();
                break;

            case 3:
                d.configure();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // ================= CONTROL ALL DEVICES =================
    static void controlAll(boolean status) {

        if (devices.isEmpty()) {
            System.out.println("No devices available!");
            return;
        }

        for (SmartDevice d : devices) {

            if (status) {
                d.turnOn();
            } else {
                d.turnOff();
            }
        }

        System.out.println("All devices controlled successfully!");
    }

    // ================= DISPLAY DEVICE STATUS =================
    static void showAllDevices() {

        if (devices.isEmpty()) {
            System.out.println("No devices available!");
            return;
        }

        System.out.println("\n========== DEVICE STATUS ==========");

        for (SmartDevice d : devices) {
            d.showStatus();
        }

        System.out.println("===================================");
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("      SMART HOME CONTROL SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Add Device");
            System.out.println("2. Control Individual Device");
            System.out.println("3. Turn ON All Devices");
            System.out.println("4. Turn OFF All Devices");
            System.out.println("5. Display Device Status");
            System.out.println("6. Exit");

            System.out.println("==================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addDevice();
                    break;

                case 2:
                    controlDevice();
                    break;

                case 3:
                    controlAll(true);
                    break;

                case 4:
                    controlAll(false);
                    break;

                case 5:
                    showAllDevices();
                    break;

                case 6:
                    System.out.println("\nThank you for using Smart Home System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1-6.");
            }

        } while (choice != 6);

        sc.close();
    }
}
