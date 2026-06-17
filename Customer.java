/**
 * Customer class - represents a single NWSC water customer.
 * Properly encapsulated with private fields, getters, and setter validation.
 */
public class Customer {

    // ---------- Private Fields (Encapsulation) ----------
    private int customerNumber;
    private double consumption;          // cubic meters (m³)
    private String band;                 // customer band name
    private double ratePerCubicMeter;    // UGX per m³
    private double fixedServiceCharge;   // UGX fixed monthly charge
    private double totalBill;            // UGX total monthly bill

    // ---------- Constructor ----------
    public Customer(int customerNumber, double consumption) {
        this.customerNumber = customerNumber;
        setConsumption(consumption);         // use setter for validation
        determineBandAndRate();              // sets band, rate, and fixed charge
        calculateBill();                     // computes total bill
    }

    // ---------- Private Helper Methods ----------

    /**
     * Determines the customer band, rate per m³, and fixed service charge
     * using if-else-if control statements based on the NWSC tariff structure.
     */
    private void determineBandAndRate() {
        if (consumption >= 0 && consumption <= 5) {
            band = "LIFELINE";
            ratePerCubicMeter = 1000;
            fixedServiceCharge = 2000;
        } else if (consumption <= 20) {
            band = "DOMESTIC LOW";
            ratePerCubicMeter = 2500;
            fixedServiceCharge = 4000;
        } else if (consumption <= 50) {
            band = "DOMESTIC HIGH";
            ratePerCubicMeter = 3800;
            fixedServiceCharge = 7500;
        } else if (consumption <= 100) {
            band = "COMMERCIAL";
            ratePerCubicMeter = 4500;
            fixedServiceCharge = 15000;
        } else if (consumption <= 300) {
            band = "INDUSTRIAL";
            ratePerCubicMeter = 5200;
            fixedServiceCharge = 40000;
        } else {
            band = "INSTITUTIONAL";
            ratePerCubicMeter = 6000;
            fixedServiceCharge = 90000;
        }
    }

    /**
     * Computes the total monthly bill:
     * Total bill = (consumption * rate-per-m³) + fixed service charge
     */
    private void calculateBill() {
        totalBill = (consumption * ratePerCubicMeter) + fixedServiceCharge;
    }

    // ---------- Getters ----------

    public int getCustomerNumber() {
        return customerNumber;
    }

    public double getConsumption() {
        return consumption;
    }

    public String getBand() {
        return band;
    }

    public double getRatePerCubicMeter() {
        return ratePerCubicMeter;
    }

    public double getFixedServiceCharge() {
        return fixedServiceCharge;
    }

    public double getTotalBill() {
        return totalBill;
    }

    // ---------- Setters (with validation) ----------

    public void setCustomerNumber(int customerNumber) {
        this.customerNumber = customerNumber;
    }

    public void setConsumption(double consumption) {
        if (consumption < 0) {
            throw new IllegalArgumentException("Consumption cannot be negative.");
        }
        this.consumption = consumption;
    }
}
