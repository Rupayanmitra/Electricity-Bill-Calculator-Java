import java.util.Scanner;

public class ElectricityBillCalculator {

    static final double FIXED_CHARGE = 50.0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = readMenuChoice();

            switch (choice) {
                case 1:
                    generateBill();
                    break;
                case 2:
                    showTariff();
                    break;
                case 3:
                    System.out.println("\nThank you for using the Electricity Bill Calculator.");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please enter 1, 2 or 3.");
            }
        } while (choice != 3);
    }

    static void showMenu() {
        System.out.println("\n==============================================");
        System.out.println("        ELECTRICITY BILL CALCULATOR");
        System.out.println("==============================================");
        System.out.println("  1. Generate Electricity Bill");
        System.out.println("  2. View Electricity Tariff");
        System.out.println("  3. Exit");
        System.out.println("----------------------------------------------");
    }

    // Reads the menu choice. Returns -1 if the user types something that is not a number.
    static int readMenuChoice() {
        System.out.print("Enter your choice (1-3): ");
        String input = sc.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Keeps asking until the user types something (not empty).
    static String readText(String message) {
        String text = "";
        while (text.isEmpty()) {
            System.out.print(message);
            text = sc.nextLine().trim();
            if (text.isEmpty()) {
                System.out.println("This field cannot be empty. Please try again.");
            }
        }
        return text;
    }

    // Keeps asking until a valid whole number (not negative, not less than minValue) is entered.
    static int readReading(String message, int minValue) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                int reading = Integer.parseInt(input);

                if (reading < 0) {
                    System.out.println("Meter reading cannot be negative. Try again.");
                } else if (reading < minValue) {
                    System.out.println("Current reading cannot be less than previous reading (" + minValue + "). Try again.");
                } else {
                    return reading;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number.");
            }
        }
    }

    static double calculateEnergyCharge(int units) {
        double charge;

        if (units <= 100) {
            charge = units * 1.50;
        } else if (units <= 200) {
            charge = 100 * 1.50 + (units - 100) * 2.50;
        } else if (units <= 400) {
            charge = 100 * 1.50 + 100 * 2.50 + (units - 200) * 4.00;
        } else {
            charge = 100 * 1.50 + 100 * 2.50 + 200 * 4.00 + (units - 400) * 6.00;
        }

        return charge;
    }

    static void generateBill() {
        System.out.println("\n--- Enter Consumer Details ---");
        String name = readText("Enter consumer name: ");
        String id = readText("Enter consumer ID: ");
        String address = readText("Enter consumer address: ");

        int previousReading = readReading("Enter previous meter reading: ", 0);
        int currentReading = readReading("Enter current meter reading: ", previousReading);

        int unitsConsumed = currentReading - previousReading;
        double energyCharge = calculateEnergyCharge(unitsConsumed);
        double totalAmount = energyCharge + FIXED_CHARGE;

        printBill(name, id, address, previousReading, currentReading, unitsConsumed, energyCharge, totalAmount);
    }

    static void printBill(String name, String id, String address, int previousReading,
                          int currentReading, int unitsConsumed, double energyCharge, double totalAmount) {
        System.out.println("\n==============================================");
        System.out.println("            ELECTRICITY BILL");
        System.out.println("==============================================");
        System.out.printf("%-24s: %s%n", "Consumer Name", name);
        System.out.printf("%-24s: %s%n", "Consumer ID", id);
        System.out.printf("%-24s: %s%n", "Address", address);
        System.out.println("----------------------------------------------");
        System.out.printf("%-24s: %d%n", "Previous Reading", previousReading);
        System.out.printf("%-24s: %d%n", "Current Reading", currentReading);
        System.out.printf("%-24s: %d%n", "Units Consumed", unitsConsumed);
        System.out.println("----------------------------------------------");
        System.out.printf("%-24s: Rs. %.2f%n", "Energy Charges", energyCharge);
        System.out.printf("%-24s: Rs. %.2f%n", "Fixed Charges", FIXED_CHARGE);
        System.out.println("----------------------------------------------");
        System.out.printf("%-24s: Rs. %.2f%n", "TOTAL PAYABLE AMOUNT", totalAmount);
        System.out.println("==============================================");
    }

    static void showTariff() {
        System.out.println("\n==============================================");
        System.out.println("            ELECTRICITY TARIFF");
        System.out.println("==============================================");
        System.out.printf("%-26s %s%n", "Units", "Rate per unit");
        System.out.println("----------------------------------------------");
        System.out.printf("%-26s Rs. %.2f%n", "First 100 units", 1.50);
        System.out.printf("%-26s Rs. %.2f%n", "Next 100 units", 2.50);
        System.out.printf("%-26s Rs. %.2f%n", "Next 200 units", 4.00);
        System.out.printf("%-26s Rs. %.2f%n", "Above 400 units", 6.00);
        System.out.println("----------------------------------------------");
        System.out.printf("Fixed charge added to every bill: Rs. %.2f%n", FIXED_CHARGE);
        System.out.println("Note: Sample academic rates, not official tariffs.");
        System.out.println("==============================================");
    }
}
