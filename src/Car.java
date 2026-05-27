public class Car extends Vehicle{


    public Car(String vehicleModel, double vehicleBasePrice) {
        super(vehicleModel, vehicleBasePrice);
    }

    // Polymorphism: Overriding the parent's abstract method

    @Override
    public double calculateVehicleRentalPrice(int days, boolean isPeakSeason) {
        double total = getVehicleBasePrice() * days;
        if (isPeakSeason) {
            total += 50 * days; // Car specific peak charge
        }
        return total;
    }
}
