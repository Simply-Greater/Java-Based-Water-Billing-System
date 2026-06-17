import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * NWSCBilling - Main program for the National Water and Sewerage Corporation
 * monthly water billing system.

 * Features:
 * (a) Prompts user for monthly water consumption in m³
 * (b) Determines customer band, rate, and fixed charge using if-else-if
 * (c) Displays consumption, band, and total bill in UGX
 * (d)(i)   Processes 6 customers using a for-loop
 * (d)(ii)  Displays billing summary (customers per band, total revenue, average bill)
 * (d)(iii) Uses a properly encapsulated Customer class stored in an ArrayList
 * (d)(iv)  Exception handling for invalid input with re-prompting
 */
public class NWSCBilling {

    // Number of customers to process
    private static final int NUM_CUSTOMERS = 6;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();

        // ===== Header =====
        System.out.println("============================================================");
        System.out.println("   NATIONAL WATER AND SEWERAGE CORPORATION (NWSC)");
        System.out.println("   Monthly Water Billing System");
        System.out.println("============================================================");
        System.out.println();
        System.out.println("Tariff Structure:");
        System.out.println("------------------------------------------------------------");
        System.out.printf("  %-20s %-18s %-18s %-18s%n", "Band", "Consumption(m³)", "Rate/m³(UGX)", "Fixed Charge(UGX)");
        System.out.println("------------------------------------------------------------");
        System.out.printf("  %-20s %-18s %,14d %,14d%n", "LIFELINE", "0 - 5", 1000, 2000);
        System.out.printf("  %-20s %-18s %,14d %,14d%n", "DOMESTIC LOW", "6 - 20", 2500, 4000);
        System.out.printf("  %-20s %-18s %,14d %,14d%n", "DOMESTIC HIGH", "21 - 50", 3800, 7500);
        System.out.printf("  %-20s %-18s %,14d %,14d%n", "COMMERCIAL", "51 - 100", 4500, 15000);
        System.out.printf("  %-20s %-18s %,14d %,14d%n", "INDUSTRIAL", "101 - 300", 5200, 40000);
        System.out.printf("  %-20s %-18s %,14d %,14d%n", "INSTITUTIONAL", "Above 300", 6000, 90000);
        System.out.println("------------------------------------------------------------");
        System.out.println();

        // ===== (d)(i) Loop to process 6 customers =====
        for (int i = 1; i <= NUM_CUSTOMERS; i++) {
            double consumption = getValidConsumption(scanner, i);
            Customer customer = new Customer(i, consumption);
            customers.add(customer);

            // (c) Display individual customer bill
            displayCustomerBill(customer);
            System.out.println();
        }

        // ===== (d)(ii) Billing Summary =====
        displayBillingSummary(customers);

        scanner.close();
    }

    /**
     * (d)(iv) Gets valid consumption input with exception handling.
     * Catches non-numeric input and negative values, re-prompts the user.
     */
    private static double getValidConsumption(Scanner scanner, int customerNumber) {
        double consumption = -1;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter monthly water consumption for Customer "
                                 + customerNumber + " (m³): ");
                consumption = scanner.nextDouble();

                if (consumption < 0) {
                    System.out.println("  Error: Consumption cannot be negative. Please try again.");
                } else {
                    valid = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("  Error: Invalid input. Please enter a valid numeric value.");
                scanner.next(); // clear the invalid input from the scanner buffer
            } catch (NoSuchElementException e) {
                // Handles case where input stream is unexpectedly closed
                System.out.println("  Error: No input found. Using 0 m³ as default.");
                consumption = 0;
                valid = true;
            }
        }

        return consumption;
    }

    /**
     * (c) Displays the bill details for a single customer.
     */
    private static void displayCustomerBill(Customer customer) {
        System.out.println("------------------------------------------------------------");
        System.out.println("  CUSTOMER " + customer.getCustomerNumber() + " - MONTHLY WATER BILL");
        System.out.println("------------------------------------------------------------");
        System.out.printf("  Consumption:          %.2f m³%n", customer.getConsumption());
        System.out.println("  Customer Band:        " + customer.getBand());
        System.out.printf("  Rate per m³:          UGX %,.0f%n", customer.getRatePerCubicMeter());
        System.out.printf("  Fixed Service Charge: UGX %,.0f%n", customer.getFixedServiceCharge());
        System.out.println("............................................................");
        System.out.printf("  TOTAL BILL:           UGX %,.2f%n", customer.getTotalBill());
        System.out.println("------------------------------------------------------------");
    }

    /**
     * (d)(ii) & (d)(iii) Displays the billing summary by iterating over
     * the ArrayList of Customer objects.
     * Shows: customers per band, total revenue, and average bill.
     */
    private static void displayBillingSummary(ArrayList<Customer> customers) {
        // Counters for each band
        int lifelineCount = 0;
        int domesticLowCount = 0;
        int domesticHighCount = 0;
        int commercialCount = 0;
        int industrialCount = 0;
        int institutionalCount = 0;

        double totalRevenue = 0;

        // (d)(iii) Iterate over the collection to produce the summary
        for (Customer c : customers) {
            totalRevenue += c.getTotalBill();

            switch (c.getBand()) {
                case "LIFELINE":
                    lifelineCount++;
                    break;
                case "DOMESTIC LOW":
                    domesticLowCount++;
                    break;
                case "DOMESTIC HIGH":
                    domesticHighCount++;
                    break;
                case "COMMERCIAL":
                    commercialCount++;
                    break;
                case "INDUSTRIAL":
                    industrialCount++;
                    break;
                case "INSTITUTIONAL":
                    institutionalCount++;
                    break;
            }
        }

        double averageBill = totalRevenue / customers.size();

        System.out.println();
        System.out.println("============================================================");
        System.out.println("            BILLING SUMMARY - ALL CUSTOMERS");
        System.out.println("============================================================");
        System.out.println();
        System.out.println("  Customers per Band:");
        System.out.println("  --------------------------------------------------------");
        System.out.printf("    %-20s : %d customer(s)%n", "LIFELINE", lifelineCount);
        System.out.printf("    %-20s : %d customer(s)%n", "DOMESTIC LOW", domesticLowCount);
        System.out.printf("    %-20s : %d customer(s)%n", "DOMESTIC HIGH", domesticHighCount);
        System.out.printf("    %-20s : %d customer(s)%n", "COMMERCIAL", commercialCount);
        System.out.printf("    %-20s : %d customer(s)%n", "INDUSTRIAL", industrialCount);
        System.out.printf("    %-20s : %d customer(s)%n", "INSTITUTIONAL", institutionalCount);
        System.out.println("  --------------------------------------------------------");
        System.out.printf("    Total Customers:      %d%n", customers.size());
        System.out.println();
        System.out.println("  Financial Summary:");
        System.out.println("  --------------------------------------------------------");
        System.out.printf("    Total Revenue:        UGX %,.2f%n", totalRevenue);
        System.out.printf("    Average Bill/Customer:UGX %,.2f%n", averageBill);
        System.out.println("  --------------------------------------------------------");
        System.out.println();
        System.out.println("============================================================");
        System.out.println("         END OF BILLING REPORT");
        System.out.println("============================================================");
    }
}
