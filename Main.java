import java.util.Scanner;

class InvalidRideTypeException extends Exception {
    public InvalidRideTypeException(String message) {
        super(message);
    }
}

abstract class Ride {
    private String driver;
    private String vehicle;
    private double km;

    public Ride(String driver, String vehicle, double km) {
        this.driver = driver;
        this.vehicle = vehicle;
        this.km = km;
    }
    public String getDriver() { return driver; }
    public String getVehicle() { return vehicle; }
    public double getKm() { return km; }
    public abstract double fare();
}

class BikeRide extends Ride {
    public BikeRide(String driver, String vehicle, double km) {
        super(driver, vehicle, km);
    }
    public double fare() {
        return getKm() * 10;
    }
}

class CarRide extends Ride {
    public CarRide(String driver, String vehicle, double km) {
        super(driver, vehicle, km);
    }
    public double fare() {
        return getKm() * 20;
    }
}

public class Main {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine().trim().toLowerCase();
        double kms = Double.parseDouble(sc.nextLine().trim());

        String driverName = "Rahul Kumar";
        String vehicleNum = type.equals("bike") ? "BIKE123" : "CAR456";

        try {
            if (!type.equals("bike") && !type.equals("car"))
                throw new InvalidRideTypeException("Invalid ride type!");

            if (kms <= 0)
                throw new IllegalArgumentException("Distance must be greater than zero!");

            Ride r = type.equals("bike")
                    ? new BikeRide(driverName, vehicleNum, kms)
                    : new CarRide(driverName, vehicleNum, kms);

            System.out.println("Driver: " + r.getDriver());
            System.out.println("Vehicle No: " + r.getVehicle());
            System.out.printf("Distance: %.2f km\n", r.getKm());
            System.out.printf("Fare: ₹%.2f\n", r.fare());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
