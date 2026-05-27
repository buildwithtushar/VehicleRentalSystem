public class Motorcycle extends Vehicle{

    private boolean hasSideCar;

    public Motorcycle(String vehicleModel, double vehicleBasePrice, boolean hasSideCar) {
        super(vehicleModel, vehicleBasePrice);
        this.hasSideCar = hasSideCar;
    }

    // Polymorphism: Overriding the parent's abstract method

    @Override
    public double calculateVehicleRentalPrice(int days, boolean isPeakSeason) {
        double total = getVehicleBasePrice() * days;
        if (hasSideCar) {
            total += 15 * days;
        }
        if (isPeakSeason) {
            total += 20 * days;
        }
        return total;
    }
}
