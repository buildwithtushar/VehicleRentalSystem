// A generic class that just holds raw data for everything
class VehicleRentalSystem {
    // Car details
    public String carModel;
    public double carBasePrice;

    // Motorcycle details
    public String bikeModel;
    public double bikeBasePrice;
    public boolean bikeHasSidecar;

    public double calculateRentalCost(String vehicleType, int days, boolean isPeakSeason) {
        double total = 0;

        // Problem 1: Hardcoded conditional logic everywhere
        if (vehicleType.equals("Car")) {
            total = carBasePrice * days;
            if (isPeakSeason) {
                total += 50 * days; // Extra peak charge for cars
            }
        } else if (vehicleType.equals("Motorcycle")) {
            total = bikeBasePrice * days;
            if (bikeHasSidecar) {
                total += 15 * days; // Extra charge for sidecar
            }
            if (isPeakSeason) {
                total += 20 * days; // Extra peak charge for bikes
            }
        } else {
            System.out.println("Unknown vehicle type!");
        }

        return total;
    }

    public void printReceipt(String vehicleType, double amount) {
        // Direct data exposure and messy printing logic
        System.out.println("Receipt for " + vehicleType + ": $" + amount);
    }
}