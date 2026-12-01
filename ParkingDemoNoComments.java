interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {

    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        }
        return (2 * 20) + (parkingHours - 2) * 10;
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("-----------------------------------");
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {

    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        }
        return (2 * 50) + (parkingHours - 2) * 30;
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("-----------------------------------");
    }
}

public class ParkingDemoNoComments {
    public static void main(String[] args) {
        ParkingCharge p;

        p = new TwoWheeler("KA01AB1234", 5);
        p.displayParkingDetails();

        p = new FourWheeler("KA05MN9876", 4);
        p.displayParkingDetails();

        ParkingCharge[] vehicles = {
            new TwoWheeler("KA03CD4567", 2),
            new FourWheeler("KA02XY1111", 1)
        };

        for (ParkingCharge v : vehicles) {
            v.displayParkingDetails();
        }
    }
}