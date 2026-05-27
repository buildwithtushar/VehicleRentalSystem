//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
//        // 1. Poore system ka ek akela bada object banaya
//        VehicleRentalSystem rentalSystem = new VehicleRentalSystem();
//
//        // 2. Data set kar rahe hain (Sab kuch public hai, koi control nahi hai)
//        rentalSystem.carModel = "SUV";
//        rentalSystem.carBasePrice = 120.0;
//
//        rentalSystem.bikeModel = "Cruiser";
//        rentalSystem.bikeBasePrice = 60.0;
//        rentalSystem.bikeHasSidecar = true;
//
//        // 3. Car ka rent calculate aur print kar rahe hain
//        double carCost = rentalSystem.calculateRentalCost("Car", 5, true);
//        rentalSystem.printReceipt("Car", carCost);
//
//        System.out.println("-------------------------------------");
//
//        // 4. Bike ka rent calculate aur print kar rahe hain
//        double bikeCost = rentalSystem.calculateRentalCost("Motorcycle", 3, false);
//        rentalSystem.printReceipt("Motorcycle", bikeCost);
        // We can hold different objects in a Vehicle reference (Polymorphism)
        Vehicle myCar = new Car("Sedan", 100);
        Vehicle myBike = new Motorcycle("Sportbike", 50, true);

        // The system processes them uniformly
        printRentalDetails(myCar, 5, true);
        printRentalDetails(myBike, 5, true);
    }

    // This method works for ANY vehicle we create in the future!
    public static void printRentalDetails(Vehicle vehicle, int days, boolean isPeak) {
        System.out.println("Vehicle: " + vehicle.getVehicleModel());
        System.out.println("Total Cost: $" + vehicle.calculateVehicleRentalPrice(days, isPeak));
        System.out.println("---------------------------");
    }
}