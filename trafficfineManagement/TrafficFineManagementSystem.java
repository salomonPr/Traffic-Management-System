package trafficfineManagement;

    import java.util.Scanner;
import java.util.regex.Pattern;

    abstract class TrafficRecord {
        protected String driverId;
        protected String driverName;
        protected String vehiclePlate;
        protected String violationType;
        protected double fineAmount;
        protected String paymentStatus;

        public abstract void recordViolation();
        public abstract void assessFine();
        public abstract void processPayment();
    }

    // --- ViolationEntry Class ---
    class ViolationEntry extends TrafficRecord {

        private Scanner scanner = new Scanner(System.in);

        @Override
        public void recordViolation() {
            System.out.print("Enter Driver National ID (16 digits): ");
            driverId = scanner.nextLine();
            if (!driverId.matches("\\d{16}")) {
                System.out.println("Invalid National ID. Must be 16 digits.");
                return;
            }

            System.out.print("Enter Driver Name: ");
            driverName = scanner.nextLine();

            System.out.print("Enter Vehicle Plate (e.g., RAB123D): ");
            vehiclePlate = scanner.nextLine();
            if (!vehiclePlate.matches("[A-Z]{3}\\d{3}[A-Z]")) {
                System.out.println("Invalid plate number format.");
                return;
            }

            System.out.print("Enter Violation Type (SPEEDING, RED_LIGHT, NO_HELMET, DUI): ");
            violationType = scanner.nextLine().toUpperCase();
            if (!violationType.matches("SPEEDING|RED_LIGHT|NO_HELMET|DUI")) {
                System.out.println("Invalid violation type.");
                return;
            }

            paymentStatus = "UNPAID";
            System.out.println("\nViolation Recorded Successfully:");
            System.out.println("Driver: " + driverName + ", ID: " + driverId);
            System.out.println("Vehicle: " + vehiclePlate);
            System.out.println("Violation: " + violationType);
            System.out.println("Payment Status: " + paymentStatus);
        }

        @Override
        public void assessFine() {
            // Not used here
        }

        @Override
        public void processPayment() {
            // Not used here
        }
    }

    // --- FineAssessment Class ---
    class FineAssessment extends TrafficRecord {

        public FineAssessment(TrafficRecord record) {
            this.driverId = record.driverId;
            this.driverName = record.driverName;
            this.vehiclePlate = record.vehiclePlate;
            this.violationType = record.violationType;
            this.paymentStatus = record.paymentStatus;
        }

        @Override
        public void assessFine() {
            switch (violationType.toUpperCase()) {
                case "SPEEDING":
                    fineAmount = 50000;
                    break;
                case "RED_LIGHT":
                    fineAmount = 80000;
                    break;
                case "NO_HELMET":
                    fineAmount = 30000;
                    break;
                case "DUI":
                    fineAmount = 150000;
                    break;
                default:
                    System.out.println("Unknown violation type.");
                    return;
            }

            System.out.println("\nFine Assessed:");
            System.out.println("Driver: " + driverName + ", Violation: " + violationType);
            System.out.println("Fine Amount: " + fineAmount + " RWF");
        }

        @Override
        public void recordViolation() {}
        @Override
        public void processPayment() {}
    }

    // --- FinePayment Class ---
    class FinePayment extends TrafficRecord {
        private Scanner scanner = new Scanner(System.in);

        public FinePayment(TrafficRecord record) {
            this.driverId = record.driverId;
            this.driverName = record.driverName;
            this.vehiclePlate = record.vehiclePlate;
            this.violationType = record.violationType;
            this.fineAmount = record.fineAmount;
            this.paymentStatus = record.paymentStatus;
        }

        @Override
        public void processPayment() {
            if ("PAID".equalsIgnoreCase(paymentStatus)) {
                System.out.println("Payment already made. No further action needed.");
                return;
            }

            System.out.println("\nProcessing Payment...");
            paymentStatus = "PAID";

            System.out.println("===== Payment Receipt =====");
            System.out.println("Driver: " + driverName);
            System.out.println("Vehicle: " + vehiclePlate);
            System.out.println("Amount Paid: " + fineAmount + " RWF");
            System.out.println("Payment Status: " + paymentStatus);
        }

        @Override
        public void recordViolation() {}
        @Override
        public void assessFine() {}
    }

    // --- Main Class ---
    public class TrafficFineManagementSystem {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            ViolationEntry violation = new ViolationEntry();

            System.out.println("=== Traffic Fine Management System ===");

            violation.recordViolation();

            // Stop if violation was not recorded
            if (violation.driverId == null || violation.violationType == null) {
                System.out.println("Violation entry failed. Exiting.");
                return;
            }

            FineAssessment assessment = new FineAssessment(violation);
            assessment.assessFine();

            FinePayment payment = new FinePayment(assessment);
            System.out.print("\nProceed with Payment? (yes/no): ");
            String proceed = scanner.nextLine();

            if (proceed.equalsIgnoreCase("yes")) {
                payment.processPayment();
            } else {
                System.out.println("Payment deferred. Status: UNPAID");
            }
        }
    }


