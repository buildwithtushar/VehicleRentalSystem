
// Abstraction: Hiding the concrete implementation details
public abstract class Vehicle {
    // Encapsulation: Making fields private to protect them from direct tampering
    private String vehicleModel;
    private double vehicleBasePrice;

    public Vehicle(String vehicleModel, double vehicleBasePrice) {
        this.vehicleModel = vehicleModel;
        this.vehicleBasePrice = vehicleBasePrice;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }

    public double getVehicleBasePrice() {
        return vehicleBasePrice;
    }

    public void setVehicleBasePrice(double vehicleBasePrice) {
        this.vehicleBasePrice = vehicleBasePrice;
    }
    // Abstract method: Every subclass MUST implement this
    public abstract double calculateVehicleRentalPrice(int days, boolean isPeakSeason);
}
